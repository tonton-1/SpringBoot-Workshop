package com.example.crudproductapi.controller;

import com.example.crudproductapi.entity.Product;
import com.example.crudproductapi.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {
    private ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }




    @PostMapping("/products")
    public Product addProduct(@Valid @RequestBody Product product){
        product.setId(null);
        return productService.saveProduct(product);
    }

    @GetMapping("/products")
    public List<Product> getAllProducts(){
        return productService.findAllProducts();
    }

    @GetMapping("/products/{id}")
    public Product findProducts(@PathVariable Integer id){
        return productService.findProductsById(id);
    }

    @DeleteMapping("/products/{id}")
    public String deleteProduct(@PathVariable Integer id){

      return productService.deleteProductsById(id);
    }


    @PutMapping("/products")
    public Product saveProduct(@Valid @RequestBody Product product){
        productService.updateProduct(product);
        return product;
    }



}
