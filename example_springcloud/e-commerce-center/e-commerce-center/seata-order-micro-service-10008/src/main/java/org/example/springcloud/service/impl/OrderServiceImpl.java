package org.example.springcloud.service.impl;

import io.seata.spring.annotation.GlobalTransactional;
import lombok.extern.slf4j.Slf4j;
import org.example.springcloud.dao.OrderDao;
import org.example.springcloud.entity.Order;
import org.example.springcloud.service.AccountService;
import org.example.springcloud.service.OrderService;
import org.example.springcloud.service.StorageService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Slf4j
@Service
public class OrderServiceImpl implements OrderService {

    @Resource
    private OrderDao orderDao;

    @Resource
    private StorageService storageService;

    @Resource
    private AccountService accountService;

    @Override
    /**
     * 1. 分布式全局事务控制
     * 2. name 保证唯一
     * 3. rollbackFor 指定发生什么异常就回滚，这里指定只要发生异常就回滚
     */
    @GlobalTransactional(name= "example-save-order", rollbackFor = Exception.class)
    public void save(Order order) {

        log.info("====创建订单 start====");

        log.info("====本地生成订单 start====");
        orderDao.save(order);
        log.info("====本地生成订单 end====");

        log.info("====扣减库存 start====");
        storageService.reduce(order.getProductId(), order.getNums());
        log.info("====扣减库存 end===       =");

        log.info("====扣减用户余额 start====");
        accountService.reduce(order.getUserId(),order.getMoney());
        log.info("====扣减用户余额 end====");

        log.info("====本地修改订单状态 start====");
        orderDao.update(order.getUserId(), 0);
        log.info("====本地修改订单状态 end====");

        log.info("====创建订单 end====");
    }
}
