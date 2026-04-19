package com.example.Skill03;

import java.util.List;
import org.hibernate.*;
import org.hibernate.criterion.Restrictions;
import org.hibernate.criterion.MatchMode;

public class App {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSession();
        session.beginTransaction();

        /* 1️⃣ Marks > 80 */
        System.out.println("Students with marks > 80:");
        Criteria c1 = session.createCriteria(Student.class);
        c1.add(Restrictions.gt("marks", 80));
        List<Student> l1 = c1.list();
        for (Student s : l1)
            System.out.println(s.getName() + " - " + s.getMarks());

        /* 2️⃣ Marks >= 90 */
        System.out.println("\nStudents with marks >= 90:");
        Criteria c2 = session.createCriteria(Student.class);
        c2.add(Restrictions.ge("marks", 90));
        List<Student> l2 = c2.list();
        for (Student s : l2)
            System.out.println(s.getName() + " - " + s.getMarks());

        /* 3️⃣ Marks between 80 and 95 */
        System.out.println("\nStudents with marks between 80 and 95:");
        Criteria c3 = session.createCriteria(Student.class);
        c3.add(Restrictions.between("marks", 80, 95));
        List<Student> l3 = c3.list();
        for (Student s : l3)
            System.out.println(s.getName() + " - " + s.getMarks());

        /* 4️⃣ CSE Students */
        System.out.println("\nCSE Students:");
        Criteria c4 = session.createCriteria(Student.class);
        c4.add(Restrictions.eq("department", "CSE"));
        List<Student> l4 = c4.list();
        for (Student s : l4)
            System.out.println(s.getName());

        /* 5️⃣ Names starting with M */
        System.out.println("\nNames starting with M:");
        Criteria c5 = session.createCriteria(Student.class);
        c5.add(Restrictions.like("name", "M", MatchMode.START));
        List<Student> l5 = c5.list();
        for (Student s : l5)
            System.out.println(s.getName());

        /* 6️⃣ Names ending with r */
        System.out.println("\nNames ending with r:");
        Criteria c6 = session.createCriteria(Student.class);
        c6.add(Restrictions.like("name", "r", MatchMode.END));
        List<Student> l6 = c6.list();
        for (Student s : l6)
            System.out.println(s.getName());

        /* 7️⃣ Names containing 'an' */
        System.out.println("\nNames containing 'an':");
        Criteria c7 = session.createCriteria(Student.class);
        c7.add(Restrictions.like("name", "an", MatchMode.ANYWHERE));
        List<Student> l7 = c7.list();
        for (Student s : l7)
            System.out.println(s.getName());

        session.getTransaction().commit();
        session.close();
    }
}
