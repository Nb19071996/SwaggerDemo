package com.testswagger.SwaggerDemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class TestRestApiWtSwagger {
	
	@GetMapping("/info")
//	@ResponseBody
	public String get() {
		String name = "Nikita Diwakar Bhoyar";

		return name;
	}


}
