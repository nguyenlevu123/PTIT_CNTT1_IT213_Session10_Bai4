package com.rikkei.ss10.b4.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class CostAndLatencyTrackerService {

    private static final Logger log = LoggerFactory.getLogger(CostAndLatencyTrackerService.class);

    private static final double INPUT_COST_PER_1K = 0.00015; // $0.00015 per 1K input tokens
    private static final double OUTPUT_COST_PER_1K = 0.00060; // $0.00060 per 1K output tokens

    public Map<String, Object> trackCustomExecution(String modelName, int promptTokens, int completionTokens, long dbSearchMs, long llmGenMs) {
        long totalLatencyMs = dbSearchMs + llmGenMs;
        int totalTokens = promptTokens + completionTokens;

        double inputCost = (promptTokens / 1000.0) * INPUT_COST_PER_1K;
        double outputCost = (completionTokens / 1000.0) * OUTPUT_COST_PER_1K;
        double totalCostUSD = inputCost + outputCost;

        log.info("Reporting Trace Metrics to Langfuse API...");
        log.info("Model: {}, Prompt Tokens: {}, Completion Tokens: {}, Total Cost: ${}", modelName, promptTokens, completionTokens, String.format("%.6f", totalCostUSD));
        log.info("Latency Breakdown: DB Vector Search = {}ms, LLM Generation = {}ms, Total = {}ms", dbSearchMs, llmGenMs, totalLatencyMs);

        String bottleneck = dbSearchMs > llmGenMs ? "DB_VECTOR_SEARCH" : "LLM_GENERATION";
        log.info("Identified Latency Bottleneck: {}", bottleneck);

        return Map.of(
                "model", modelName,
                "promptTokens", promptTokens,
                "completionTokens", completionTokens,
                "totalTokens", totalTokens,
                "calculatedCostUSD", totalCostUSD,
                "dbSearchMs", dbSearchMs,
                "llmGenMs", llmGenMs,
                "totalLatencyMs", totalLatencyMs,
                "latencyBottleneck", bottleneck
        );
    }
}
