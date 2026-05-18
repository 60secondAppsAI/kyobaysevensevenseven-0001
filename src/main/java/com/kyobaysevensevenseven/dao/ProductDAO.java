package com.kyobaysevensevenseven.dao;

import java.util.List;

import com.kyobaysevensevenseven.dao.GenericDAO;
import com.kyobaysevensevenseven.domain.Product;





public interface ProductDAO extends GenericDAO<Product, Integer> {
  
	List<Product> findAll();
	






}


