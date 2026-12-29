package net.openid.conformance.extensions.scheduling;

import com.google.gson.JsonObject;
import net.openid.conformance.extensions.yacs.ParticipantsService;
import net.openid.conformance.testmodule.AbstractTestModule;
import net.openid.conformance.testmodule.OIDFJSON;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.testmodule.TestFailureException;
import net.openid.conformance.testmodule.TestModule;
import net.openid.conformance.token.TokenService;
import net.openid.conformance.util.JsonObjectBuilder;
import net.openid.conformance.variant.VariantSelection;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.ClassPathScanningCandidateComponentProvider;
import org.springframework.core.type.filter.AnnotationTypeFilter;
import org.springframework.core.type.filter.TypeFilter;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import static net.openid.conformance.extensions.scheduling.ScheduleWaitConfig.maxAttemptsOf;
import static net.openid.conformance.extensions.scheduling.ScheduleWaitConfig.waitTimeMsOf;

@Service
@ConditionalOnProperty(value = "fintechlabs.extensions.test.scheduling.enabled", havingValue = "true")
public class TestModuleSchedulingService {

	public static final TypeFilter NO_TEST_CLASSES = (mr, mrf) -> mr.getResource().getURI().toString().contains("test-classes");

	public static final String SCHEDULING_TOKEN_SOURCE = "scheduler";

	private static final Logger LOG = LoggerFactory.getLogger(TestModuleSchedulingService.class);

	private static final String SEARCH_PACKAGE = "net.openid.conformance";

	private final Map<String, String> scheduleConfig;

	private final Set<String> asynchronousTestModuleNames;

	private final Map<String, List<String>> scheduleGroups;

	private final Map<String, List<String>> scheduleGroupChains;

	private final Map<String, String> scheduleGroupHeadIndex;

	private final Map<String, String> testNameToGroupCache;

	private Map<String, Integer> maxSelfSchedulesConfig;

	private Map<String, String> selfScheduleDescriptions;

	private Map<String, ScheduleWaitConfig> waitConfig;

	private final Map<String, ScheduleTarget> schedules = new ConcurrentHashMap<>();

	private final RestTemplate restTemplate;

	private final TokenService tokenService;

	private final ScheduleTokenService scheduleTokenService;

	private final ParticipantsService participantsService;

	@Value("${fintechlabs.extensions.test.scheduling.local.uri}")
	private String serviceLocalUri;

	@Value("${fintechlabs.extensions.test.scheduling.uri}")
	private String serviceUri;


	@Autowired
	public TestModuleSchedulingService(TokenService tokenService, ScheduleTokenService scheduleTokenService, ParticipantsService participantsService) {
		this(SEARCH_PACKAGE, new RestTemplate(), List.of(NO_TEST_CLASSES), tokenService, scheduleTokenService, participantsService);
	}

	public TestModuleSchedulingService(String basePackage, RestTemplate restTemplate, List<TypeFilter> additionalFilters, TokenService tokenService, ScheduleTokenService scheduleTokenService, ParticipantsService participantsService) {
		this.tokenService = tokenService;
		this.scheduleTokenService = scheduleTokenService;
		this.participantsService = participantsService;
		this.testNameToGroupCache = new HashMap<>();
		this.scheduleConfig = loadScheduleConfig(basePackage, additionalFilters);
		this.scheduleGroupChains = new HashMap<>();
		this.scheduleGroupHeadIndex = new HashMap<>();
		this.asynchronousTestModuleNames = Set.copyOf(scheduleConfig.values());
		this.scheduleGroups = loadScheduleGroups();
		this.restTemplate = restTemplate;
	}


	public void createSchedule(String parentTestModuleName, String parentTestModuleId,
							   JsonObject parentConfig, VariantSelection variant) {
		parentConfig = parentConfig.deepCopy();
		if (scheduleConfig.containsKey(parentTestModuleName)) {
			Map token = tokenService.createToken(false);
			scheduleTokenService.updateTokenSource((String) token.get("_id"), SCHEDULING_TOKEN_SOURCE);
			schedules.put(parentTestModuleId,
				buildScheduleTarget(parentTestModuleName, parentTestModuleId, parentConfig, variant, token));
			LOG.info("Created schedule for test module - {}", parentTestModuleName);
		}
	}

	private ScheduleTarget buildScheduleTarget(
		String parentTestModuleName, String parentTestModuleId,
		JsonObject parentConfig, VariantSelection variant, Map token) {

		ScheduleWaitConfig moduleWaitConfig = waitConfig.get(parentTestModuleName);

		return new ScheduleTarget(parentTestModuleId, parentTestModuleName,
			scheduleConfig.get(parentTestModuleName), parentConfig, variant.getVariant(), token,
			waitTimeMsOf(moduleWaitConfig), maxAttemptsOf(moduleWaitConfig));
	}

	public Set<String> getAsynchronousTestModuleNames() {
		return asynchronousTestModuleNames;
	}

	public void setParentTestResult(String parentTestModuleId, TestModule.Result result) {
		if (schedules.containsKey(parentTestModuleId)) {
			schedules.get(parentTestModuleId).setParentTestResult(result);
		}
	}

	public Optional<ScheduleTarget> getScheduleConfig(String parentTestModuleId) {
		if (schedules.containsKey(parentTestModuleId)) {
			return Optional.ofNullable(schedules.get(parentTestModuleId));
		}
		return Optional.empty();
	}

	public void setExecutionTime(String parentTestModuleId, ZonedDateTime executionTime) {
		if (schedules.containsKey(parentTestModuleId)) {
			schedules.get(parentTestModuleId).setExecutionTime(executionTime);
		}
	}

	public void sendScheduleRequest(String parentTestModuleId) {
		if (schedules.containsKey(parentTestModuleId)) {
			ScheduleTarget scheduleTarget = schedules.get(parentTestModuleId);

			Map tokenInfo = scheduleTarget.getTokenInfo();
			String tokenId = (String) tokenInfo.get("_id");
			if (scheduleTarget.isParentSuccessful()) {
				long expirationTime = scheduleTarget.getExecutionTime().toInstant().toEpochMilli() + (3 * 60 * 60 * 1000);
				scheduleTokenService.updateTokenExpirationTime(tokenId, expirationTime);
				sendToService(scheduleTarget, tokenInfo);
			} else {
				tokenService.deleteToken(tokenId);
			}

			schedules.remove(parentTestModuleId);

		}

	}

	public void setExecutedSegment(String parentTestModuleId, String executedSegment) {
		if (schedules.containsKey(parentTestModuleId)) {
			schedules.get(parentTestModuleId).setExecutedSegment(executedSegment);
		}
	}

	public void cancelSchedule(String parentTestModuleId) {
		schedules.remove(parentTestModuleId);
	}

	public void switchToSelfSchedule(String parentTestModuleId, int countIteration) {
		if (schedules.containsKey(parentTestModuleId)) {
			ScheduleTarget scheduleTarget = schedules.get(parentTestModuleId);
			String testModuleName = scheduleTarget.getParentTestModuleName();

			Integer maxSelfSchedules = maxSelfSchedulesConfig.get(testModuleName);
			if (maxSelfSchedules != null) {
				if (countIteration > maxSelfSchedules) {
					throw new TestFailureException(parentTestModuleId,
						String.format("Maximum iterations (%d) reached for test module %s (current iteration: %d). Cannot self-schedule.",
							maxSelfSchedules, testModuleName, countIteration));
				}
				LOG.info("Self-scheduling test module {} (iteration {}/{})", testModuleName, countIteration + 1, maxSelfSchedules);
			}

			scheduleTarget.setChildTestModuleName(scheduleTarget.getParentTestModuleName());
			scheduleTarget.setSelfScheduleDescription(selfScheduleDescriptions.get(testModuleName));
		}
	}

	public Optional<String> getBaseUri() {
		return Optional.of(this.serviceUri);
	}

	public Optional<String> computeScheduleGroup(String testName) {
		for (Map.Entry<String, List<String>> entry : scheduleGroups.entrySet()) {
			if (entry.getValue().contains(testName)) {
				return Optional.of(entry.getKey());
			}
		}

		return Optional.empty();
	}

	public boolean isLastInGroup(String testName) {
		Optional<String> group = computeScheduleGroup(testName);
		if (group.isPresent()) {
			List<String> tests = scheduleGroups.get(group.get());
			return tests.get(tests.size() - 1).equals(testName);
		}
		return false;
	}

	public List<String> getGroupChain(String groupName) {
		List<String> chain = scheduleGroupChains.get(groupName);
		return chain != null ? List.copyOf(chain) : List.of();
	}

	public boolean isGroupHead(String testName) {
		return scheduleGroupHeadIndex.containsKey(testName);
	}

	public String getGroupForHead(String testName) {
		return scheduleGroupHeadIndex.get(testName);
	}

	private void sendToService(ScheduleTarget scheduleConfig, Map tokenInfo) {
		LOG.info("Sending schedule request. Parent - {} | child - {}", scheduleConfig.getParentTestModuleName(), scheduleConfig.getChildTestModuleName());

		if (scheduleConfig.getExecutionTime() == null) {
			LOG.warn("Execution time is not set for schedule - {}", scheduleConfig);
			return;
		}

		JsonObject variant = new JsonObject();
		scheduleConfig.getVariant().forEach(variant::addProperty);

		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		headers.setAccept(List.of(MediaType.APPLICATION_JSON));
		headers.setBearerAuth((String) tokenInfo.get("token"));

		String serverId = Optional.ofNullable(scheduleConfig.getParentConfig().getAsJsonObject("server"))
			.map(server -> server.get("authorisationServerId"))
			.map(OIDFJSON::getString)
			.orElse(null);

		String institutionName = null;
		String brand = null;
		try {
			institutionName = participantsService.orgForAuthorisationServerId(serverId)
				.map(org -> (String) org.get("OrganisationName"))
				.orElse(null);
			brand = participantsService.authorisationServerForId(serverId)
				.map(server -> (String) server.get("CustomerFriendlyName"))
				.orElse(null);
		} catch (Exception e) {
			LOG.warn("Failed to resolve institution/brand from participants for serverId {}: {}", serverId, e.toString());
		}

		JsonObject jsonBody =
			buildJsonBody(scheduleConfig, variant, serverId, institutionName, brand);

		HttpEntity<String> requestEntity = new HttpEntity<>(jsonBody.toString(), headers);
		ResponseEntity<String> response = restTemplate.postForEntity(serviceLocalUri + "/api/schedule", requestEntity, String.class);

		LOG.info("Schedule request sent - {}", response.getBody());
	}

	private JsonObject buildJsonBody(
		ScheduleTarget scheduleConfig, JsonObject variant, String serverId,
		String institutionName, String brand) {

		JsonObjectBuilder bodyBuilder = new JsonObjectBuilder()
			.addField("parentTestModuleName", scheduleConfig.getParentTestModuleName())
			.addField("childTestModuleName", scheduleConfig.getChildTestModuleName())
			.addField("executionDate", scheduleConfig.getExecutionTime().toInstant().toString())
			.addField("parentConfig", scheduleConfig.getParentConfig())
			.addField("parentTestModuleId", scheduleConfig.getParentTestModuleId())
			.addField("parentTestResult", scheduleConfig.getParentTestResult().toString())
			.addField("parentVariant", variant)
			.addField("id", scheduleConfig.getId())
			.addField("serverId", serverId)
			.addField("executedSegment", scheduleConfig.getExecutedSegment())
			.addField("institutionName", institutionName)
			.addField("brand", brand);

		if (scheduleConfig.getWaitTimeMs() != null) {
			bodyBuilder.addField("waitTimeMs", scheduleConfig.getWaitTimeMs());
		}
		if (scheduleConfig.getMaxAttempts() != null) {
			bodyBuilder.addField("maxAttempts", scheduleConfig.getMaxAttempts());
		}

		return bodyBuilder.build();
	}

	private void checkForLoops(Class<? extends AbstractTestModule> parentClass) {
		List<String> visited = new LinkedList<>();
		visited.add(parentClass.getSimpleName());

		ScheduleTestModule annotation;
		var currentClass = parentClass;
		do {
			LOG.info("Checking for loops in schedule config - {}", currentClass.getSimpleName());
			annotation = currentClass.getAnnotation(ScheduleTestModule.class);
			if (annotation != null) {
				currentClass = annotation.targetTestModule();
				String targetClassName = currentClass.getSimpleName();
				if (visited.contains(targetClassName)) {
					throw new RuntimeException("Found loop in schedule config - " + targetClassName + " | Path taken: " + String.join(" -> ", visited) + " -> " + targetClassName);
				}
				visited.add(targetClassName);
			}

		} while (annotation != null);


	}


	private Map<String, String> loadScheduleConfig(String basePackage, List<TypeFilter> additionalFilters) {
		ClassPathScanningCandidateComponentProvider scanner = new ClassPathScanningCandidateComponentProvider(false);
		scanner.addIncludeFilter(new AnnotationTypeFilter(ScheduleTestModule.class));
		additionalFilters.forEach(scanner::addExcludeFilter);

		Map<String, String> schedules = new HashMap<>();
		Map<String, Integer> maxSelfSchedulesMap = new HashMap<>();
		Map<String, String> selfScheduleDescriptionsMap = new HashMap<>();
		Map<String, ScheduleWaitConfig> waitConfigMap = new HashMap<>();
		for (BeanDefinition bd : scanner.findCandidateComponents(basePackage)) {
			String className = bd.getBeanClassName();

			try {
				Class<? extends AbstractTestModule> parentClass = isTestModule(Class.forName(className));

				ScheduleTestModule annotation = parentClass.getAnnotation(ScheduleTestModule.class);
				Class<? extends AbstractTestModule> schedulingTargetClass = isTestModule(annotation.targetTestModule());

				checkForLoops(parentClass);

				String parentTestModuleName = parentClass.getAnnotation(PublishTestModule.class).testName();
				String schedulingTargetTestModuleName = schedulingTargetClass.getAnnotation(PublishTestModule.class).testName();

				int maxSelfSchedules = annotation.maxSelfSchedules();
				maxSelfSchedulesMap.put(parentTestModuleName, maxSelfSchedules);

				String selfScheduleDesc = annotation.selfScheduleDescription();
				if (selfScheduleDesc != null && !selfScheduleDesc.isBlank()) {
					selfScheduleDescriptionsMap.put(parentTestModuleName, selfScheduleDesc);
				}

				Integer waitTimeMs = getWaitTimeValue(annotation.waitTimeMs());
				Integer maxAttempts = getWaitTimeValue(annotation.maxAttempts());
				if (waitTimeMs != null || maxAttempts != null) {
					waitConfigMap.put(parentTestModuleName, new ScheduleWaitConfig(waitTimeMs, maxAttempts));
				}

				schedules.put(parentTestModuleName, schedulingTargetTestModuleName);

				String groupValue = annotation.scheduleGroup().getValue();
				if (groupValue != null && !groupValue.isEmpty()) {
					testNameToGroupCache.put(parentTestModuleName, groupValue);
				}

			} catch (ClassNotFoundException e) {
				throw new RuntimeException("Could load parent class - " + className, e);
			}
		}

		LOG.info("Loaded schedule config - {}", schedules);
		this.maxSelfSchedulesConfig = maxSelfSchedulesMap;
		this.selfScheduleDescriptions = selfScheduleDescriptionsMap;
		this.waitConfig = waitConfigMap;

		return schedules;
	}

	private Map<String, List<String>> loadScheduleGroups() {
		Map<String, String> edges = new HashMap<>(scheduleConfig);

		var children = new HashSet<>(edges.values());
		var heads = new ArrayList<String>();
		for (String parent : edges.keySet()) {
			if (!children.contains(parent)) {
				heads.add(parent);
			}
		}

		Map<String, List<String>> groups = new HashMap<>();

		for (String head : heads) {
			List<String> chain = new LinkedList<>();
			chain.add(head);

			String cur = head;
			var seen = new HashSet<String>();
			seen.add(cur);

			while (edges.containsKey(cur)) {
				String nxt = edges.get(cur);
				if (!seen.add(nxt)) {
					throw new RuntimeException("Found loop in schedule config starting at " + head + " around " + nxt);
				}
				chain.add(nxt);
				cur = nxt;
			}

			// here we use the group from the head of the chain, but it's later validated that all tests in the chain
			// have the same group. Child tests can omit the annotation, in which case they inherit the group of the parent.
			String group = testNameToGroupCache.get(head);
			if (group != null && !group.isEmpty()) {
				List<String> fullChain = List.copyOf(chain);
				scheduleGroupChains.put(group, fullChain);
				scheduleGroupHeadIndex.put(head, group);
				List<String> childrenOnly = chain.subList(1, chain.size());
				groups.put(group, childrenOnly);
			}
		}

		// Validate schedule groups for invalid scenarios
		validateScheduleGroups(groups);

		LOG.info("Loaded schedule groups - {}", groups);
		return groups;
	}


	@SuppressWarnings("unchecked")
	private Class<? extends AbstractTestModule> isTestModule(Class<?> clazz) {
		if (!clazz.isAnnotationPresent(PublishTestModule.class)) {
			throw new RuntimeException("Class does not have required annotation - " + clazz.getSimpleName());
		}

		if (!AbstractTestModule.class.isAssignableFrom(clazz)) {
			throw new RuntimeException("Class is not a test module - " + clazz.getSimpleName());
		}

		return (Class<? extends AbstractTestModule>) clazz;
	}


	private void validateScheduleGroups(Map<String, List<String>> groups) {
		validateNoTestInMultipleGroups(groups);

		validateParentChildGroupConsistency();
	}


	private void validateNoTestInMultipleGroups(Map<String, List<String>> groups) {
		Set<String> allTests = new HashSet<>();

		for (Map.Entry<String, List<String>> entry : groups.entrySet()) {
			List<String> tests = entry.getValue();

			for (String test : tests) {
				if (allTests.contains(test)) {
					throw new RuntimeException("Test '" + test + "' appears in multiple schedule groups. " +
						"This is not allowed - each test should only belong to one schedule group.");
				}
				allTests.add(test);
			}
		}
	}


	private void validateParentChildGroupConsistency() {
		for (Map.Entry<String, String> entry : scheduleConfig.entrySet()) {
			String parentTest = entry.getKey();
			String childTest = entry.getValue();

			String parentGroup = testNameToGroupCache.get(parentTest);
			String childGroup = testNameToGroupCache.get(childTest);

			// If both have groups, they must be the same
			if (parentGroup != null && !parentGroup.isEmpty() &&
				childGroup != null && !childGroup.isEmpty() &&
				!parentGroup.equals(childGroup)) {
				throw new RuntimeException("Parent test '" + parentTest + "' is in group '" + parentGroup +
					"' but child test '" + childTest + "' is in group '" + childGroup + "'. " +
					"Parent and child tests should be in the same schedule group.");
			}
		}
	}

	private Integer getWaitTimeValue(int value) {
		return value != ScheduleTestModule.WAIT_VALUE_NOT_SET ? value : null;
	}
}
