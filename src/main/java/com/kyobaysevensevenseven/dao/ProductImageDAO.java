package com.kyobaysevensevenseven.dao;

import java.util.List;

import com.kyobaysevensevenseven.dao.GenericDAO;
import com.kyobaysevensevenseven.domain.ProductImage;





public interface ProductImageDAO extends GenericDAO<ProductImage, Integer> {
  
	List<ProductImage> findAll();
	






}


