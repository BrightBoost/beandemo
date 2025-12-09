package com.pluralsight.demo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class BeanConfig {
    // Strings are not normally beans - just for demo purpose
//    @Bean
//    public String magicDescription() {
//        return "hocus pocus";
//    }

    @Bean
    public Spell getSpell(@Value("${spell.description}") String description) {
        return new Spell(description);
    }
}
