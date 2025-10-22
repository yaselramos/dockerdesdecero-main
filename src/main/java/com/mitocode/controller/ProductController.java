package com.mitocode.controller;

import com.mitocode.model.Product;
import com.mitocode.service.ProductService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    @Autowired
     ProductService service;

    @GetMapping
    public List<Product> listAll(){
        return service.findAll();
    }

    @PostMapping
    public Product save(@RequestBody Product product){
        return service.save(product);
    }
}
