package com.klu;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class AppController {
	@GetMapping("demo1")
	@ResponseBody
 public int fun1() {
	 return 10;
 }
	@GetMapping("demo2")
	@ResponseBody
	public String fun2() {
		return "I love you";
	}
	
	
	@GetMapping("/demo3/{a}/{b}")
	@ResponseBody
	public int fun3(@PathVariable("a") int a, @PathVariable("b") int b)
	{
	return a + b;
	}
}
