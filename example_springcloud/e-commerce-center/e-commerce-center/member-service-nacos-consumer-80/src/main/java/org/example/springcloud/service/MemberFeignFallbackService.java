package org.example.springcloud.service;

import org.example.springcloud.entity.Result;
import org.springframework.stereotype.Component;

@Component
public class MemberFeignFallbackService implements MemberFeignService{
    @Override
    public Result getMemberById(Long id) {
        return Result.error("500", "被调用服务异常，熔断降级，快速返回结果，防止线程堆积");
    }
}
