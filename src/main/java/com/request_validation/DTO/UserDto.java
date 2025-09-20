package com.request_validation.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UserDto {

	@NotBlank
	@NotNull
	@NotEmpty
	private String fname;
	@NotBlank
	@NotNull
	@NotEmpty
	private String lname;
	@NotBlank
	@NotNull
	@NotEmpty
	private String eamil;
	@NotBlank
	@NotNull
	@NotEmpty
	private String password;
	@NotBlank
	@NotNull
	@NotEmpty
	private String address;
	
	private int pincode;

}
