package com.java.oops;

public class Child extends Parent {

    void test(){
     System.out.println("Test method from child");

    }

    public static void main(String[] args) {
        
        Parent p = new Child();

        p.test();

    }

}
