package org.example.springboot.mybatisplus.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.example.springboot.mybatisplus.bean.Monster;

//mybatis-plus中，我们可以继承父接口 IService
public interface MonsterService extends IService<Monster> {



}
