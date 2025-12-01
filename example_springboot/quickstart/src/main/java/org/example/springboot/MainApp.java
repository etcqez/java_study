package org.example.springboot;

import org.example.springboot.bean.Dog;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication(scanBasePackages = "org.example")
public class MainApp {

    public static void main(String[] args) {

        ConfigurableApplicationContext ioc = SpringApplication.run(MainApp.class, args);

        Dog dog01 = ioc.getBean("dog01", Dog.class);
        System.out.println("dog01.getClass() = " + dog01.getClass());
    }
}
