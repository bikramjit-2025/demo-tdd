package com.tdd.demo.service;

import java.util.Arrays;

import org.springframework.stereotype.Service;

import com.tdd.demo.exception.UnsupportedFormatException;

@Service
public class CalculatorService {
	
	public int add(String numbers) {
		int sum = 0;
		if(numbers.isEmpty()) return sum;
		try {
			sum = Arrays.stream(numbers.split(","))
					.mapToInt(Integer::parseInt)
					.sum();
			
		}catch(NumberFormatException e) {
			throw new UnsupportedFormatException(e.getMessage(),e.getCause());
		}
		return sum;
	}
}
