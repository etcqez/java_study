package org.example.springcloud.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.example.springcloud.dao.StorageDao;
import org.example.springcloud.service.StorageService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Slf4j
@Service
public class StorageServiceImpl implements StorageService {

    @Resource
    private StorageDao storageDao;
    
    @Override
    public void reduce(Long productId, Integer nums) {
        log.info("=======seata_storage_micro_service-10010 reduce start");
        storageDao.reduce(productId, nums);
        log.info("=======seata_storage_micro_service-10010 reduce end");
    }
}
