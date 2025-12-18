package com.example.api.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.api.entity.AppProperties;
import com.example.api.entity.BuildInfoProperties;
import com.example.api.response.ApiResponse;

import lombok.RequiredArgsConstructor;
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/info")
public class InfoController {


private final AppProperties appProperties;
private final BuildInfoProperties buildInfo;


@GetMapping
public ApiResponse appInfo() {
Map<String, Object> map = new HashMap<>();
map.put("supportEmail", appProperties.getSupportEmail());
map.put("featureXEnabled", appProperties.isFeatureXEnabled());
map.put("buildVersion", buildInfo.getVersion());
map.put("buildOwner", buildInfo.getOwner());


return new ApiResponse("SUCCESS", appProperties.getEnv(), map);
}
}