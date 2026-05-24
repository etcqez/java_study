package org.example.springcloud.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.example.springcloud.dao.AccountDao;
import org.example.springcloud.service.AccountService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
@Slf4j
public class AccountServiceImpl implements AccountService {

    @Resource
    AccountDao accountDao;

    @Override
    public void reduce(Long userId, Integer money) {

        log.info("===========seata_account_micro_service-10012 扣减账户余额start");
        accountDao.reduce(userId, money);
        log.info("===========seata_account_micro_service-10012 扣减账户余额end");
    }
}
