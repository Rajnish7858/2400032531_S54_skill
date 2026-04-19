package com.klu.Skill_04_Setter;

public class Student {

    private int id;
    private String name;
    private int academicYear;
    private Course course;
    private String email;
    

    public Student() {
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAcademicYear(int academicYear) {
        this.academicYear = academicYear;
    }
    public void setEmail(String email) {
    	this.email=email;
    }
    public void setCourse(Course course) {
        this.course = course;
    }
    

    public void display() {
        System.out.println("The id is " + id);
        System.out.println("The name is " + name);
        System.out.println("The academic year is " + academicYear);
        System.out.println("The Email is: " + email);
        System.out.println("The course id is " +course.getId());
        System.out.println("The course Title is " + course.getTitle());
    }
}
