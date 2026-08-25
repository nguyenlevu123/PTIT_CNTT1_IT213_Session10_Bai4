package com.rikkei.ss10.b4;

import com.rikkei.ss10.b4.service.CostAndLatencyTrackerService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Map;

@SpringBootApplication
public class Application implements CommandLineRunner {

    private final CostAndLatencyTrackerService trackerService;

    public Application(CostAndLatencyTrackerService trackerService) {
        this.trackerService = trackerService;
    }

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("=================================================");
        System.out.println("   LANGFUSE COST & LATENCY TRACKER - BÀI 4 (SS10)");
        System.out.println("=================================================");

        Map<String, Object> metrics = trackerService.trackCustomExecution(
                "ollama-llama3-local",
                1250,
                480,
                120L,
                1850L
        );

        System.out.println("Extracted Observability Metrics:");
        metrics.forEach((k, v) -> System.out.println(" - " + k + ": " + v));
        System.out.println("=================================================");
    }
}
