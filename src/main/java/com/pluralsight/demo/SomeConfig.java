package com.pluralsight.demo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Configuration
public class SomeConfig {
//    @Bean
//    public String normallyStringsArentBeans() {
//        return "Blabla";
//    }

    @Bean
    public Integer test() {
        return 5;
    }

}
