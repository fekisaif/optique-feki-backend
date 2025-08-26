package com.feki.optique.controller;

import com.feki.optique.model.Product;
import com.feki.optique.repository.ProductRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin("*")
public class ProductController {

    private final ProductRepository productRepository;

    public ProductController(ProductRepository repo) {
        this.productRepository = repo;
    }

}
