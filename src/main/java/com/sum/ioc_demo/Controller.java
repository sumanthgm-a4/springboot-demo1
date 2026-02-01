package com.sum.ioc_demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    // 1. Constructor Injection

    private Interface1 obj;

    @Autowired
    public Controller(@Qualifier("getClass1") Interface1 obj) {
        this.obj = obj;
        System.out.println("Controller object created");
    }

    
    // 2. Field Injection
    // @Autowired
    // @Qualifier("getClass1")
    // private Interface1 obj;


    // 3. Setter Injection
    // private Interface1 obj;

    // @Autowired
    // @Qualifier("getClass1")
    // public void setObj(Interface1 obj) {
    //     this.obj = obj;
    //     System.out.println("Controller object created");
    // }

    @GetMapping("/process")
    public String process() {
        return obj.sayHello();
    }

}
