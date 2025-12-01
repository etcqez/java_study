package org.example.springcloud.service;

import org.example.springcloud.entity.Member;
import org.example.springcloud.entity.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Component
@FeignClient(value = "MEMBER-SERVICE-PROVIDER")
public interface MemberFeignService {

    @GetMapping("/member/get/{id}")
    public Result getMemberById(@PathVariable("id") Long id);
}
