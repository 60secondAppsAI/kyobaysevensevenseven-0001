package com.kyobaysevensevenseven.dao;

import java.util.List;

import com.kyobaysevensevenseven.dao.GenericDAO;
import com.kyobaysevensevenseven.domain.Customer;





public interface CustomerDAO extends GenericDAO<Customer, Integer> {
  
	List<Customer> findAll();
	






}


