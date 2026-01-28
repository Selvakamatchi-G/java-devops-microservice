package com.example.microservice;

import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class MetricsService {

  private final Instant startTime = Instant.now();
  private final AtomicLong requestsTotal = new AtomicLong(0);

  public void incrementRequests() {
    requestsTotal.incrementAndGet();
  }

  public long getRequestsTotal() {
    return requestsTotal.get();
  }

  public long getUptimeSeconds() {
    return Duration.between(startTime, Instant.now()).getSeconds();
  }
}
