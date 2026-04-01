/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.csc325_oop_designreview_lab;

/**
 *
 * @author MoaathAlrajab
 */

// Student class extends Human
public class Student extends Human {

    // store student's address
    private String address;

    // store student's GPA
    private double gpa;

    // store student's credits
    private int credits;

   // Constructor with name and age
    public Student(String name, int age) {
        super(name, (short) age);
    }

    // Constructor with name, age, and credits
    public Student(String name, int age, int credits) {
        super(name, (short) age);
        this.credits = credits;
    }

    // Returns the student's address
    @Override
    public String getAddress() {
        return address;
    }


    // Sets the student's address
    @Override
    public void setAddress(String address) {
        this.address = address;
    }


    // Returns the student's GPA
    public double getGpa() {
        return gpa;
    }


    // Sets the student's GPA
    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

     // Returns the student's credits
    public int getCredits() {
        return credits;
    }

   // Sets the student's credits
    public void setCredits(int credits) {
        this.credits = credits;
    }

    // Method to display student information
    @Override
    public String toString() {
        return "Student Name: " + getName()
                + "\nAge: " + getAge()
                + "\nAddress: " + getAddress()
                + "\nCredits: " + getCredits()
                + "\nGPA: " + getGpa();
    }
}