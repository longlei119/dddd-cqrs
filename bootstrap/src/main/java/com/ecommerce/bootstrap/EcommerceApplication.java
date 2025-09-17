package com.ecommerce.bootstrap;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * 电商应用启动类
 */
@SpringBootApplication(scanBasePackages = "com.ecommerce")
@EntityScan("com.ecommerce.infrastructure.persistence")
@EnableJpaRepositories("com.ecommerce.infrastructure.persistence")
public class EcommerceApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(EcommerceApplication.class, args);
    }
}