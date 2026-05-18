package com.kyobaysevensevenseven.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;



import com.kyobaysevensevenseven.dao.GenericDAO;
import com.kyobaysevensevenseven.service.GenericService;
import com.kyobaysevensevenseven.service.impl.GenericServiceImpl;
import com.kyobaysevensevenseven.dao.ProductImageDAO;
import com.kyobaysevensevenseven.domain.ProductImage;
import com.kyobaysevensevenseven.dto.ProductImageDTO;
import com.kyobaysevensevenseven.dto.ProductImageSearchDTO;
import com.kyobaysevensevenseven.dto.ProductImagePageDTO;
import com.kyobaysevensevenseven.dto.ProductImageConvertCriteriaDTO;
import com.kyobaysevensevenseven.dto.common.RequestDTO;
import com.kyobaysevensevenseven.dto.common.ResultDTO;
import com.kyobaysevensevenseven.service.ProductImageService;
import com.kyobaysevensevenseven.util.ControllerUtils;





@Service
public class ProductImageServiceImpl extends GenericServiceImpl<ProductImage, Integer> implements ProductImageService {

    private final static Logger logger = LoggerFactory.getLogger(ProductImageServiceImpl.class);

	@Autowired
	ProductImageDAO productImageDao;

	


	@Override
	public GenericDAO<ProductImage, Integer> getDAO() {
		return (GenericDAO<ProductImage, Integer>) productImageDao;
	}
	
	public List<ProductImage> findAll () {
		List<ProductImage> productImages = productImageDao.findAll();
		
		return productImages;	
		
	}

	public ResultDTO addProductImage(ProductImageDTO productImageDTO, RequestDTO requestDTO) {

		ProductImage productImage = new ProductImage();

		productImage.setProductImageId(productImageDTO.getProductImageId());


		productImage.setImageUrl(productImageDTO.getImageUrl());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		productImage = productImageDao.save(productImage);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<ProductImage> getAllProductImages(Pageable pageable) {
		return productImageDao.findAll(pageable);
	}

	public Page<ProductImage> getAllProductImages(Specification<ProductImage> spec, Pageable pageable) {
		return productImageDao.findAll(spec, pageable);
	}

	public ResponseEntity<ProductImagePageDTO> getProductImages(ProductImageSearchDTO productImageSearchDTO) {
	
			Integer productImageId = productImageSearchDTO.getProductImageId(); 
 			String imageUrl = productImageSearchDTO.getImageUrl(); 
 			String sortBy = productImageSearchDTO.getSortBy();
			String sortOrder = productImageSearchDTO.getSortOrder();
			String searchQuery = productImageSearchDTO.getSearchQuery();
			Integer page = productImageSearchDTO.getPage();
			Integer size = productImageSearchDTO.getSize();

	        Specification<ProductImage> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, productImageId, "productImageId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, imageUrl, "imageUrl"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("imageUrl")), "%" + searchQuery.toLowerCase() + "%") 
		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<ProductImage> productImages = this.getAllProductImages(spec, pageable);
		
		//System.out.println(String.valueOf(productImages.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(productImages.getTotalPages()));
		
		List<ProductImage> productImagesList = productImages.getContent();
		
		ProductImageConvertCriteriaDTO convertCriteria = new ProductImageConvertCriteriaDTO();
		List<ProductImageDTO> productImageDTOs = this.convertProductImagesToProductImageDTOs(productImagesList,convertCriteria);
		
		ProductImagePageDTO productImagePageDTO = new ProductImagePageDTO();
		productImagePageDTO.setProductImages(productImageDTOs);
		productImagePageDTO.setTotalElements(productImages.getTotalElements());
		return ResponseEntity.ok(productImagePageDTO);
	}

	public List<ProductImageDTO> convertProductImagesToProductImageDTOs(List<ProductImage> productImages, ProductImageConvertCriteriaDTO convertCriteria) {
		
		List<ProductImageDTO> productImageDTOs = new ArrayList<ProductImageDTO>();
		
		for (ProductImage productImage : productImages) {
			productImageDTOs.add(convertProductImageToProductImageDTO(productImage,convertCriteria));
		}
		
		return productImageDTOs;

	}
	
	public ProductImageDTO convertProductImageToProductImageDTO(ProductImage productImage, ProductImageConvertCriteriaDTO convertCriteria) {
		
		ProductImageDTO productImageDTO = new ProductImageDTO();
		
		productImageDTO.setProductImageId(productImage.getProductImageId());

	
		productImageDTO.setImageUrl(productImage.getImageUrl());

	

		
		return productImageDTO;
	}

	public ResultDTO updateProductImage(ProductImageDTO productImageDTO, RequestDTO requestDTO) {
		
		ProductImage productImage = productImageDao.getById(productImageDTO.getProductImageId());

		productImage.setProductImageId(ControllerUtils.setValue(productImage.getProductImageId(), productImageDTO.getProductImageId()));

		productImage.setImageUrl(ControllerUtils.setValue(productImage.getImageUrl(), productImageDTO.getImageUrl()));



        productImage = productImageDao.save(productImage);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public ProductImageDTO getProductImageDTOById(Integer productImageId) {
	
		ProductImage productImage = productImageDao.getById(productImageId);
			
		
		ProductImageConvertCriteriaDTO convertCriteria = new ProductImageConvertCriteriaDTO();
		return(this.convertProductImageToProductImageDTO(productImage,convertCriteria));
	}







}
