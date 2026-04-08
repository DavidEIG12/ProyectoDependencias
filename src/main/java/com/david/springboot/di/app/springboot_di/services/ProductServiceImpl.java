package com.david.springboot.di.app.springboot_di.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.david.springboot.di.app.springboot_di.models.Product;
import com.david.springboot.di.app.springboot_di.repositories.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService{

    private ProductRepository repository;

    public ProductServiceImpl(@Qualifier("productFoo")ProductRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Product> findAll(){
        return repository.findAll().stream().map(p -> {
            Double priceImp = p.getPrice() * 0.9d;
            // Product newPro = new Product(p.getId() ,p.getName(), priceImp.longValue());
            Product newPro = (Product)p.clone();
            newPro.setPrice(priceImp.longValue());
            return newPro;
        }).collect(Collectors.toList());
    }

    @Override
    public Product findById(Long id){
        return repository.findById(id);
    }
}
