package org.example.springboot.controller;

import org.example.springboot.exception.AccessException;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class MyErrorController {

    @GetMapping("/err")
    public String err() {
        int i = 10 / 0;
        return "manager";
    }

    //这里我们配置的是post方式讲求 /err2
    //使用get方式来请求/err2，这样会出现一个405错误
    @PostMapping("/err2")
    public String err2() {
        return "manage";
    }

    @GetMapping("/err3")
    public String err3(String name) {

        //如果不是tom，抛出访问异常
        if(!"tom".equals(name)){
            throw new AccessException("自定义的AccessException");
        }
        //直接转发到横版是拿不到数据的
//        return "manage";
        return "redirect:/manage.html";
    }
}
