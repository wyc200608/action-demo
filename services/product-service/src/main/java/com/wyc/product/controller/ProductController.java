package com.wyc.product.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/product")
public class ProductController {

    @RequestMapping("/{code}")
    public Map<String, Object> findByCode(@PathVariable("code") String code) {
        return Map.of(
            "code", code,
            "name", "keyboard",
            "price", 199.00,
            "stock", 12
        );
    }
}
