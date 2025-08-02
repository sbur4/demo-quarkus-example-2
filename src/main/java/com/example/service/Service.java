package com.example.service;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class Service {

    public String greeting(String name) {
        return "Hello " + (name != null ? name : "World");
    }
}
