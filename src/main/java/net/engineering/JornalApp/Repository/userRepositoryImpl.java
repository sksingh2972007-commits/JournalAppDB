package net.engineering.JornalApp.Repository;

import net.engineering.JornalApp.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.schema.JsonSchemaObject;
import tools.jackson.core.util.InternalJacksonUtil;

import java.util.List;

public class userRepositoryImpl {

    @Autowired
    private MongoTemplate mongoTemplate;

    public List<User>  getUserForSA(){
        Query query=new Query();
        query.addCriteria(Criteria.where("email").regex("[a-z0-9]+@[a-z]+\\.[a-z]{2,3}"));
        query.addCriteria(Criteria.where("email").exists(true));        //user for default and operation
        query.addCriteria(Criteria.where("sentimentAnalysis").is("true"));
        query.addCriteria(Criteria.where("email").ne(null).ne(""));
        query.addCriteria(Criteria.where("roles").in("USER","ADMIN"));
        query.addCriteria(Criteria.where("sentimentAnalysis").is(true));

                query.addCriteria(Criteria.where("userName").in("Rajat","Shanu"));



        Criteria criteria= new Criteria();                  //this is uses for the implementing or operator in Criteria
        query.addCriteria(criteria.orOperator(
                Criteria.where("email").exists(true),

                Criteria.where("sentimentAnalysis").is("true")));

//        query.addCriteria(Criteria.where("field").is("value"));                  //practice only
//        query.addCriteria(Criteria.where("age").gte(20));     //gte=greater than
//        query.addCriteria(Criteria.where("userName").is("vipul"));


        List<User> users=mongoTemplate.find(query,User.class);
        return users;
    }

}
