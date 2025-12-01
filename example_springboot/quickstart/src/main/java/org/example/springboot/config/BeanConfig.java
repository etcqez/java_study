package org.example.springboot.config;

import org.example.springboot.bean.Dog;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {

    @Bean
    public Dog dog01() {
        return new Dog();
    }
}
