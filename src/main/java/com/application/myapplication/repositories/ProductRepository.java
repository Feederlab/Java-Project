package com.application.myapplication.repositories;

import com.application.myapplication.entities.Product;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product,Integer> {

    @Override
    @EntityGraph(attributePaths = "category")
    Optional<Product> findById(Integer integer);
}
