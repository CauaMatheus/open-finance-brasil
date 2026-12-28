package net.openid.conformance.openbanking_brasil.testmodules.logging.pii;

import net.openid.conformance.openbanking_brasil.testmodules.logging.pii.PiiRegistryChange.Op;
import net.openid.conformance.openbanking_brasil.testmodules.logging.pii.PiiRegistryChange.Operation;
import net.openid.conformance.openbanking_brasil.testmodules.logging.pii.PiiRegistryEntry.Type;
import net.openid.conformance.openbanking_brasil.testmodules.logging.pii.PiiRegistryRequest.Actor;
import net.openid.conformance.openbanking_brasil.testmodules.logging.pii.PiiRegistryRequest.Answer;
import net.openid.conformance.openbanking_brasil.testmodules.logging.pii.PiiRegistryRequest.Status;
import net.openid.conformance.openbanking_brasil.testmodules.logging.pii.PiiRegistryRequest.Superseded;
import net.openid.conformance.openbanking_brasil.testmodules.logging.pii.PiiRegistryWriteService.Submission;
import org.bson.Document;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.index.Index;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;

import java.time.Instant;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.Set;

/** {@link PiiRegistryStore} over four collections: entries, change records, requests and a single version document. */
public class MongoPiiRegistryStore implements PiiRegistryStore {

	private static final Logger log = LoggerFactory.getLogger(MongoPiiRegistryStore.class);

	public static final String COLLECTION = "PII_REGISTRY";
	public static final String CHANGES_COLLECTION = "PII_REGISTRY_CHANGES";
	public static final String META_COLLECTION = "PII_REGISTRY_META";
	public static final String REQUESTS_COLLECTION = "PII_REGISTRY_REQUESTS";

	private static final String META_ID = "registry";

	private final MongoTemplate mongoTemplate;

	public MongoPiiRegistryStore(MongoTemplate mongoTemplate) {
		this.mongoTemplate = mongoTemplate;
	}

	public void createIndexes() {
		mongoTemplate.indexOps(COLLECTION).ensureIndex(new Index()
			.on("path", Sort.Direction.ASC).unique().named("path_unique"));
		mongoTemplate.indexOps(CHANGES_COLLECTION).ensureIndex(new Index()
			.on("version", Sort.Direction.ASC).unique().named("version_unique"));
		mongoTemplate.indexOps(CHANGES_COLLECTION).ensureIndex(new Index()
			.on("operations.path", Sort.Direction.ASC).named("operations_path_idx"));
		mongoTemplate.indexOps(CHANGES_COLLECTION).ensureIndex(new Index()
			.on("operations.newPath", Sort.Direction.ASC).named("operations_new_path_idx"));
		mongoTemplate.indexOps(CHANGES_COLLECTION).ensureIndex(new Index()
			.on("requestId", Sort.Direction.ASC).named("request_id_idx"));
		mongoTemplate.indexOps(REQUESTS_COLLECTION).ensureIndex(new Index()
			.on("status", Sort.Direction.ASC).named("status_idx"));
		mongoTemplate.indexOps(REQUESTS_COLLECTION).ensureIndex(new Index()
			.on("operations.path", Sort.Direction.ASC).named("operations_path_idx"));
		mongoTemplate.indexOps(REQUESTS_COLLECTION).ensureIndex(new Index()
			.on("operations.newPath", Sort.Direction.ASC).named("operations_new_path_idx"));
		mongoTemplate.upsert(metaQuery(), new Update().setOnInsert("version", 0L), META_COLLECTION);
	}

	@Override
	public List<PiiRegistryEntry> entries() {
		return mongoTemplate.findAll(Document.class, COLLECTION).stream().map(MongoPiiRegistryStore::entry).toList();
	}

	@Override
	public long version() {
		return Optional.ofNullable(mongoTemplate.findOne(metaQuery(), Document.class, META_COLLECTION))
			.map(meta -> meta.getLong("version")).orElse(0L);
	}

	@Override
	public boolean casBump(long baseVersion) {
		Query query = new Query(Criteria.where("_id").is(META_ID).and("version").is(baseVersion));
		return mongoTemplate.findAndModify(query, new Update().inc("version", 1L),
			FindAndModifyOptions.options().returnNew(true), Document.class, META_COLLECTION) != null;
	}

	@Override
	public long bumpVersion() {
		// a long literal, so the upsert creates an int64 field that getLong can read
		Document meta = mongoTemplate.findAndModify(metaQuery(), new Update().inc("version", 1L),
			FindAndModifyOptions.options().returnNew(true).upsert(true), Document.class, META_COLLECTION);
		return meta.getLong("version");
	}

	@Override
	public boolean insertEntry(PiiRegistryEntry entry) {
		Document document = new Document()
			.append("path", entry.path())
			.append("type", entry.type().json())
			.append("deep", entry.deep())
			.append("createdBy", entry.createdBy())
			.append("createdAt", date(entry.createdAt()))
			.append("lastEditedBy", entry.lastEditedBy())
			.append("lastEditedAt", date(entry.lastEditedAt()));
		try {
			mongoTemplate.insert(document, COLLECTION);
			return true;
		} catch (DuplicateKeyException e) {
			// path was taken between validation and this write
			log.warn("PII registry insert of {} lost to a concurrent write", entry.path(), e);
			return false;
		}
	}

	@Override
	public boolean removeEntry(String path) {
		return mongoTemplate.remove(pathQuery(path), COLLECTION).getDeletedCount() > 0;
	}

	@Override
	public boolean updateEntry(String path, Type type, boolean deep, String editedBy, Instant at) {
		Update update = new Update()
			.set("type", type.json())
			.set("deep", deep)
			.set("lastEditedBy", editedBy)
			.set("lastEditedAt", date(at));
		return mongoTemplate.updateFirst(pathQuery(path), update, COLLECTION).getMatchedCount() > 0;
	}

	@Override
	public boolean renameEntry(String path, String newPath, Type type, boolean deep, String editedBy, Instant at) {
		Update update = new Update()
			.set("path", newPath)
			.set("type", type.json())
			.set("deep", deep)
			.set("lastEditedBy", editedBy)
			.set("lastEditedAt", date(at));
		try {
			return mongoTemplate.updateFirst(pathQuery(path), update, COLLECTION).getMatchedCount() > 0;
		} catch (DuplicateKeyException e) {
			// newPath was taken between validation and this write
			log.warn("PII registry rename of {} to {} lost to a concurrent write", path, newPath, e);
			return false;
		}
	}

	@Override
	public void insertChange(PiiRegistryChange change) {
		Document document = new Document()
			.append("version", change.version())
			.append("editedBy", change.editedBy())
			.append("reason", change.reason())
			.append("at", date(change.at()))
			.append("operations", change.operations().stream().map(MongoPiiRegistryStore::operation).toList());
		if (change.requestId() != null) {
			document.append("requestId", change.requestId());
		}
		mongoTemplate.insert(document, CHANGES_COLLECTION);
	}

	@Override
	public boolean changeExists(String editedBy) {
		return mongoTemplate.exists(new Query(Criteria.where("editedBy").is(editedBy)), CHANGES_COLLECTION);
	}

	@Override
	public List<PiiRegistryChange> changes(String path) {
		// a rename belongs to the history of both its paths
		Query query = Optional.ofNullable(path).map(p -> new Query(touching(p))).orElseGet(Query::new);
		return changes(query);
	}

	@Override
	public List<PiiRegistryChange> changesSince(long version) {
		return changes(new Query(Criteria.where("version").gt(version)));
	}

	@Override
	public Optional<PiiRegistryChange> changeForRequest(String requestId) {
		return Optional.ofNullable(mongoTemplate.findOne(new Query(Criteria.where("requestId").is(requestId)),
			Document.class, CHANGES_COLLECTION)).map(MongoPiiRegistryStore::change);
	}

	@Override
	public void insertRequest(PiiRegistryRequest request) {
		Document document = new Document()
			.append("_id", request.id())
			.append("baseVersion", request.baseVersion())
			.append("author", actor(request.author()))
			.append("reason", request.reason())
			.append("submittedAt", date(request.submittedAt()))
			.append("submissions", request.submissions().stream().map(MongoPiiRegistryStore::submission).toList())
			.append("operations", request.operations().stream().map(MongoPiiRegistryStore::operation).toList())
			.append("status", request.status().json())
			.append("answer", answer(request.answer()))
			.append("version", request.version())
			.append("replaces", request.replaces())
			.append("replacedBy", request.replacedBy())
			.append("superseded", superseded(request.superseded()));
		mongoTemplate.insert(document, REQUESTS_COLLECTION);
	}

	@Override
	public Optional<PiiRegistryRequest> request(String id) {
		return Optional.ofNullable(mongoTemplate.findById(id, Document.class, REQUESTS_COLLECTION))
			.map(MongoPiiRegistryStore::request);
	}

	@Override
	public List<PiiRegistryRequest> requests(Set<Status> statuses, String path) {
		Criteria criteria = Criteria.where("status").in(statuses.stream().map(Status::json).toList());
		if (path != null) {
			criteria = new Criteria().andOperator(criteria, touching(path));
		}
		Query query = new Query(criteria).with(Sort.by(Sort.Direction.DESC, "submittedAt"));
		return mongoTemplate.find(query, Document.class, REQUESTS_COLLECTION).stream()
			.map(MongoPiiRegistryStore::request).toList();
	}

	@Override
	public boolean transition(String id, Status from, PiiRegistryRequest updated) {
		Query query = new Query(Criteria.where("_id").is(id).and("status").is(from.json()));
		Update update = new Update()
			.set("status", updated.status().json())
			.set("answer", answer(updated.answer()))
			.set("version", updated.version())
			.set("replacedBy", updated.replacedBy())
			.set("superseded", superseded(updated.superseded()));
		return mongoTemplate.updateFirst(query, update, REQUESTS_COLLECTION).getMatchedCount() > 0;
	}

	private List<PiiRegistryChange> changes(Query query) {
		query.with(Sort.by(Sort.Direction.DESC, "version"));
		return mongoTemplate.find(query, Document.class, CHANGES_COLLECTION).stream()
			.map(MongoPiiRegistryStore::change).toList();
	}

	/** A rename belongs to both of its paths. */
	private static Criteria touching(String path) {
		return new Criteria().orOperator(
			Criteria.where("operations.path").is(path), Criteria.where("operations.newPath").is(path));
	}

	private static Document operation(Operation operation) {
		Document document = new Document()
			.append("op", operation.op().json())
			.append("path", operation.path())
			.append("type", operation.type().json())
			.append("deep", operation.deep());
		if (operation.was() != null) {
			document.append("was", new Document("type", operation.was().type().json())
				.append("deep", operation.was().deep()));
		}
		if (operation.newPath() != null) {
			document.append("newPath", operation.newPath());
		}
		return document;
	}

	private static PiiRegistryChange change(Document document) {
		return new PiiRegistryChange(document.getLong("version"), document.getString("editedBy"),
			document.getString("reason"), instant(document.getDate("at")), readOperations(document),
			document.getString("requestId"));
	}

	private static List<Operation> readOperations(Document document) {
		return document.getList("operations", Document.class).stream()
			.map(MongoPiiRegistryStore::readOperation).toList();
	}

	private static Document submission(Submission submission) {
		return new Document()
			.append("op", submission.op())
			.append("path", submission.path())
			.append("type", submission.type())
			.append("deep", submission.deep())
			.append("newPath", submission.newPath());
	}

	private static Submission readSubmission(Document document) {
		return new Submission(document.getString("op"), document.getString("path"), document.getString("type"),
			document.getBoolean("deep"), document.getString("newPath"));
	}

	private static PiiRegistryRequest request(Document document) {
		return new PiiRegistryRequest(document.getString("_id"), document.getLong("baseVersion"),
			readActor(document.get("author", Document.class)), document.getString("reason"),
			instant(document.getDate("submittedAt")),
			document.getList("submissions", Document.class).stream().map(MongoPiiRegistryStore::readSubmission).toList(),
			readOperations(document), Status.parse(document.getString("status")),
			Optional.ofNullable(document.get("answer", Document.class)).map(MongoPiiRegistryStore::readAnswer).orElse(null),
			document.getLong("version"), document.getString("replaces"), document.getString("replacedBy"),
			Optional.ofNullable(document.get("superseded", Document.class)).map(MongoPiiRegistryStore::readSuperseded).orElse(null));
	}

	private static Document actor(Actor actor) {
		return new Document("sub", actor.sub()).append("iss", actor.iss()).append("name", actor.name());
	}

	private static Actor readActor(Document document) {
		return new Actor(document.getString("sub"), document.getString("iss"), document.getString("name"));
	}

	private static Document answer(Answer answer) {
		return Optional.ofNullable(answer).map(a -> new Document("by", actor(a.by())).append("reason", a.reason())
			.append("at", date(a.at()))).orElse(null);
	}

	private static Answer readAnswer(Document document) {
		return new Answer(readActor(document.get("by", Document.class)), document.getString("reason"),
			instant(document.getDate("at")));
	}

	private static Document superseded(Superseded superseded) {
		return Optional.ofNullable(superseded).map(s -> new Document("version", s.version()).append("request", s.request())
			.append("at", date(s.at()))).orElse(null);
	}

	private static Superseded readSuperseded(Document document) {
		return new Superseded(document.getLong("version"), document.getString("request"), instant(document.getDate("at")));
	}

	private static Operation readOperation(Document document) {
		Document was = document.get("was", Document.class);
		return new Operation(Op.parse(document.getString("op")), document.getString("path"),
			Type.parse(document.getString("type")), Boolean.TRUE.equals(document.getBoolean("deep")),
			Optional.ofNullable(was).map(w -> new Operation.Was(Type.parse(w.getString("type")),
				Boolean.TRUE.equals(w.getBoolean("deep")))).orElse(null),
			document.getString("newPath"));
	}

	private static PiiRegistryEntry entry(Document document) {
		return new PiiRegistryEntry(document.getString("path"), Type.parse(document.getString("type")),
			Boolean.TRUE.equals(document.getBoolean("deep")),
			document.getString("createdBy"), instant(document.getDate("createdAt")),
			document.getString("lastEditedBy"), instant(document.getDate("lastEditedAt")));
	}

	private static Query pathQuery(String path) {
		return new Query(Criteria.where("path").is(path));
	}

	private static Query metaQuery() {
		return new Query(Criteria.where("_id").is(META_ID));
	}

	private static Date date(Instant instant) {
		return Optional.ofNullable(instant).map(Date::from).orElse(null);
	}

	private static Instant instant(Date date) {
		return Optional.ofNullable(date).map(Date::toInstant).orElse(null);
	}
}
