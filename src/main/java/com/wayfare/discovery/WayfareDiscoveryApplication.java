package com.wayfare.discovery;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class WayfareDiscoveryApplication {

	public static void main(String[] args) {
		SpringApplication.run(WayfareDiscoveryApplication.class, args);
	}

}
