package com.test.dao;

import java.util.List;

import com.test.model.Product;

import jakarta.validation.Valid;

public interface ProductDao {

	List<Product> getAllProduct();

	boolean deleteProduct(int pid);

	boolean addNewProduct(@Valid Product product);

	Product getProductById(int pid);

	boolean updateProduct(@Valid Product product);

}
