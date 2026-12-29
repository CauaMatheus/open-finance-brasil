package net.openid.conformance.info;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface TestInfoRepository extends PagingAndSortingRepository<TestInfo, String>, CrudRepository<TestInfo, String> {

	@Query("{}")
	Slice<TestInfo> findAllAsSlice(Pageable pageable);

	@Query("{ $text: { $search: ?0 } }")
	Slice<TestInfo> findAllSearchAsSlice(String search, Pageable pageable);

	@Query("{ owner: ?0 }")
	Slice<TestInfo> findAllByOwnerAsSlice(Map<String, String> owner, Pageable pageable);

	@Query("{ owner: ?0, $text: { $search: ?1 } }")
	Slice<TestInfo> findAllByOwnerSearchAsSlice(Map<String, String> owner, String search, Pageable pageable);

	@Query("{ publish: { $in: [ 'summary', 'everything' ] } }")
	Slice<PublicTestInfo> findAllPublicAsSlice(Pageable pageable);

	@Query("{ publish: { $in: [ 'summary', 'everything' ] }, $text: { $search: ?0 } }")
	Slice<PublicTestInfo> findAllPublicSearchAsSlice(String search, Pageable pageable);

	@Query("{ _id: ?0, owner: ?1 }")
	Optional<TestInfo> findByIdAndOwner(String id, Map<String, String> owner);

	// Diverged from upstream: YACS org-scoped visibility
	@Query("{ _id: ?0, $or: [ { owner: ?1 }, { 'config.server.discoveryUrl': { $in: ?2 } } ] }")
	Optional<TestInfo> findByIdAndOwnerOrDiscoveryUrls(String id, Map<String, String> owner, List<String> discoveryUrls);

	@Query("{ _id: ?0, publish: { $in: [ 'summary', 'everything' ] } }")
	Optional<PublicTestInfo> findByIdPublic(String id);

	// Diverged from upstream: YACS org-scoped visibility
	@Query("{ $or: [ { owner: ?0 }, { 'config.server.discoveryUrl': { $in: ?1 } } ] }")
	Slice<TestInfo> findAllByOwnerOrDiscoveryUrlsAsSlice(Map<String, String> owner, List<String> discoveryUrls, Pageable pageable);

	@Query("{ $or: [ { owner: ?0 }, { 'config.server.discoveryUrl': { $in: ?1 } } ], $text: { $search: ?2 } }")
	Slice<TestInfo> findAllByOwnerOrDiscoveryUrlsSearchAsSlice(Map<String, String> owner, List<String> discoveryUrls, String search, Pageable pageable);
}
