/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.gradingsystem;

/**
 *
 * @author hailan x6
 */
public class GradingSystem {

    public static void main(String[] args) {
        GradeChecker student1 = new GradeChecker();
        GradeChecker student2 = new GradeChecker();
        
        //BSIT grade summary
        
        student1.studentName = "Juan Salvador";
        student1.studentNumber = "262700156";
        student1.section = "BSIT 1-101";
        student1.grade = 85;
        
        //BSCS grade summary
        
        student2.studentName = "Miguel Salvador";
        student2.studentNumber = "262700177";
        student2.section = "BSCS 1-102";
        student2.grade = 70;
        
        //displaying summary
        
        student1.displayInfo();
        student1.passOrFail();
        
        student2.displayInfo();
        student2.passOrFail();
        
    }
}
