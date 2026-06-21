package com.sridhar.srms;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Smoke test: verifies the Spring application context starts successfully.
 * Runs against an in-memory H2 database (see src/test/resources/application.properties),
 * so no MySQL server is needed to build the project.
 */
@SpringBootTest
class StudentResultManagementApplicationTests {

    @Test
    void contextLoads() {
    }
}
