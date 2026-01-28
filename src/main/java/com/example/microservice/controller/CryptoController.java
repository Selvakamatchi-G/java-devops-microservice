package com.example.microservice.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.HexFormat;
import java.util.Map;

@RestController
@RequestMapping(produces = MediaType.APPLICATION_JSON_VALUE)
public class CryptoController {

  // POST /hash with text/plain body -> returns SHA-256 hash
  @PostMapping(value = "/hash", consumes = MediaType.TEXT_PLAIN_VALUE)
  public Map<String, String> hash(@RequestBody String body) throws Exception {
    MessageDigest digest = MessageDigest.getInstance("SHA-256");
    byte[] hashedBytes = digest.digest(body.getBytes(StandardCharsets.UTF_8));
    String hex = HexFormat.of().formatHex(hashedBytes);
    return Map.of("sha256", hex);
  }
}
