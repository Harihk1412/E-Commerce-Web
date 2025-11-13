package com.ecommerce.backend.Controllers;

import com.ecommerce.backend.model.Product;
import com.ecommerce.backend.Repository.ProductRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin("*")
public class ProductController {

    private final ProductRepository repo;

    public ProductController(ProductRepository repo){
        this.repo = repo;
    }

    @GetMapping
    public List<Product> getAll(){
        return repo.findAll();
    }

    @PostMapping
    public Product add(@RequestBody Product p){
        return repo.save(p);
    }
}
