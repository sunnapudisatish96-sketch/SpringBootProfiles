package com.example.api.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.api.entity.AppProperties;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/health")
public class HealthController {


private final AppProperties appProperties;


@GetMapping
public Map<String, String> health() {
Map<String, String> map = new HashMap<>();
map.put("status", "UP");
map.put("environment", appProperties.getEnv());
return map;
}
}