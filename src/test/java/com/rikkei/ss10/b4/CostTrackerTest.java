package com.rikkei.ss10.b4;

import com.rikkei.ss10.b4.service.CostAndLatencyTrackerService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class CostTrackerTest {

    @Autowired
    private CostAndLatencyTrackerService trackerService;

    @Test
    @DisplayName("CostAndLatencyTrackerService correctly calculates custom model cost and latency bottleneck")
    void testTrackCustomExecution() {
        Map<String, Object> metrics = trackerService.trackCustomExecution("llama3", 1000, 1000, 100L, 500L);

        assertNotNull(metrics);
        assertEquals(2000, metrics.get("totalTokens"));
        assertEquals("LLM_GENERATION", metrics.get("latencyBottleneck"));
        assertEquals(0.00075, (Double) metrics.get("calculatedCostUSD"), 0.00001);
    }
}
