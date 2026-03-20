package com.spring;

import org.springframework.stereotype.Component;

@Component
public class Certification {

    private String name = "Java Programming";

    public String getName() {
        return name;
    }
}