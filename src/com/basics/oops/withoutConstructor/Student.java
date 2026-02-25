package com.basics.oops.withoutConstructor;
public class Student {
    // Instance Variables
    int USN;
    String name;
    int marks;
    void evaluateMarks(){
        if (marks < 45){
            System.out.println(name + " has FAILED");
        }else {
            System.out.println(name + " has PASSED");
        }
    }
    public static void main(String[] args) {
        // Object Creation Syntax: Classname obj = new ClassName();
        Student s1 = new Student();
        s1.USN = 96;
        s1.name = "Priya";
        s1.marks = 55;
        Student s2 = new Student();
        s2.USN = 109;
        s2.name = "Lekha";
        s2.marks = 55;
        Student s3 = new Student();
        s3.USN = 45;
        s3.name = "Megha";
        s3.marks = 35;
        s1.evaluateMarks();
        s2.evaluateMarks();
        s3.evaluateMarks();
    }
}
