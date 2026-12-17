package com.test.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.test.dao.ProductDao;
import com.test.model.Product;

import jakarta.validation.Valid;

@Service
public class ProductServiceImpl implements ProductService{

	@Autowired
	private ProductDao pdao;

	@Override
	public List<Product> getAllProduct() {
		
		return pdao.getAllProduct();
	}

	@Override
	public boolean removeProduct(int pid) {
		
		return pdao.deleteProduct(pid);
	}

	@Override
	public boolean insertProduct(@Valid Product product) {
		
		return pdao.addNewProduct(product);
	}

	@Override
	public Product getById(int pid) {
		
		return pdao.getProductById(pid);
	}

	@Override
	public boolean updateProduct(@Valid Product product) {
		
		return pdao.updateProduct(product);
	}
	
}
