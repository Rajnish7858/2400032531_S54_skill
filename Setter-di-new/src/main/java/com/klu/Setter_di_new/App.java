package com.klu.Setter_di_new;


public class App 
{
    public static void main( String[] args )
    {
    	ApplicationContext context =
                new ClassPathXmlApplicationContext("applicationContext.xml");

            Student student = context.getBean("student", Student.class);
           
            student.display();
        
 }
}