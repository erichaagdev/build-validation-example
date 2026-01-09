package com.example;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

@SpringBootTest
final class BuildValidationApplicationTest {

    @BeforeAll
    static void setUp() throws IOException {
        var applicationPropertiesMain =  Path.of("src/main/resources/application.properties");
        var applicationPropertiesTest =  Path.of("src/test/resources/application.properties");
        if (!applicationPropertiesTest.toFile().exists()) {
            applicationPropertiesTest.toFile().getParentFile().mkdirs();

            // This avoids having to maintain the same properties file in two places.
            Files.copy(applicationPropertiesMain, applicationPropertiesTest);
        }
    }

    @Test
    void contextLoads() {
    }
}
