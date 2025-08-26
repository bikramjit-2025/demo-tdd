package com.tdd.demo.service;

import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import com.tdd.demo.exception.UnsupportedFormatException;

@ExtendWith(MockitoExtension.class)
class CalculatorServiceTest {
	
	@InjectMocks
	private CalculatorService calculatorService;  
	//I/P:"100,200" - numbers
	//O/P:"300"
	// I/p: "100,-50"
	// O/p: 50
//	//1.""->0
//	// 
//	@Test
//	void expectZero_When_InputIsEmptyString(), emptyString_then_returnZero();
//	
//	//2."100"->100
//	@Test
//	void shouldReturnNumberItself_When_InputhasOneNumber() validNumber_then_returnSameNumber();
//	
//	//3."a"-> Exception(custom)
//	@Test
//	void shouldThrowUnsupportedFormatException_When_InputIsNonNumeric(), invalidNumber_then_throwUnsupportedFormatException();
//	
//	//4."100,200"->"300"
//	@Test
//	void shouldReturnSummation_When_InputHasValidNumbersWithCommaDelimeter(), validNumbersWithCommaDelimeter_then_returnSummation(); 
//	
//	//5."a,b"->Exception(custom)
	
	
	@Test
	void emptyString_then_returnZero() {
		//1.""->0
		Assertions.assertEquals(0,calculatorService.add(""));
	}
	@Test
	void validNumber_then_returnSameNumber() {
		//2."100"->100
		Assertions.assertEquals(100, calculatorService.add("100"));
	}
	@Test
	void invalidNumber_then_throwUnsupportedFormatException() {
		//3."a"->UnsupportedFormatException
		Assertions.assertThrows(UnsupportedFormatException.class,()->calculatorService.add("a"));
	}
	@Test
	void validNumbersWithCommaDelimeter_then_returnSum() {
		//4."100,200"->300
		Assertions.assertEquals(300, calculatorService.add("100,200"));

	}
	@Test
	void validNumbersWithInvalidDelimiter_then_throwUnsupportedDelimiterException(){
		//5."100/200"->UnsupportedFormatException
		Assertions.assertThrows(UnsupportedFormatException.class,()->calculatorService.add("100/200"));
	}
	@Test
	void invalidNumbersWithInvalidDelimiter_then_throwUnsupportedDelimiterException(){
		//6."a-b-c"-> UnsupportedFormatException
		Assertions.assertThrows(UnsupportedFormatException.class,()->calculatorService.add("a/b"));
	}
	@Test
	void invalidNumbersWithCommaDelimeter_then_throwUnsupportedFormatException() {
		//7."a,b"-> UnsupportedFormatException
		Assertions.assertThrows(UnsupportedFormatException.class,()->calculatorService.add("a,b"));
	}
	
}
