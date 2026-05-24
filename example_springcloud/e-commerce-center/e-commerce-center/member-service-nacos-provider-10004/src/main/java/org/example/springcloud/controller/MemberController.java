package org.example.springcloud.controller;

import lombok.extern.slf4j.Slf4j;
import org.example.springcloud.entity.Member;
import org.example.springcloud.entity.Result;
import org.example.springcloud.service.MemberService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.concurrent.TimeUnit;

@RestController
@Slf4j
public class MemberController {

    @Resource
    private MemberService memberService;

    @GetMapping("/t1")
    public Result t1() {
        return Result.success("t1()执行");
    }

    @GetMapping("/t2")
    public Result t2() {
        return Result.success("t2()执行");
    }

    @GetMapping("/t3")
     public Result t3() {
        try {
            TimeUnit.MILLISECONDS.sleep(300);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return Result.success("t3()执行");
    }
    @PostMapping("/member/save")
    public Result save(@RequestBody Member member) {
        log.info("service-provider member = {}", member);
        int save = memberService.save(member);
        if (save > 0) {
            return Result.success("添加会员成功 member-service-nacos-provider-10004", save);
        } else {
            return Result.error("401", "添加会员失败");
        }
    }

    @GetMapping("/member/get/{id}")
    public Result getMemberById(@PathVariable("id") Long id, HttpServletRequest request) {

        String color = request.getParameter("color");
        String address = request.getParameter("address");
//        //模拟超时，休眠5s
//        try {
//            TimeUnit.MILLISECONDS.sleep(2000);
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }

        Member member = memberService.queryMemberById(id);
        if (member != null) {
            return Result.success("查询会员成功 member-service-nacos-provider-10004 " + color + "-" + address, member);
        } else {
            return Result.error("402", "ID = " + id + " 不存在");
        }
    }

}
