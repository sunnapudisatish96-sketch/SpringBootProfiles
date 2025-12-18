package com.example3.tt.pro;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

import lombok.Data;

@Configuration
@PropertySource("classpath:custom.properties")
@Data
public class DatabaseConfig {
	@Value("${db.url}")
	private String dbUrl;
	@Value("${db.username}")
	private String username;
	@Value("${db.password}")
	private String password;
	
	public void printDbDetail() {
		System.out.println("DB URL:"+dbUrl);
		System.out.println("Username:"+username);
		System.out.println("Password:"+password);
	}

}
