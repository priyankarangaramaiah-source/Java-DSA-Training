package com.basics.oops.thisKeywordExample;

public class Demo {
    int i;
    void change(int i){
        // To remove ambiguity, we use this keyword
         this.i = i; // Ambiguity - Confusion
    }
    void display(){
        System.out.println("The value of i is:");
    }
}
