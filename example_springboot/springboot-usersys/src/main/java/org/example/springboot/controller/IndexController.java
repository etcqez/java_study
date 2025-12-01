package org.example.springboot.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class IndexController {

    @GetMapping(value = {"/","/login"})
    public String login() {
        //引入start-thymeleaf后，不需要视图解析器就会解析
        return "adminLogin";
    }
}
