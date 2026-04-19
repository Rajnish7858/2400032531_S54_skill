package com.example.Skill03;


import javax.persistence.*;

@Entity
@Table(name = "student")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private int marks;
    private String department;

    public Student() {}

    public Student(String name, int marks, String department) {
        this.name = name;
        this.marks = marks;
        this.department = department;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getMarks() { return marks; }
    public String getDepartment() { return department; }
}


