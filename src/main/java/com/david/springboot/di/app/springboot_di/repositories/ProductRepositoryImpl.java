package com.david.springboot.di.app.springboot_di.repositories;

import java.util.Arrays;
import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;
import org.springframework.web.context.annotation.RequestScope;

import com.david.springboot.di.app.springboot_di.models.Product;

@Primary
@RequestScope
@Repository("productList")
public class ProductRepositoryImpl implements ProductRepository{

    private List<Product> data;

    public ProductRepositoryImpl() {
        this.data = Arrays.asList(
            new Product(1L, "iPhone 17 Pro", 1400L),
            new Product(2L, "iPhone 17 Air", 1200L),
            new Product(3L, "MacBook Pro 14", 1700L),
            new Product(4L, "MacBook Air 13", 1500L)
        );
    }

    @Override
    public List<Product> findAll(){
        return data;
    }

    @Override
    public Product findById(Long id){
        return data.stream().filter(p -> p.getId().equals(id)).findFirst().orElse(null);
    }
}
