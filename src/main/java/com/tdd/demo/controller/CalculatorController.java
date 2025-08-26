package com.tdd.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.tdd.demo.service.CalculatorService;

public class CalculatorController {


	@Autowired
	private CalculatorService calculatorService;
	
	@GetMapping("/add")
	public int calculate(@RequestBody String numbers){
		return  calculatorService.add(numbers);
	}	
}
