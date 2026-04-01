/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.csc325_oop_designreview_lab;
import java.util.Scanner;

/**
 *
 * @author MoaathAlrajab
 */
public class MainClass {

		public static void main(String[] args) {

			// Create Scanner object to read user input
			Scanner input = new Scanner(System.in);

			// Create Student object
			Student std1 = new Student("James", 20);

			// Create Freshman object
			Freshman std2 = new Freshman("James", 20, 12);

			// Create Senior object
			Senior std3 = new Senior("John", 30, 90);

			// Set addresses
			std1.setAddress("New York");
			std2.setAddress("New Jersey");
			std3.setAddress("Los Angeles");

			// Ask user to enter GPA values
			System.out.print("Enter GPA for student: ");
			std1.setGpa(input.nextDouble());

			System.out.print("Enter GPA for freshman: ");
			std2.setGpa(input.nextDouble());

			System.out.print("Enter GPA for senior: ");
			std3.setGpa(input.nextDouble());

			// Print objects using toString methods
			System.out.println();
			System.out.println(std1);

			System.out.println();
			System.out.println(std2);

			System.out.println();
			System.out.println(std3);

		}
	}

