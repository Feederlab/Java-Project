package com.application.myapplication.controller;

import com.application.myapplication.dto.response.ProductDTOResponse;

import com.application.myapplication.entities.Product;
import com.application.myapplication.services.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor

public class ProductController {

   private final ProductService productService;


   @GetMapping("/{id}")
    public ProductDTOResponse findById(@PathVariable Integer id){

       return productService.findById(id);
   }

    @GetMapping("/product/{id}")
    public Product findById1(@PathVariable Integer id){


        return productService.findById1(id);
    }


}
