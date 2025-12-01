package org.example.mapper;

import org.apache.ibatis.session.SqlSession;
import org.example.entity.Monster;
import org.example.util.MyBatisUtils;
import org.junit.Before;
import org.junit.Test;

import java.util.Date;

public class MonsterAnnotationTest {

    private SqlSession sqlSession;
    private MonsterAnnotation monsterAnnotation;

    @Before
    public void init() {
        sqlSession = MyBatisUtils.getSqlSession();
        monsterAnnotation = sqlSession.getMapper(MonsterAnnotation.class);
        System.out.println("monsterAnnotation = " + monsterAnnotation);

    }

    @Test
    public void addMonster() {

        Monster monster = new Monster();
        monster.setAge(10);
        monster.setBirthday(new Date());
        monster.setEmail("kate@qq.com");
        monster.setGender(1);
        monster.setName("大象精-");
        monster.setSalary(1000);

        monsterAnnotation.addMonster(monster);
        System.out.println(monster.getId());

        // 如果是增删改，需要提交事务
        if (sqlSession != null) {
            sqlSession.commit();
            sqlSession.close();
        }
        System.out.println("保存成功..");

    }
}
