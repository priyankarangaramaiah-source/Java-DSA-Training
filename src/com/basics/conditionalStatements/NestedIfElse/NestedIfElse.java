package com.basics.conditionalStatements.NestedIfElse;
import java.util.Scanner;
public class NestedIfElse {
    public static void main(String[] args) {
        // Nested - Condition Inside Condition
        /*
        Even -> Whether it is divisible by 4 or not
        Odd  -> Whether it is divisible by 3 or not
         */
        // Object -> ClassName obj = new Classname();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any number:");
        int n = sc.nextInt();

        if(n % 2 == 0){
            if(n % 4 == 0){
                System.out.println(n + " is div by 4");
            }
        }else {
            if(n % 3 == 0){
                System.out.println(n + " is div by 3");
            }else {
                System.out.println(n + " is div by 3");
            }
        }
    }
}
