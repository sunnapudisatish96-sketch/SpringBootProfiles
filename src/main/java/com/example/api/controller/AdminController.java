package com.example.api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.api.entity.AppProperties;
import com.example.api.response.ApiResponse;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/admin")
public class AdminController {


private final AppProperties appProperties;


@GetMapping("/feature-x")
public ApiResponse featureXStatus() {
String msg;
if (appProperties.isFeatureXEnabled()) {
msg = "Feature X is ENABLED";
} else {
msg = "Feature X is DISABLED";
}
return new ApiResponse("OK", appProperties.getEnv(), msg);
}
}