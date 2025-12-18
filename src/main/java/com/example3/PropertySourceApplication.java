package com.example3;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.example3.tt.pro.DatabaseConfig;

@SpringBootApplication
public class PropertySourceApplication {

	public static void main(String[] args) {
		ApplicationContext context=SpringApplication.run(PropertySourceApplication.class, args);
	DatabaseConfig dbconfig=context.getBean(DatabaseConfig.class);
	dbconfig.printDbDetail();
	}
}
