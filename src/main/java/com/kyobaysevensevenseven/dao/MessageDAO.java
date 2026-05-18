package com.kyobaysevensevenseven.dao;

import java.util.List;

import com.kyobaysevensevenseven.dao.GenericDAO;
import com.kyobaysevensevenseven.domain.Message;





public interface MessageDAO extends GenericDAO<Message, Integer> {
  
	List<Message> findAll();
	






}


