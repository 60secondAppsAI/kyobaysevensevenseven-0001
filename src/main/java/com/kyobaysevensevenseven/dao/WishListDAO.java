package com.kyobaysevensevenseven.dao;

import java.util.List;

import com.kyobaysevensevenseven.dao.GenericDAO;
import com.kyobaysevensevenseven.domain.WishList;





public interface WishListDAO extends GenericDAO<WishList, Integer> {
  
	List<WishList> findAll();
	






}


