package com.api.tests.base;

import com.api.framework.client.ApiClient;
import com.api.framework.config.ConfigManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;

public abstract class BaseTest {

    protected static final Logger logger = LoggerFactory.getLogger(BaseTest.class);
    protected ApiClient apiClient;
    protected ConfigManager config;

    @BeforeSuite(alwaysRun = true)
    public void beforeSuite() {
        logger.info("========================================");
        logger.info("Starting API Test Suite");
        logger.info("Environment: {}", ConfigManager.getInstance().getEnvironmentName());
        logger.info("Base URL: {}", ConfigManager.getInstance().getBaseUrl());
        logger.info("========================================");
    }

    @BeforeClass(alwaysRun = true)
    public void setUp() {
        logger.info("Setting up test class: {}", this.getClass().getSimpleName());
        config = ConfigManager.getInstance();
        apiClient = new ApiClient();
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        logger.info("Tearing down test class: {}", this.getClass().getSimpleName());
    }
}
