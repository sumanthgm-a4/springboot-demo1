package com.sum.ioc_demo;

public class Class1 implements Interface1 {

    public Class1() {
        System.out.println("Class1 object created");
    }

    @Override
    public String sayHello() {
        return "Hello from Class1";
    }
}
