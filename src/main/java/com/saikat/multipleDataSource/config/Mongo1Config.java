package com.saikat.multipleDataSource.config;

import com.mongodb.ConnectionString;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;

@Configuration
@EnableMongoRepositories(
        basePackages = "com.saikat.multipleDataSource.mongo1.repository",
        mongoTemplateRef = "mongoTemplate1"
)
public class Mongo1Config {

    @Bean
    @ConfigurationProperties(prefix = "mongodb1")
    public MongoProperties mongo1Properties() {
        return new MongoProperties();
    }

    @Bean
    public MongoClient mongoClient1(MongoProperties mongo1Properties) {
        return MongoClients.create(new ConnectionString(mongo1Properties.getUri()));
    }

    @Bean
    public MongoTemplate mongoTemplate1(MongoClient mongoClient1,
                                        MongoProperties mongo1Properties) {

        ConnectionString cs = new ConnectionString(mongo1Properties.getUri());

        return new MongoTemplate(
                mongoClient1,
                cs.getDatabase()
        );
    }
}
