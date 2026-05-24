package org.example.springcloud;

import org.example.springcloud.controller.MemberConsumerController;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import javax.annotation.Resource;

@SpringBootTest
public class TestController {

    @Resource
    private MemberConsumerController memberController;

    @Test
    public void save() {
        System.out.println("memberController = " + memberController);
    }

}
