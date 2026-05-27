package com.application.myapplication.services;

import com.application.myapplication.dto.response.ProductDTOResponse;
import com.application.myapplication.entities.Product;
import org.springframework.stereotype.Service;

public interface ProductService {

    public ProductDTOResponse findById(Integer id);


    public Product findById1(Integer id);

}






