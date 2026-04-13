package com.example.dualdb.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

/**
 * Configura explicitamente quais pacotes pertencem a cada banco de dados,
 * evitando conflitos entre Spring Data JPA e Spring Data MongoDB.
 */
@Configuration
@EnableJpaRepositories(basePackages = "com.example.dualdb.repository.postgres")
@EnableMongoRepositories(basePackages = "com.example.dualdb.repository.mongo")
public class DatabaseConfig {
}
