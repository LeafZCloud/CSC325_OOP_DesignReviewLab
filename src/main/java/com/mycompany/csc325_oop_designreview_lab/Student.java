/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.csc325_oop_designreview_lab;

/**
 *
 * @author MoaathAlrajab
 */
public class Student extends Human { // Completes ToDo1

        // student's address
        private String address;

        // student's GPA
        private double gpa;

        // constructor
        public Student(String name, int age) {
            super(name, (short) age);
        }

        // returns the address
        @Override
        public String getAddress() {
            return address;
        }

        // sets the address
        @Override
        public void setAddress(String address) {
            this.address = address;
        }

        // returns the GPA
        public double getGpa() {
            return gpa;
        }

        // sets the GPA
        public void setGpa(double gpa) {
            this.gpa = gpa;
        }
    }