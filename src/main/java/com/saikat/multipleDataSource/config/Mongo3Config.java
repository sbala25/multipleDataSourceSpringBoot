package com.saikat.multipleDataSource.config;
import com.mongodb.ConnectionString;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@Configuration
@EnableMongoRepositories(
        basePackages = "com.saikat.multipleDataSource.mongo3.repository",
        mongoTemplateRef = "mongoTemplate3"
)
public class Mongo3Config {
    @Bean
    @ConfigurationProperties(prefix = "mongodb3")
    public MongoProperties mongo3Properties() {
        return new MongoProperties();
    }

    @Bean
    public MongoClient mongoClient3(MongoProperties mongo3Properties) {
        return MongoClients.create(new ConnectionString(mongo3Properties.getUri()));
    }

    @Bean
    public MongoTemplate mongoTemplate3(MongoClient mongoClient3,
                                        MongoProperties mongo3Properties) {

        ConnectionString cs = new ConnectionString(mongo3Properties.getUri());

        return new MongoTemplate(
                mongoClient3,
                cs.getDatabase()
        );
    }
}
