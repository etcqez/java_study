package org.example.springboot.controller;

import lombok.extern.slf4j.Slf4j;
import org.example.springboot.bean.Furn;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.annotation.Resource;

@Slf4j
@Controller
public class HelloController {

    @Resource
    private Furn furn;

    @RequestMapping("/hello")
    @ResponseBody
    public  String hello()  {
        return  "hello, Spring Boot";
    }

    @RequestMapping("/furn")
    @ResponseBody
    private Furn furn(){
        log.info("furn = {}", furn);
        return furn;
    }
}
