package com.basics.oops.withConstructor;

import java.nio.file.attribute.UserPrincipalNotFoundException;

public class Student {
    // Instance Variables
    int USN;
    String name;
    int marks;
    static String college = "SNPSU";
    Student(int USN, String name, int marks){
        this.USN =USN;
        this.name =name;
        this.marks =marks;
    }
    void evaluateMarks(){
        if (marks < 45){
            System.out.println(name + " has FAILED");
        }else {
            System.out.println(name + " has PASSED");
        }
    }
    void studentDetails(){
        System.out.println(name + "-" + USN + "-" + marks + "-" + college);
    }
    public static void main(String[] args) {
        // Object Creation Syntax: Classname obj = new ClassName();
        Student s1 = new Student(96,"Priya",55);
        Student s2 = new Student(77,"Chethan", 35);
        // It reduces code duplication -> Constructor
        s1.studentDetails();
        s2.studentDetails();

    }
}
