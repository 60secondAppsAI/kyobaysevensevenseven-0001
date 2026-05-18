package com.kyobaysevensevenseven.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kyobaysevensevenseven.domain.ProductImage;
import com.kyobaysevensevenseven.dto.ProductImageDTO;
import com.kyobaysevensevenseven.dto.ProductImageSearchDTO;
import com.kyobaysevensevenseven.dto.ProductImagePageDTO;
import com.kyobaysevensevenseven.dto.ProductImageConvertCriteriaDTO;
import com.kyobaysevensevenseven.service.GenericService;
import com.kyobaysevensevenseven.dto.common.RequestDTO;
import com.kyobaysevensevenseven.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ProductImageService extends GenericService<ProductImage, Integer> {

	List<ProductImage> findAll();

	ResultDTO addProductImage(ProductImageDTO productImageDTO, RequestDTO requestDTO);

	ResultDTO updateProductImage(ProductImageDTO productImageDTO, RequestDTO requestDTO);

    Page<ProductImage> getAllProductImages(Pageable pageable);

    Page<ProductImage> getAllProductImages(Specification<ProductImage> spec, Pageable pageable);

	ResponseEntity<ProductImagePageDTO> getProductImages(ProductImageSearchDTO productImageSearchDTO);
	
	List<ProductImageDTO> convertProductImagesToProductImageDTOs(List<ProductImage> productImages, ProductImageConvertCriteriaDTO convertCriteria);

	ProductImageDTO getProductImageDTOById(Integer productImageId);







}





