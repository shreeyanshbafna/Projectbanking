package com.bank.customeraccsvc.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;

@RestController
public class ApiInfoController {

    private final RequestMappingHandlerMapping handlerMapping;

    public ApiInfoController(@Qualifier("requestMappingHandlerMapping") RequestMappingHandlerMapping handlerMapping) {
        this.handlerMapping = handlerMapping;
    }

    @GetMapping("/api-list")
    public List<String> getAllApiEndpoints() {
        return handlerMapping.getHandlerMethods().entrySet().stream()
                .map(entry -> entry.getKey().getMethodsCondition() + " " + entry.getKey().getPatternsCondition())
                .filter(path -> !path.contains("actuator"))
                .collect(Collectors.toList());
    }
}