package com.example.core;

import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.GenericContainer;
import org.testcontainers.utility.DockerImageName;

@ActiveProfiles("test")
@SpringBootTest
@AutoConfigureMockMvc
public class AbstractIntegrationBaseTest {
    private final static GenericContainer<?> POSTGRES_CONTAINER;
    private static final String POSTGRES_DB_NAME = "postgres";
    private static final GenericContainer<?> REDIS_CONTAINER;

    static {
        POSTGRES_CONTAINER = new GenericContainer<>("postgres:16")
                .withEnv("POSTGRES_PASSWORD", "postgres")
                .withEnv("POSTGRES_USER", "postgres")
                .withEnv("POSTGRES_DB", POSTGRES_DB_NAME)
                .withExposedPorts(5432);
        POSTGRES_CONTAINER.start();

        REDIS_CONTAINER = new GenericContainer<>(DockerImageName.parse("redis:5.0.3-alpine"))
                .withExposedPorts(6379);
        REDIS_CONTAINER.start();
    }

    @DynamicPropertySource
    static void initProperties(DynamicPropertyRegistry registry) {
        initPostgres(registry);
        initRedis(registry);
    }

    private static void initPostgres(DynamicPropertyRegistry registry) {
        var urlPg = String.format(
                "%s:%d/%s",
                POSTGRES_CONTAINER.getHost(),
                POSTGRES_CONTAINER.getFirstMappedPort(),
                POSTGRES_DB_NAME
        );
        var jdbcUrl = "jdbc:postgresql://" + urlPg;
        registry.add("spring.jdbc.url", () -> "jdbc:postgresql://" + urlPg);
        registry.add("spring.liquibase.url", () -> jdbcUrl);
        registry.add("spring.liquibase.liquibase-schema", () -> "public");
    }

    private static void initRedis(DynamicPropertyRegistry registry) {
        String host = REDIS_CONTAINER.getHost();
        Integer port = REDIS_CONTAINER.getFirstMappedPort();
        registry.add("spring.redis.host", () -> host);
        registry.add("spring.redis.port", () -> port);
    }
}

