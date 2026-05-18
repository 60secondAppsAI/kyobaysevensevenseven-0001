package com.kyobaysevensevenseven.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kyobaysevensevenseven.domain.User;
import com.kyobaysevensevenseven.dto.UserDTO;
import com.kyobaysevensevenseven.dto.UserSearchDTO;
import com.kyobaysevensevenseven.dto.UserPageDTO;
import com.kyobaysevensevenseven.dto.UserConvertCriteriaDTO;
import com.kyobaysevensevenseven.service.GenericService;
import com.kyobaysevensevenseven.dto.common.RequestDTO;
import com.kyobaysevensevenseven.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface UserService extends GenericService<User, Integer> {

	List<User> findAll();

	ResultDTO addUser(UserDTO userDTO, RequestDTO requestDTO);

	ResultDTO updateUser(UserDTO userDTO, RequestDTO requestDTO);

    Page<User> getAllUsers(Pageable pageable);

    Page<User> getAllUsers(Specification<User> spec, Pageable pageable);

	ResponseEntity<UserPageDTO> getUsers(UserSearchDTO userSearchDTO);
	
	List<UserDTO> convertUsersToUserDTOs(List<User> users, UserConvertCriteriaDTO convertCriteria);

	UserDTO getUserDTOById(Integer userId);







}





