package com.basics.methods;
public class Example5 {
    static int hammimgWeight(int n){
        int count = 0;
        while(n != 0){
            if((n & 1) == 1){
                count++;
            }
            n = n >> 1;
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println("HW-11:" + hammimgWeight(11));
        System.out.println("HW-5:" +  hammimgWeight(5));
        System.out.println("HW-0:" +  hammimgWeight(0));
        System.out.println("HW-15:" + hammimgWeight(15));

    }
}
