package org.example.springcloud.controller;

import lombok.extern.slf4j.Slf4j;
import org.example.springcloud.entity.Member;
import org.example.springcloud.entity.Result;
import org.example.springcloud.service.MemberFeignService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import javax.annotation.Resource;

@RestController
@Slf4j
public class MemberNacosConsumerController {

    public static final String MEMBER_SERVICE_NACOS_PROVIDER_URL = "http://member-service-nacos-provider";

    @Resource
    private RestTemplate restTemplate;

    @Resource
    private MemberFeignService memberFeignService;

    @GetMapping(value = "/member/openfeign/consumer/get/{id}")
    public Result getMemberOpenfeignById(@PathVariable("id") Long id) {

        log.info("调用方式是 openfeign");
        return memberFeignService.getMemberById(id);
    }

    @PostMapping("/member/nacos/consumer/save")
    public Result<Member> save(Member member) {

        log.info("service-consumer member = {}", member);
        return restTemplate.postForObject(MEMBER_SERVICE_NACOS_PROVIDER_URL
                + "/member/save", member, Result.class);
    }

    @GetMapping("/member/nacos/consumer/get/{id}")
    public Result<Member> getMemberById(@PathVariable Long id) {

        return restTemplate.getForObject(MEMBER_SERVICE_NACOS_PROVIDER_URL + "/member/get/" + id, Result.class);
    }


}
