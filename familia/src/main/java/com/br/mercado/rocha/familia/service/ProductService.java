package com.br.mercado.rocha.familia.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.br.mercado.rocha.familia.model.Product;
import com.br.mercado.rocha.familia.record.ProductDto;
import com.br.mercado.rocha.familia.repository.ProductRepository;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repository;

    public Product save(ProductDto data) {
        Product product = new Product(data.name(), data.amount(), data.price());
        return repository.save(product);

    }

    public List<Product> listAll() {
        return repository.findAll();
    }

    public Product listProduct(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));

    }

    public String deleteProduct(Long id) {
        repository.deleteById(id);
        return "Product Deleted";
    }

    public Product updateProduct(Long id, ProductDto data) {
        Optional<Product> proOptional = repository.findById(id);
        if (proOptional.isPresent()) {
            Product product = proOptional.get();
            product.setName(data.name() != null ? data.name() : product.getName());
            product.setAmount(data.amount() != 0 && data.amount() > 0 ? data.amount() : product.getAmount());
            product.setPrice(data.price() != 0 && data.price() > 0 ? data.price() : product.getPrice());
            return repository.save(product);

        }
        return null;
    }

}
