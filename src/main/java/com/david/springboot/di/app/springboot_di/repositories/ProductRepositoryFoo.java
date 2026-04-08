package com.david.springboot.di.app.springboot_di.repositories;

import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.david.springboot.di.app.springboot_di.models.Product;

@Repository("productFoo")
public class ProductRepositoryFoo implements ProductRepository{

    @Override
    public List<Product> findAll() {
        return Collections.singletonList(new Product(5L, "Teclado Gaming", 200L));
    }

    @Override
    public Product findById(Long id) {
        return new Product(id, "Teclado Gaming", 200L);
    }

}
