package com.example.microservice;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(
    webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
    properties = {
        "server.ssl.enabled=false",
        "server.port=0"
    }
)

class ApiTest {

  @Autowired
  private TestRestTemplate restTemplate;

  @Test
  void healthReturnsUp() {
    ResponseEntity<String> res = restTemplate.getForEntity("/health", String.class);
    assertThat(res.getStatusCode()).isEqualTo(HttpStatus.OK);
    assertThat(res.getBody()).contains("UP");
  }

  @Test
  void versionReturnsNameAndVersion() {
    ResponseEntity<String> res = restTemplate.getForEntity("/version", String.class);
    assertThat(res.getStatusCode()).isEqualTo(HttpStatus.OK);
    assertThat(res.getBody()).contains("java-devops-microservice");
    assertThat(res.getBody()).contains("1.0.0");
  }

  @Test
  void echoReturnsSameMessage() {
    ResponseEntity<String> res = restTemplate.getForEntity("/echo?msg=hello", String.class);
    assertThat(res.getStatusCode()).isEqualTo(HttpStatus.OK);
    assertThat(res.getBody()).contains("hello");
  }

  @Test
  void hashReturnsSha256() {
    HttpHeaders headers = new HttpHeaders();
    headers.setContentType(MediaType.TEXT_PLAIN);

    HttpEntity<String> req = new HttpEntity<>("abc", headers);
    ResponseEntity<String> res = restTemplate.postForEntity("/hash", req, String.class);

    assertThat(res.getStatusCode()).isEqualTo(HttpStatus.OK);
    assertThat(res.getBody()).contains("sha256");
  }
}