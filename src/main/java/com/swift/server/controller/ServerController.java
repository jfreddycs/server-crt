package com.swift.server.controller;


import io.micrometer.core.annotation.Timed;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/v1")
public class ServerController {

    private static final Logger logger = LoggerFactory.getLogger(ServerController.class);

    @GetMapping("/public/health")
    @Timed(value = "server.public.health", description = "Time taken to process public health check")
    public ResponseEntity<Map<String, Object>> publicHealth() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "UP");
        response.put("service", "certificate-server");
        response.put("timestamp", LocalDateTime.now().toString());
        response.put("version", "1.0.0");
        response.put("authentication", "none");

        return ResponseEntity.ok(response);
    }

    @GetMapping("/hello")
    @Timed(value = "server.hello.endpoint", description = "Time taken to process hello endpoint")
    public ResponseEntity<Map<String, Object>> hello(Authentication authentication) {
        String message = String.format("Hello %s! Certificate authentication successful.",
                authentication.getName());

        logger.info("Hello endpoint accessed by: {}", authentication.getName());

        Map<String, Object> response = new HashMap<>();
        response.put("message", message);
        response.put("timestamp", LocalDateTime.now().toString());
        response.put("principal", authentication.getName());
        response.put("authorities", authentication.getAuthorities().toString());
        response.put("status", "success");
        response.put("authentication", "certificate");

        return ResponseEntity.ok(response);
    }

    @PostMapping("/echo")
    @Timed(value = "server.echo.endpoint", description = "Time taken to process echo endpoint")
    public ResponseEntity<Map<String, Object>> echo(
            @RequestBody Map<String, Object> request,
            Authentication authentication) {

        logger.info("Echo endpoint accessed by: {} with data: {}", authentication.getName(), request);

        Map<String, Object> response = new HashMap<>();
        response.put("received", request);
        response.put("authenticatedUser", authentication.getName());
        response.put("timestamp", LocalDateTime.now().toString());
        response.put("status", "success");
        response.put("authentication", "certificate");

        return ResponseEntity.ok(response);
    }

    @GetMapping("/secure-data")
    @PreAuthorize("hasRole('USER')")
    @Timed(value = "server.secure.data.endpoint", description = "Time taken to process secure data endpoint")
    public ResponseEntity<Map<String, Object>> getSecureData(Authentication authentication) {

        logger.info("Secure data accessed by: {}", authentication.getName());

        Map<String, Object> response = new HashMap<>();
        response.put("data", "This is sensitive information protected by certificate authentication");
        response.put("accessedBy", authentication.getName());
        response.put("accessTime", LocalDateTime.now().toString());
        response.put("securityLevel", "HIGH");
        response.put("status", "success");
        response.put("authentication", "certificate");
        response.put("authorization", "ROLE_USER");

        return ResponseEntity.ok(response);
    }

    @GetMapping("/admin/data")
    @PreAuthorize("hasRole('ADMIN')")
    @Timed(value = "server.admin.data.endpoint", description = "Time taken to process admin data endpoint")
    public ResponseEntity<Map<String, Object>> getAdminData(Authentication authentication) {

        logger.info("Admin data accessed by: {}", authentication.getName());

        Map<String, Object> response = new HashMap<>();
        response.put("data", "This is admin-only information requiring elevated privileges");
        response.put("accessedBy", authentication.getName());
        response.put("accessTime", LocalDateTime.now().toString());
        response.put("securityLevel", "ADMIN");
        response.put("status", "success");
        response.put("authentication", "certificate");
        response.put("authorization", "ROLE_ADMIN");

        return ResponseEntity.ok(response);
    }

    @GetMapping("/service/data")
    @PreAuthorize("hasRole('SERVICE')")
    @Timed(value = "server.service.data.endpoint", description = "Time taken to process service data endpoint")
    public ResponseEntity<Map<String, Object>> getServiceData(Authentication authentication) {

        logger.info("Service data accessed by: {}", authentication.getName());

        Map<String, Object> response = new HashMap<>();
        response.put("data", "This is service-to-service communication data");
        response.put("accessedBy", authentication.getName());
        response.put("accessTime", LocalDateTime.now().toString());
        response.put("securityLevel", "SERVICE");
        response.put("status", "success");
        response.put("authentication", "certificate");
        response.put("authorization", "ROLE_SERVICE");

        return ResponseEntity.ok(response);
    }

    @GetMapping("/user/info")
    @PreAuthorize("isAuthenticated()")
    @Timed(value = "server.user.info.endpoint", description = "Time taken to process user info endpoint")
    public ResponseEntity<Map<String, Object>> getUserInfo(Authentication authentication) {

        Map<String, Object> response = new HashMap<>();
        response.put("username", authentication.getName());
        response.put("authorities", authentication.getAuthorities());
        response.put("authenticated", authentication.isAuthenticated());
        response.put("timestamp", LocalDateTime.now().toString());
        response.put("authenticationType", authentication.getClass().getSimpleName());

        return ResponseEntity.ok(response);
    }
}