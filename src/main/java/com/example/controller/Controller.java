package com.example.controller;

import com.example.service.Service;
import jakarta.enterprise.inject.Produces;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;

// http://localhost:8080/openapi
@Path("/api")
public class Controller {

    @Inject
    private Service myService;

    // http://localhost:8080/api
    @GET
    @Produces
    public String hello() {
        return "Hello RESTEasy";
    }

    // http://localhost:8080/api/custom
    @GET
    @Path("/custom")
    public String customGreeting(@QueryParam("name") String name) {
        return myService.greeting(name);
    }
}
