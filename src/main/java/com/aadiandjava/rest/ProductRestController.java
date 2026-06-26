package com.aadiandjava.rest;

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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.aadiandjava.dto.ProductDto;
import com.aadiandjava.entity.Product;
import com.aadiandjava.service.ProductService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1") // http://localhost:8080/api/v1/products in postman
public class ProductRestController {

    @Autowired
    ProductService productService;

//     @GetMapping("/product/{id}")
//     public Product getProductById(@PathVariable Integer id) {
//     Product product = productService.getProductById(id);
//     return product;
//     }

    // @GetMapping("/products")
    // public List<Product> getAllProducts()
    // {
    //     List<Product> allproducts = productService.getAllproducts();
    //     return allproducts;
    // }
    @GetMapping("/byname")
public ResponseEntity<Product>getProductByName(@RequestParam String name)
{
	Product product = productService.getProductByName(name);
	return new ResponseEntity<Product>(product,HttpStatus.OK);
}
    @GetMapping("/bycategory")
    public ResponseEntity<List<Product>> getProductByCategory(@RequestParam String category) {

        List<Product> products = productService.findByCategory(category);

        return new ResponseEntity<List<Product>>(products, HttpStatus.OK);
    }
    @GetMapping("/product/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Integer id) {
        // public ResponseEntity<?> getProductById(@PathVariable Integer id){

        Product product = productService.getProductById(id);

        if (product == null) {
            return new ResponseEntity<Product>(product, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        // return new ResponseEntity<Product>(product,HttpStatus.OK);
        return new ResponseEntity<Product>(product, HttpStatus.OK); // bad for client something is missing
    }

    // return new ResponseEntity<?>("something went wrong",HttpStatus.CREATED);
@PostMapping("/save")
    public ResponseEntity<String> save( @Valid @RequestBody ProductDto productDto)
    {
    	String msg=productService.saveProduct(productDto);
    	return new ResponseEntity<String>(msg,HttpStatus.CREATED);
    }
    //Adding validation annotation are not  recomed in entity
//DTO- data transfer object 
//in postman we ssend data that data goes to entity and entity to databases 
//for security we transfer data postman _->to dto -> entity->Mysql 
//DTO is protection layer between client and server 

    
    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProducts() {

        List<Product> allproducts = productService.getAllproducts();

        return new ResponseEntity<List<Product>>(allproducts, HttpStatus.OK);
    }
    
    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateByid(@PathVariable Integer id,
                                             @RequestBody Product product) {

        String msg = productService.updateProducteByID(id, product);

        return new ResponseEntity<>(msg, HttpStatus.OK);
    }
    
}