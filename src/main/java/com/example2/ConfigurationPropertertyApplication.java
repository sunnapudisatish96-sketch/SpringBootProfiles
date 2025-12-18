package com.example2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.example2.ss.config.AppProperties;

@SpringBootApplication
public class ConfigurationPropertertyApplication {

	public static void main(String[] args) {
		ApplicationContext context=SpringApplication.run(ConfigurationPropertertyApplication.class, args);
	AppProperties appProps=context.getBean(AppProperties.class);
	appProps.printInfo();

}
}
