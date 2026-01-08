package org.example.config;

import org.springframework.boot.SpringBootConfiguration;
import org.springframework.context.annotation.ComponentScan;

@SpringBootConfiguration
@ComponentScan(basePackages = {
    "org.example.pages",
    "org.example.stepdefinitions",
    "org.example.manager",
    "org.example.utils"
})
public class SpringBootTestConfig {
}

