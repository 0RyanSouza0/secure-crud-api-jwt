package com.br.mercado.rocha.familia.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.br.mercado.rocha.familia.model.Product;
import com.br.mercado.rocha.familia.record.ProductDto;
import com.br.mercado.rocha.familia.service.ProductService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;

@SecurityRequirement(name = "bearerAuth")
@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService service;

    @Operation(description = "Logue como ADMIN ou USER")
    @GetMapping("/list-all")
    public ResponseEntity<List<Product>> listAll() {
        try {
            return new ResponseEntity(service.listAll(), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @Operation(description = "Logue como ADMIN ")
    @PostMapping("/register")
    public ResponseEntity<Product> save(@RequestBody @Valid ProductDto data) {
        try {
            Product product = service.save(data);
            return ResponseEntity.status(HttpStatus.CREATED).body(product);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);
        }
    }

    @Operation(description = "Logue como ADMIN ")
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        try {
            return new ResponseEntity(service.deleteProduct(id), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);
        }
    }

    @Operation(description = "Logue como ADMIN ")
    @PutMapping("/update/{id}")
    public ResponseEntity<String> update(@RequestBody @Valid ProductDto data, @PathVariable Long id) {
        try {
            return new ResponseEntity(service.updateProduct(id, data), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);
        }
    }

}
