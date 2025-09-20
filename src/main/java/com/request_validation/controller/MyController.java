package com.request_validation.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.request_validation.DTO.UserDto;

import jakarta.validation.Valid;

@RestController
public class MyController {

	@PostMapping("/hello")
	public UserDto getMethodName(@Valid @RequestBody UserDto dto) {
		return dto;
	}

}
