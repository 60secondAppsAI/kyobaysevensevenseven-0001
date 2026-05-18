package com.kyobaysevensevenseven.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kyobaysevensevenseven.domain.ReturnRequest;
import com.kyobaysevensevenseven.dto.ReturnRequestDTO;
import com.kyobaysevensevenseven.dto.ReturnRequestSearchDTO;
import com.kyobaysevensevenseven.dto.ReturnRequestPageDTO;
import com.kyobaysevensevenseven.dto.ReturnRequestConvertCriteriaDTO;
import com.kyobaysevensevenseven.service.GenericService;
import com.kyobaysevensevenseven.dto.common.RequestDTO;
import com.kyobaysevensevenseven.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ReturnRequestService extends GenericService<ReturnRequest, Integer> {

	List<ReturnRequest> findAll();

	ResultDTO addReturnRequest(ReturnRequestDTO returnRequestDTO, RequestDTO requestDTO);

	ResultDTO updateReturnRequest(ReturnRequestDTO returnRequestDTO, RequestDTO requestDTO);

    Page<ReturnRequest> getAllReturnRequests(Pageable pageable);

    Page<ReturnRequest> getAllReturnRequests(Specification<ReturnRequest> spec, Pageable pageable);

	ResponseEntity<ReturnRequestPageDTO> getReturnRequests(ReturnRequestSearchDTO returnRequestSearchDTO);
	
	List<ReturnRequestDTO> convertReturnRequestsToReturnRequestDTOs(List<ReturnRequest> returnRequests, ReturnRequestConvertCriteriaDTO convertCriteria);

	ReturnRequestDTO getReturnRequestDTOById(Integer returnRequestId);







}





