package com.pluralsight.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		ApplicationContext ac = SpringApplication.run(DemoApplication.class, args);
        for(String beanName : ac.getBeanDefinitionNames()) {
            System.out.println("Bean: " + beanName);
        }

        Spell spell = ac.getBean(Spell.class);
        System.out.println(spell.getDescription());

	}

}
