package com.example.bugwatch;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class BugWatchApplication {
  public static void main(String[] args) {
    SpringApplication.run(BugWatchApplication.class, args);
  }
}
