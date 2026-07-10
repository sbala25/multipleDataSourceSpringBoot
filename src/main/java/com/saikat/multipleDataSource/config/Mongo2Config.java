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
        basePackages = "com.saikat.multipleDataSource.mongo2.repository",
        mongoTemplateRef = "mongoTemplate2"
)
public class Mongo2Config {
    @Bean
    @ConfigurationProperties(prefix = "mongodb2")
    public MongoProperties mongo2Properties() {
        return new MongoProperties();
    }

    @Bean
    public MongoClient mongoClient2(MongoProperties mongo2Properties) {
        return MongoClients.create(new ConnectionString(mongo2Properties.getUri()));
    }

    @Bean
    public MongoTemplate mongoTemplate2(MongoClient mongoClient2,
                                        MongoProperties mongo2Properties) {

        ConnectionString cs = new ConnectionString(mongo2Properties.getUri());

        return new MongoTemplate(
                mongoClient2,
                cs.getDatabase()
        );
    }
}
