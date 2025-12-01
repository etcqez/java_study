package org.example.springboot.mybatisplus;

import org.example.springboot.mybatisplus.bean.Monster;
import org.example.springboot.mybatisplus.mapper.MonsterMapper;
import org.example.springboot.mybatisplus.service.MonsterService;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import javax.annotation.Resource;
import java.util.List;

@SpringBootTest
public class ApplicationTest {

    @Resource
    private MonsterMapper monsterMapper;
    @Resource
    private MonsterService monsterService;

    @Test
    public void testMonsterMapper() {
        Monster monster = monsterMapper.selectById(2);
        System.out.println("monster = " + monster);
    }

    @Test
    public void testMonsterService() {
//        Monster monster = monsterService.getById(1);
//        System.out.println("monster = " + monster);
        List<Monster> monsters = monsterService.list();
        for (Monster monster : monsters) {
            System.out.println("monster = " + monster);
        }
    }
}
