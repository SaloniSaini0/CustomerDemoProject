package com.pearl.hrms;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.scheduling.annotation.EnableAsync;

@EnableAsync
@EnableCaching
@SpringBootApplication
public class CustomerDemoProjectApplication {

	private static final Logger logger =
			LogManager.getLogger(CustomerDemoProjectApplication.class);

	public static void main(String[] args) {

		logger.info("Application STARTED");

		SpringApplication.run(CustomerDemoProjectApplication.class, args);

		logger.info("Application RUNNING");
	}
}
