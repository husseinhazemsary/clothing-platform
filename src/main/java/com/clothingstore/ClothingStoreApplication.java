package com.clothingstore;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication  // 👈 this automatically scans all subpackages (controllers, services, etc.)
public class ClothingStoreApplication {
    public static void main(String[] args) {
        SpringApplication.run(ClothingStoreApplication.class, args);
    }
}
