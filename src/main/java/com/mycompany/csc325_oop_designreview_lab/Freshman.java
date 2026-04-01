package com.mycompany.csc325_oop_designreview_lab;

public class Freshman extends Student {

    // constructor
    public Freshman(String name, int age, int credits) {
        super(name, age, credits);
    }

    // Method for Freshman
    @Override
    public String toString() {
        return "Freshman Name: " + getName()
                + "\nAge: " + getAge()
                + "\nAddress: " + getAddress()
                + "\nCredits: " + getCredits()
                + "\nGPA: " + getGpa();
    }
}
