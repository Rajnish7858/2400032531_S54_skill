package com.example.student_CRUD1;

import java.util.List;

public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        StudentDAO dao = new StudentDAO();

        // INSERT
        Student s1 = new Student();
//        s1.setId(1);
        s1.setName("Ravi");
        s1.setDept("Btech");
        s1.setMarks(90);
        dao.saveStudent(s1);

        Student s2 = new Student();
//        s2.setId(2);
        s2.setName("kannan");
        s2.setDept("Mtech");
        s2.setMarks(95);	
        dao.saveStudent(s2);

        // UPDATE
//       Student s2 = new Student();
//       s2.setId(2);
//        s2.setName("kannan");
//       dao.updateStudent(s2);

        // DELETE
//        dao.deleteStudent(2);

        // READ (LIST)
        List<Student> list = dao.getAllStudents();
        for (Student s : list) {
            System.out.println(s.getId() + " " + s.getName() + " "+s.getDept()+ " " +s.getMarks());
        }

        System.out.println("Operation completed");
    }
    }

