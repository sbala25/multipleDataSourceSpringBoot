package com.saikat.multipleDataSource.config;

import jakarta.persistence.EntityManagerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.autoconfigure.DataSourceProperties;
import org.springframework.boot.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(
        basePackages = "com.saikat.multipleDataSource.postgres2.repository",
        entityManagerFactoryRef = "postgres2EntityManager",
        transactionManagerRef = "postgres2TransactionManager"
)

public class PostgreSql2Config {
    @Bean
    @ConfigurationProperties(prefix = "postgres2.datasource")
    public DataSourceProperties postgres2Properties() {
        return new DataSourceProperties();
    }

    @Bean
    public DataSource postgres2DataSource() {
        return postgres2Properties()
                .initializeDataSourceBuilder()
                .build();
    }

    @Bean
    public LocalContainerEntityManagerFactoryBean postgres2EntityManager(EntityManagerFactoryBuilder builder) {
        return builder
                .dataSource(postgres2DataSource())
                .packages("com.saikat.multipleDataSource.postgres2.entity")
                .persistenceUnit("postgres2")
                .build();
    }

    @Bean
    public PlatformTransactionManager postgres2TransactionManager(
            @Qualifier("postgres2EntityManager")
            EntityManagerFactory emf
    ) {
        return new JpaTransactionManager(emf);
    }
}
