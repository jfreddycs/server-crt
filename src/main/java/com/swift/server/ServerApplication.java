package com.swift.server;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;

@SpringBootApplication
public class ServerApplication {

    private static final Logger logger = LoggerFactory.getLogger(ServerApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(ServerApplication.class, args);
    }

    @EventListener(ApplicationReadyEvent.class)
    public void onApplicationReady() {
        logger.info("✅ Certificate Server started successfully!");
        logger.info("🔐 Server URL: https://localhost:8443/api");
        logger.info("📊 Actuator:   https://localhost:8443/api/management/health");
        logger.info("🌐 Public API: https://localhost:8443/api/v1/public/health");
        logger.info("🔑 Security:   Client certificate authentication required");
        logger.info("⚡ SSL/TLS:    Mutual TLS (mTLS) enabled");
        logger.info("🎯 Roles:      USER, ADMIN, SERVICE, GUEST");
    }

}
