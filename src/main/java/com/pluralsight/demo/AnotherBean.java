package com.pluralsight.demo;

import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
public class AnotherBean {
    public AnotherBean(int x) {
        System.out.println("in the constructor of AnotherBean");
    }
}
