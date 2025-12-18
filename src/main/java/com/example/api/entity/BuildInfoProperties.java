package com.example.api.entity;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Data;

@Component
@ConfigurationProperties(prefix = "build")
@Data
public class BuildInfoProperties {
private String version;
private String owner;
}