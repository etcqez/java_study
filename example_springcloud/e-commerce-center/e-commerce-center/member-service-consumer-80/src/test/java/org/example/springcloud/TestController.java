package org.example.springcloud;

import org.example.springcloud.controller.MemberController;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import javax.annotation.Resource;

@SpringBootTest
public class TestController {

    @Resource
    private MemberController memberController;

    @Test
    public void save() {
        System.out.println("memberController = " + memberController);
    }

}
