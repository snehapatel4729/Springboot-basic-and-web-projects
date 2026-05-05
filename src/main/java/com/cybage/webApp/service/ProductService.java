package com.cybage.webApp.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import com.cybage.webApp.model.Product;

@Service
public class ProductService {

	public List<Product> products = new ArrayList<>(Arrays.asList(
			                        new Product(101,"IPhone",50000), 
			                        new Product(102,"Camera",89000)));
	
	public List<Product> getProducts(){
		return products;
	}
	
	
	public Product getProductById(int prodId) {
		return products.stream()
				.filter(p -> p.getProdId() == prodId)
				.findFirst().get();
	}
	
	public void addProduct(Product prod) {
		products.add(prod);
	}
	
	public void updateProduct(Product prod) {
		int index=0;
		for(int i=0; i<products.size();i++)
			if(products.get(i).getProdId() == prod.getProdId())
		
		products.set(i, prod);
	}
	
	public void deleteProduct(int prodId) {
		int index=0;
		
		for(int i=0; i<products.size();i++)
			if(products.get(i).getProdId() == prodId)
				index = i;
		
		products.remove(index);
	}
}
