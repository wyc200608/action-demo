package com.wyc.order.controller;

import com.wyc.order.feign.ProductFeignClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    ProductFeignClient productFeignClient;

    @GetMapping("/preview/{code}")
    public Map<String, Object> preview(@PathVariable("code") String code) {
        return Map.of("message", "preview success", "product", productFeignClient.findByCode(code));
    }
}
