package net.openid.conformance.extensions.scheduling;

import net.openid.conformance.token.DBTokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

@Service
@ConditionalOnProperty(value = "fintechlabs.extensions.test.scheduling.enabled", havingValue = "true")
public class ScheduleTokenService {

	private final MongoTemplate mongoTemplate;


	@Autowired
	public ScheduleTokenService(MongoTemplate mongoTemplate) {
		this.mongoTemplate = mongoTemplate;
	}


	public void updateTokenExpirationTime(String id, long time){
		Query query = new Query(Criteria.where("_id").is(id));
		Update update = new Update();
		update.set("expires", time);
		mongoTemplate.updateFirst(query, update, DBTokenService.COLLECTION).wasAcknowledged();
	}

	public void updateTokenSource(String id, String source){
		Query query = new Query(Criteria.where("_id").is(id));
		Update update = new Update();
		update.set("source", source);
		mongoTemplate.updateFirst(query, update, DBTokenService.COLLECTION).wasAcknowledged();
	}
}
