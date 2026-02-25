package com.basics.oops.pillars.encapsulation;

public class EncapoDemo {
    public static void main(String[] args) {
        Employee e1 = new Employee();
        e1.setId(111);
        e1.setEmail("abc@gamail.com");
        System.out.println(e1.id);
    }
}
