package com.stitchcraft.studio.agent;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.*;

/**
 * Claude API Client
 *
 * Integrates with Anthropic's Claude API for runtime agent execution.
 * Uses the Messages API to execute agent prompts with MCP tool access.
 *
 * See: https://docs.anthropic.com/claude/reference/messages-api
 */
@Component
@Slf4j
public class ClaudeApiClient {

    @Value("${claude.api.key:}")
    private String apiKey;

    @Value("${claude.api.model:claude-sonnet-4-5-20250929}")
    private String model;

    @Value("${claude.api.endpoint:https://api.anthropic.com/v1/messages}")
    private String apiEndpoint;

    @Value("${claude.api.max-tokens:4096}")
    private int maxTokens;

    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;

    public ClaudeApiClient(RestTemplate restTemplate, ObjectMapper objectMapper) {
        this.restTemplate = restTemplate;
        this.objectMapper = objectMapper;
    }

    /**
     * Execute an agent prompt via Claude API
     *
     * @param systemPrompt The system-level instructions for the agent
     * @param userPrompt   The user's task/query for the agent
     * @param tools        Optional MCP tools to make available
     * @return Agent response as text
     */
    public String executeAgent(String systemPrompt, String userPrompt, List<Map<String, Object>> tools) {
        if (apiKey == null || apiKey.isEmpty()) {
            log.warn("Claude API key not configured. Using mock response.");
            return generateMockResponse(userPrompt);
        }

        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set("x-api-key", apiKey);
            headers.set("anthropic-version", "2023-06-01");

            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("model", model);
            requestBody.put("max_tokens", maxTokens);
            requestBody.put("system", systemPrompt);

            // Messages array with user message
            List<Map<String, Object>> messages = new ArrayList<>();
            Map<String, Object> userMessage = new HashMap<>();
            userMessage.put("role", "user");
            userMessage.put("content", userPrompt);
            messages.add(userMessage);
            requestBody.put("messages", messages);

            // Add tools if provided (for MCP integration)
            if (tools != null && !tools.isEmpty()) {
                requestBody.put("tools", tools);
            }

            log.debug("Sending request to Claude API: model={}, prompt_length={}", model, userPrompt.length());

            HttpEntity<Map<String, Object>> request = new HttpEntity<>(requestBody, headers);
            ResponseEntity<String> response = restTemplate.exchange(
                apiEndpoint,
                HttpMethod.POST,
                request,
                String.class
            );

            if (response.getStatusCode() == HttpStatus.OK) {
                JsonNode responseJson = objectMapper.readTree(response.getBody());
                JsonNode content = responseJson.get("content");

                if (content != null && content.isArray() && content.size() > 0) {
                    JsonNode firstContent = content.get(0);
                    String text = firstContent.get("text").asText();
                    log.info("Claude API response received: {} tokens used",
                             responseJson.get("usage").get("output_tokens").asInt());
                    return text;
                }
            }

            log.error("Unexpected response from Claude API: {}", response.getStatusCode());
            return "Error: Unexpected API response";

        } catch (Exception e) {
            log.error("Failed to call Claude API", e);
            return "Error executing agent: " + e.getMessage();
        }
    }

    /**
     * Simple overload without tools
     */
    public String executeAgent(String systemPrompt, String userPrompt) {
        return executeAgent(systemPrompt, userPrompt, null);
    }

    /**
     * Generate mock response when API key not configured (for development/testing)
     */
    private String generateMockResponse(String userPrompt) {
        String lower = userPrompt.toLowerCase();

        if (lower.contains("inventory") || lower.contains("stock")) {
            return """
                🌸 Inventory Check - Mock Response

                💝 CRITICAL ALERTS
                - Coral Cotton | Coral | Current: 2.5 yards | Need: 5 yards | Est. Cost: $35.00
                - Gold Metallic Thread | Gold | Current: 1 spool | Need: 3 spools | Est. Cost: $10.50

                ⚠️ LOW STOCK WARNINGS
                - Navy Cotton running low (4 yards remaining)

                ✨ All other materials look gorgeous! 🌸

                💰 RECOMMENDED ORDERS
                Total estimated cost: $45.50
                """;
        }

        if (lower.contains("order") || lower.contains("price")) {
            return """
                🛍️ Order Optimization - Mock Response

                📦 ORDER DETAILS
                - Product: Coozie × 12
                - Estimated Time: 3 hours

                💝 RECOMMENDED MATERIALS
                ✨ Fabric: Coral Cotton (6 yards needed, 10 available)
                🎨 Thread: Gold Metallic

                💰 PRICING BREAKDOWN
                - Materials: $42.00
                - Labor: $90.00 (3 hours @ $30/hr)
                - Subtotal: $132.00
                - Markup (30%): $39.60
                ━━━━━━━━━━━━━━━━━━
                TOTAL: $171.60
                """;
        }

        if (lower.contains("design") || lower.contains("suggest")) {
            return """
                🎨 Design Suggestions - Mock Response

                ✨ PERFECT FOR YOU

                🌟 Design #1: Geometric Chevron
                   Style: Modern
                   Complexity: Medium
                   Why this?: Matches your love of modern designs!

                   Suggested Colors:
                   💝 Coral - Your favorite!
                   🎨 Navy - Beautiful accent

                   Materials Needed: 0.5 yards @ $7/yd = $3.50
                   Time: 20 minutes
                """;
        }

        if (lower.contains("report") || lower.contains("analytics")) {
            return """
                📊 Business Report - Mock Response

                ✨ EXECUTIVE SUMMARY
                Total Revenue: $5,420.50 (+15% vs last month)
                Orders: 48 (+8% vs last month)
                Average Order: $112.93
                New Customers: 8

                🏆 TOP PRODUCTS
                1. Coozies: 28 orders | $3,360 (62% of revenue)
                2. Bowl Holders: 15 orders | $1,800 (33%)
                3. Repairs: 5 orders | $260.50 (5%)

                Keep up the gorgeous work! 🌸✨
                """;
        }

        if (lower.contains("customer") || lower.contains("insight")) {
            return """
                💖 Customer Insights - Mock Response

                👤 PROFILE OVERVIEW
                Name: Sarah Johnson
                Tier: 🌷 Flourishing
                Status: ✅ Active (12 days since last order)

                💰 VALUE METRICS
                Lifetime Value: $687.50
                Total Orders: 8
                Average Order: $85.94

                💝 PREFERENCES
                Favorite Products: Coozies (5 orders)
                Favorite Colors: 🎨 Blue, Gold, Coral

                🎯 RECOMMENDATIONS
                - Suggest matching bowl holders in team colors
                - New blue fabric arrivals coming soon!
                """;
        }

        return "Mock agent response for: " + userPrompt;
    }

    /**
     * Check if Claude API is configured
     */
    public boolean isConfigured() {
        return apiKey != null && !apiKey.isEmpty();
    }

    /**
     * Get configuration status for diagnostics
     */
    public Map<String, Object> getStatus() {
        Map<String, Object> status = new HashMap<>();
        status.put("configured", isConfigured());
        status.put("model", model);
        status.put("endpoint", apiEndpoint);
        status.put("maxTokens", maxTokens);
        status.put("apiKeyPresent", apiKey != null && !apiKey.isEmpty());
        return status;
    }
}
