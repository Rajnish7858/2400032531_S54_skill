package com.klu;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CarSetter {
private Engine engine;

@Autowired
public void setEngine(Engine engine) {
	this.engine = engine;
	
}
public void drive() {
	System.out.println("Setter Injection: " + engine.type());
}

}
