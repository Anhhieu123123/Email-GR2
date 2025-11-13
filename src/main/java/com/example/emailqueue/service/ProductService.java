package com.example.emailqueue.service;

import com.example.emailqueue.entity.Product;
import com.example.emailqueue.repository.ProductRepository;

import java.util.List;

public class ProductService {
    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }


    public List<Product> getAll() {
        return repo.findAll();
    }


    public Product getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }


    public Product create(Product product) {
        return repo.save(product);
    }
    public Product update(Long id, Product updateData) {
        Product p = getById(id);

        p.setName(updateData.getName());
        p.setDescription(updateData.getDescription());
        p.setPrice(updateData.getPrice());

        return repo.save(p);
    }


    public void delete(Long id) {
        repo.deleteById(id);
    }
}
