package org.example;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HiController {

    @RequestMapping("/hi")
    @ResponseBody
    public  String hi()  {
        return  "hi, Spring Boot";
    }

}
