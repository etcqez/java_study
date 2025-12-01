package org.example.springboot.mybatisplus.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.springboot.mybatisplus.bean.Monster;
import org.example.springboot.mybatisplus.mapper.MonsterMapper;
import org.example.springboot.mybatisplus.service.MonsterService;
import org.springframework.stereotype.Service;

@Service
public class MonsterServiceImpl
        extends ServiceImpl<MonsterMapper, Monster>
        implements MonsterService {
}
