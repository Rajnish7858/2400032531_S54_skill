package com.example.CO1_CRUD_Demo;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.criterion.Restrictions;
import org.hibernate.query.Query;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction t = s.beginTransaction();
        
//        // nInsert 
//        Student s1 = new Student();
//        s1.setName("Sonu");
//        s1.setDept("Cse");
//        s1.setMarks(90);
//        s.save(s1);
//       
//        Student s2 = new Student();
//        s2.setName("Mittal");
//        s2.setDept("BBA");
//        s2.setMarks(90);
//        s.save(s2);
//       
//        Student s3 = new Student();
//        s3.setName("Ritik");
//        s3.setDept("Cse");
//        s3.setMarks(90);
//        s.save(s3);
//        
//        System.out.println("Insert success\n");
//        
        

        Query<Student> q1=s.createQuery("FROM Student WHERE dept=:dept",Student.class);
        q1.setParameter("dept", "CSE");
        
        List<Student> list=q1.list();
        
        System.out.println("CSE dept students are:");
        
        for(Student s1: list)
          System.out.println(s1.getName());
     
        //hcql
        
        Criteria c=s.createCriteria(Student.class);
        c.add(Restrictions.gt("marks", 80));
        
        List<Student> list1=c.list();
        System.out.println("students who greater than 80 marks are:");
        
        for(Student s2:list1)
          
        System.out.println(s2.getName());
        
        t.commit();
        s.close();
      
    }

	private static Query<Student> setParameter(String string, String string2) {
		// TODO Auto-generated method stub
		return null;
	}


	}

