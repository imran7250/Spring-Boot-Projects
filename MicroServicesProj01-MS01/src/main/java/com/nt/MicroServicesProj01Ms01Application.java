package com.nt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class MicroServicesProj01Ms01Application {
    public static void main(String[] args) {
        SpringApplication.run(MicroServicesProj01Ms01Application.class, args);
    }
}
