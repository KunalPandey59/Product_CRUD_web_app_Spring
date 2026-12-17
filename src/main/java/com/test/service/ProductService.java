package com.test.service;

import java.util.List;

import com.test.model.Product;

import jakarta.validation.Valid;

public interface ProductService {

	List<Product> getAllProduct();

	boolean removeProduct(int pid);

	boolean insertProduct(@Valid Product product);

	Product getById(int pid);

	boolean updateProduct(@Valid Product product);

}
