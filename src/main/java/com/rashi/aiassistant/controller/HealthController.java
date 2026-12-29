
package com.rashi.aiassistant.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1")
public class HealthController {

    @GetMapping("/health")
    public Map<String, String> healthCheck() {

        return Map.of(
                "status", "UP",
                "application", "AI Knowledge Assistant",
                "message", "Application is running successfully"
        );
    }

    @GetMapping("/assistant/info")
    public Map<String, String> assistantInfo() {

        return Map.of(
                "name", "AI Knowledge Assistant",
                "version", "1.0",
                "description",
                "Intelligent document-based AI assistant"
        );
    }
}
