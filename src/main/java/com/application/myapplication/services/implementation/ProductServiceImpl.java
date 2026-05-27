package com.application.myapplication.services.implementation;

import com.application.myapplication.dto.mapper.ProductMapper;
import com.application.myapplication.dto.response.ProductDTOResponse;
import com.application.myapplication.entities.Product;
import com.application.myapplication.repositories.ProductRepository;
import com.application.myapplication.services.ProductService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;


    @Override
    public ProductDTOResponse findById(Integer id) {

        Product product = productRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Prodotto non trovato"));

        return ProductMapper.toDTO(product);

    }

    @Override
    public Product findById1(Integer id) {
        return  productRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Prodotto non trovato"));
    }


}
