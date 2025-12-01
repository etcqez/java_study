package org.example.springboot.mybatis.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.example.springboot.mybatis.bean.Monster;

//在mapper接口使用@Mapper 就会扫描，并将Mapper接口对象注入
@Mapper
public interface MonsterMapper {

    public Monster getMonsterById(Integer id);
}
