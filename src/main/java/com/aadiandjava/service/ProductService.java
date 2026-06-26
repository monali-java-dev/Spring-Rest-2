package com.aadiandjava.service;

import java.util.List;

import com.aadiandjava.dto.ProductDto;
import com.aadiandjava.entity.Product;

public interface ProductService {

    Product getProductById(Integer id);

    List<Product> getAllproducts();
    String saveProduct(ProductDto productDto);
  Product  getProductByName(String name);
List<Product>  findByCategory(String category);
String deleteByID(Integer id);
String updateProducteByID(Integer id, Product product);
    
}