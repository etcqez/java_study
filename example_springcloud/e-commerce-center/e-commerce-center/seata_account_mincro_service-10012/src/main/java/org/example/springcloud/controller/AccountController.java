package org.example.springcloud.controller;

import org.example.springcloud.entity.Result;
import org.example.springcloud.service.AccountService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.concurrent.TimeUnit;

@RestController
public class AccountController {

    @Resource
    AccountService accountService;

    @PostMapping("/account/reduce")
    public Result reduce(@RequestParam("userId") Long userId, @RequestParam("money") Integer money) {

        //模拟异常
        //openfeign 接口调用默认超时时间为1s
        try {
            TimeUnit.SECONDS.sleep(12);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        accountService.reduce(userId, money);
        return Result.success("200", "扣减账户余额OK");
    }
}
