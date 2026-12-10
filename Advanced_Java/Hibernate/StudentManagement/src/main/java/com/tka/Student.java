package com.tka;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Student {

    @Id
    int sid;

    String name;
    String course;
    double marks;

    public Student() {

    }

    public Student(int sid, String name, String course, double marks) {
        this.sid = sid;
        this.name = name;
        this.course = course;
        this.marks = marks;
    }

    public int getSid() {
        return sid;
    }

    public void setSid(int sid) {
        this.sid = sid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    @Override
    public String toString() {
        return "Student [sid=" + sid + ", name=" + name
                + ", course=" + course + ", marks=" + marks + "]";
    }
}
