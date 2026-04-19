package com.klu;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {
 @Value("101")
 private int id;
 
 @Value("6207757464")
 private long phone;
 
 @Value("85.5")
 private float marks;
 
 
 
 public void display () {
  System.out.println("this id id"+id);
  System.out.println("phone number "+phone);
  System.out.println("Marks"+marks);
 }

}