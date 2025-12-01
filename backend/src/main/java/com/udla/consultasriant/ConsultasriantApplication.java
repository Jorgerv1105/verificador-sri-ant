package com.udla.consultasriant;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class ConsultasriantApplication {

    public static void main(String[] args) {
        SpringApplication.run(ConsultasriantApplication.class, args);
    }
}
