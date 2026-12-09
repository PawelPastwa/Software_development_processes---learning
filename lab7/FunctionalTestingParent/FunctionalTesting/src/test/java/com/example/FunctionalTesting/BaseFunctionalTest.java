package com.example.FunctionalTesting;

import com.example.FunctionalTesting.steps.ClientDetailsServiceSteps;
import com.example.FunctionalTesting.steps.ContactServiceSteps;
import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.client.WireMock;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.test.context.ActiveProfiles;
import org.testcontainers.postgresql.PostgreSQLContainer;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

import static com.github.tomakehurst.wiremock.core.WireMockConfiguration.options;
import static org.springframework.util.ResourceUtils.getFile;

@SpringBootTest(
        classes = FunctionalTestingApplication.class,
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT
)
@ActiveProfiles("test")
public abstract class BaseFunctionalTest {

    @ServiceConnection
    static PostgreSQLContainer postgres = new PostgreSQLContainer("postgres:14");

    private static WireMockServer contactsServiceMock;

    @Autowired
    protected ClientDetailsServiceSteps clientDetailsServiceSteps;

    @Autowired
    protected ContactServiceSteps contactsServiceSteps;

    @BeforeAll
    static void startInfrastructure() {
        postgres.start();
        contactsServiceMock = new WireMockServer(options().port(8777));
        contactsServiceMock.start();
        WireMock.configureFor("localhost", 8777);
    }

    @BeforeEach
    void resetStubs() {
        contactsServiceMock.resetAll();
    }

    @AfterAll
    static void stopInfrastructure() {
        if (contactsServiceMock != null) {
            contactsServiceMock.stop();
        }
    }

    @TestConfiguration
    @ComponentScan("com.example.FunctionalTesting.steps")
    public static class StepsConfiguration {
    }

    public static String readFile(String path) {
        try {
            return Files.readString(getFile("classpath:" + path).toPath(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RuntimeException("File cannot be read: " + path, e);
        }
    }
}