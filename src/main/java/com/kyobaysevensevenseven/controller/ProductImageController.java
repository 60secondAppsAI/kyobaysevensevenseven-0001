package com.kyobaysevensevenseven.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;


import com.kyobaysevensevenseven.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.kyobaysevensevenseven.domain.ProductImage;
import com.kyobaysevensevenseven.dto.ProductImageDTO;
import com.kyobaysevensevenseven.dto.ProductImageSearchDTO;
import com.kyobaysevensevenseven.dto.ProductImagePageDTO;
import com.kyobaysevensevenseven.service.ProductImageService;
import com.kyobaysevensevenseven.dto.common.RequestDTO;
import com.kyobaysevensevenseven.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/productImage")
@RestController
public class ProductImageController {

	private final static Logger logger = LoggerFactory.getLogger(ProductImageController.class);

	@Autowired
	ProductImageService productImageService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<ProductImage> getAll() {

		List<ProductImage> productImages = productImageService.findAll();
		
		return productImages;	
	}

	@GetMapping(value = "/{productImageId}")
	@ResponseBody
	public ProductImageDTO getProductImage(@PathVariable Integer productImageId) {
		
		return (productImageService.getProductImageDTOById(productImageId));
	}

 	@RequestMapping(value = "/addProductImage", method = RequestMethod.POST)
	public ResponseEntity<?> addProductImage(@RequestBody ProductImageDTO productImageDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = productImageService.addProductImage(productImageDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/productImages")
	public ResponseEntity<ProductImagePageDTO> getProductImages(ProductImageSearchDTO productImageSearchDTO) {
 
		return productImageService.getProductImages(productImageSearchDTO);
	}	

	@RequestMapping(value = "/updateProductImage", method = RequestMethod.POST)
	public ResponseEntity<?> updateProductImage(@RequestBody ProductImageDTO productImageDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = productImageService.updateProductImage(productImageDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
