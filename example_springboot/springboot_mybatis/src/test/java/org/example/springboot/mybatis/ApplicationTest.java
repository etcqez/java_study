package org.example.springboot.mybatis;

import org.example.springboot.mybatis.bean.Monster;
import org.example.springboot.mybatis.mapper.MonsterMapper;
import org.example.springboot.mybatis.service.MonsterService;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.annotation.Resource;

@SpringBootTest
public class ApplicationTest {

    @Resource
    private JdbcTemplate jdbcTemplate;
    @Resource
    private MonsterMapper monsterMapper;
    @Resource
    private MonsterService monsterService;

    @Test
    public void t1() {
        System.out.println(jdbcTemplate.getDataSource().getClass());
    }

    @Test
    public void getMonsterById() {
//        Monster monster = monsterMapper.getMonsterById(1);
//        System.out.println("monster = " + monster);
        Monster monster = monsterService.getMonsterById(1);
        System.out.println("monster = " + monster);
    }


}
