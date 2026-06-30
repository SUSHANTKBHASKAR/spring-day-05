package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductServerController {

    @GetMapping("/product")
    public String getProduct() {
        return "Laptop";
    }
}
