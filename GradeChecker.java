package com.mycompany.gradingsystem;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author hailan x6
 */
public class GradeChecker {
    String studentName;
    String studentNumber;
    String section;
    int grade;
    
    void passOrFail(){
        
        if (grade < 75){
            System.out.println(" I'm sorry but you failed.");
            System.out.print("----------------------- \n");
        } else {
            System.out.println(" Congratulations, You passed!");
            System.out.println("----------------------- \n");
        }
    }
    
    void displayInfo(){
        
        System.out.println("---- GRADE SUMMARY ---- \n");
        System.out.println("Student Name: " + studentName);
        System.out.println("Student Number: " + studentNumber);
        System.out.println("Section: " + section);
        System.out.print("With a Grade of " + grade);
        

        
    }
    
} 
