package com.application.myapplication.dto.mapper;

import com.application.myapplication.dto.response.CategoryDTOResponse;
import com.application.myapplication.entities.Category;

public class CategoryMapper {

    public static CategoryDTOResponse toDTO (Category category)
    {

        CategoryDTOResponse dto=new CategoryDTOResponse();

        dto.setId(category.getId());
        dto.setName(category.getName());
        return dto;
    }


}
