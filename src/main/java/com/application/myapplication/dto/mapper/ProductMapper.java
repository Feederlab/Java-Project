package com.application.myapplication.dto.mapper;

import com.application.myapplication.dto.response.CategoryDTOResponse;
import com.application.myapplication.dto.response.ProductDTOResponse;
import com.application.myapplication.entities.Product;

public class ProductMapper {

    public static ProductDTOResponse toDTO (Product product){

        ProductDTOResponse dto= new ProductDTOResponse();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setDescription(product.getDescription());
        dto.setCategory(CategoryMapper.toDTO(product.getCategory()));

        return dto;
    }

}
