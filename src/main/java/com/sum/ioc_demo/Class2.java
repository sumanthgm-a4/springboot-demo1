package com.sum.ioc_demo;

public class Class2 implements Interface1 {

    public Class2() {
        System.out.println("Class2 object created");
    }
    
    @Override
    public String sayHello() {
        return "Hello from Class2";
    }
}
