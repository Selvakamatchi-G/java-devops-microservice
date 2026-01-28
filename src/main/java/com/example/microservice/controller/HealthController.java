package com.example.microservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.example.microservice.MetricsService;
import java.util.Map;

@RestController
public class HealthController {

  private final MetricsService metricsService;

  public HealthController(MetricsService metricsService) {
    this.metricsService = metricsService;
  }

  @GetMapping("/health")
  public Map<String, String> health() {
    metricsService.incrementRequests();
    return Map.of("status", "UP");
  }

  @GetMapping("/version")
  public Map<String, String> version() {
    metricsService.incrementRequests();
    return Map.of("name", "java-devops-microservice", "version", "1.0.0");
  }

  @GetMapping("/echo")
  public Map<String, String> echo(@RequestParam(name = "msg", defaultValue = "") String msg) {
    metricsService.incrementRequests();
    return Map.of("echo", msg);
  }

  @GetMapping("/metrics")
  public Map<String, Object> metrics() {
    return Map.of(
        "requestsTotal", metricsService.getRequestsTotal(),
        "uptimeSeconds", metricsService.getUptimeSeconds()
    );
  }
}
