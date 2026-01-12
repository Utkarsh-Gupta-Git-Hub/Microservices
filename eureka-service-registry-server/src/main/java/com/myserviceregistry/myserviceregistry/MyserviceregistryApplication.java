package com.myserviceregistry.myserviceregistry;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class MyserviceregistryApplication {

	public static void main(String[] args) {
		SpringApplication.run(MyserviceregistryApplication.class, args);
	}

}
