package org.example.springboot.mybatis.service.impl;

import org.example.springboot.mybatis.bean.Monster;
import org.example.springboot.mybatis.mapper.MonsterMapper;
import org.example.springboot.mybatis.service.MonsterService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class MonsterServiceImpl implements MonsterService {

    @Resource
    private MonsterMapper monsterMapper;

    @Override
    public Monster getMonsterById(Integer id) {
        return monsterMapper.getMonsterById(id);
    }
}
