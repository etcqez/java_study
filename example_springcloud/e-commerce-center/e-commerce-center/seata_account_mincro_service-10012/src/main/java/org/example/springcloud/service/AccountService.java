package org.example.springcloud.service;

import org.apache.ibatis.annotations.Param;

public interface AccountService {

    //扣减用户的金额
    void reduce(Long userId, Integer money);
}
