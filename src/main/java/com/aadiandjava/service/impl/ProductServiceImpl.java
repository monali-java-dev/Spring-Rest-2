package com.aadiandjava.service.impl;
import com.aadiandjava.dto.ProductDto;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aadiandjava.entity.Product;
import com.aadiandjava.exception.ProductNotFoundException;
import com.aadiandjava.repo.ProductRepository;
import com.aadiandjava.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService {
	@Autowired
ProductRepository productRepository;
//    public List<Product> getProducts() {
//
//        Product product1 = new Product(1, "laptop", 4000.01, 10, "Electronic");
//        Product product2 = new Product(2, "mobile", 4000.02, 11, "Electronic");
//        Product product3 = new Product(3, "t shirt", 4000.03, 12, "Cloths");
//        Product product4 = new Product(4, "pen", 4000.04, 13, "Grocery");
//
//        return Arrays.asList(product1, product2, product3, product4);
//    }

    @Override
    public Product getProductById(Integer id) {
    	Optional<Product> byId = productRepository.findById(id);
    	if(byId.isPresent())
    	{
    		Product product = byId.get();
    		return product;
    	}

//        List<Product> allProducts = getProducts();
//
//        for (Product product : allProducts) {
//
//            if (product.getId().equals(id)) {
//                return product;
           
//}

        throw new ProductNotFoundException("Product not found for " + id);
    }

    @Override
    public List<Product> getAllproducts() {

       // return getProducts();
    	List<Product> all = productRepository.findAll();
    	return all;
    }

    @Override
    public String saveProduct(ProductDto productDto) {

        Product entity = new Product();

        entity.setId(productDto.getId());
        entity.setName(productDto.getName());
        entity.setCategory(productDto.getCategory());
        entity.setPrice(productDto.getPrice());
        entity.setQty(productDto.getQty());
        entity.setMfgDate(productDto.getMfgDate());
        entity.setExpDate(productDto.getExpDate());

        productRepository.save(entity);

        return "product save successfully";
    }

	@Override
	public Product getProductByName(String name) {
		// TODO Auto-generated method stub
	Product product=productRepository.findByName(name);
		if(product!=null)
		{
			return product;
		}
		 throw new ProductNotFoundException("Product not found for name " + name);
	}

	@Override
	public List<Product> findByCategory(String category) {
		// TODO Auto-generated method stub
		List<Product> products=productRepository.findByCategory(category);
		if(!products.isEmpty())
		{
			return products;
		}
		throw new ProductNotFoundException("product not found for categorey :"+category);
	}

	@Override
	public String deleteByID(Integer id) {
		// TODO Auto-generated method stub
	if(	productRepository.existsById(id))
	{
		productRepository.deleteById(id);
		return "Deleted Successfully";
	}
	throw new ProductNotFoundException("product not found for delete :"+id);
	}

	
	
	@Override
	public String updateProducteByID(Integer id, Product product) {
	    // code
	

	    Product existing = productRepository.findById(id)
	            .orElseThrow(() -> new ProductNotFoundException("Product not found with id : " + id));

	    existing.setName(product.getName());
	    existing.setCategory(product.getCategory());
	    existing.setPrice(product.getPrice());
	    existing.setMfgDate(product.getMfgDate());
	    existing.setQty(product.getQty());
	    existing.setExpDate(product.getExpDate());

	    productRepository.save(existing);

	    return "Product updated successfully";
	}
}

	
