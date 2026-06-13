package com.example.productcatalogservice_may2026.controllers;



import com.example.productcatalogservice_may2026.dtos.ProductDto;
import com.example.productcatalogservice_may2026.models.Category;
import com.example.productcatalogservice_may2026.models.Product;
import com.example.productcatalogservice_may2026.services.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;


@RestController
public class ProductController {

    //    APIS
//    bean == singleton Object
    @Autowired
    private IProductService productService;


    @GetMapping("/products")
    public List<ProductDto> getAllProducts() {

    }

    @GetMapping("/products/{catId}/{prodId}")
    public ProductDto getProductById(@PathVariable("catId") Long categoryId,
                                  @PathVariable("prodId") Long productId){

    }

    @PostMapping("/products")
    public ProductDto createProduct(@RequestBody ProductDto input)
    {
        return input;
    }

    @PutMapping("/products/{id}")
    public ProductDto replaceProduct(@PathVariable("id") Long productId, @RequestBody ProductDto input)
    {
        input.setId(productId);
        return input;
    }


    @PatchMapping("/products/{id}")
    public ProductDto editProduct(@PathVariable("id") Long productId, @RequestBody ProductDto input)
    {
        input.setId(productId);
        return input;
    }


    @DeleteMapping("/products/{id}")
    public void deleteProduct (@PathVariable("id") Long productId)
    {
        return;
    }

    //TODO 8/6 -: ADD PUT, PATCH, DELETE APIS
}
