package com.mycompany.csc325_oop_designreview_lab;

public class Senior extends Student {

    // Constructor for Senior
    public Senior(String name, int age, int credits) {
        super(name, age, credits);

        // Check that Senior has at least 85 credits
        if (credits < 85) {
            System.out.println("Senior must have at least 85 credits.");
        }
    }

    // Method for Senior
    @Override
    public String toString() {
        return "Senior Name: " + getName()
                + "\nAge: " + getAge()
                + "\nAddress: " + getAddress()
                + "\nCredits: " + getCredits()
                + "\nGPA: " + getGpa();
    }
}