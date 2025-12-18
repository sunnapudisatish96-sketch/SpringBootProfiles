package com.example1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.example1.ss.app.AppInfo;

@SpringBootApplication
public class ValueAnnotation1Application {

	public static void main(String[] args) {
		ApplicationContext context=SpringApplication.run(ValueAnnotation1Application.class, args);
	AppInfo appInfo=context.getBean(AppInfo.class);
	appInfo.printInfo();
	}

}
