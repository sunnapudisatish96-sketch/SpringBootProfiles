package com.example2.ss.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Data;

@Component
@ConfigurationProperties(prefix="app")
@Data
public class AppProperties {
	private String name;
	private String version;
	private String author;
	 public void printInfo() {
	        System.out.println("App Name: " + name);
	        System.out.println("App Version: " + version);
	        System.out.println("Author: " + author);
	    }
	}



