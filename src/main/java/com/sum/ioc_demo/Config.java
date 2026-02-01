package com.sum.ioc_demo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class Config {

    @Bean
    public Interface1 getClass1() {
        return new Class1();
    }

    @Bean
    @Primary
    public Interface1 getClass2() {
        return new Class2();
    }

    // Order of precedence:
    // 1. @Qualifier
    // 2. @Primary
    // 3. Using Name
    // 4. Using Return Type

    // Types of dependency injection:
    // 1. Constructor Injection - Mandatory Dependencies
    // 2. Setter Injection - Optional Dependencies
    // 3. Field Injection - Not Recommended

    // Gradle commands:
    // 1. clean 
    // 2. build
    // 3. bootRun
    // 4. bootJar / bootWar
    // 5. test
    // 6. bootBuildImage - OCI compliant container image
}
