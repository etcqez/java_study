package org.example.test;

import org.example.entity.Monster;
import org.example.examplemybatis.config.MapperBean;
import org.example.examplemybatis.sqlsession.ExampleConfiguration;
import org.example.examplemybatis.sqlsession.ExampleExecutor;
import org.example.examplemybatis.sqlsession.ExampleSqlSession;
import org.example.examplemybatis.sqlsession.Executor;
import org.example.mapper.MonsterMapper;
import org.junit.Test;

import java.sql.Connection;

public class ExampleMybatisTest {

    @Test
    public void build() {
        ExampleConfiguration exampleConfiguration = new ExampleConfiguration();
        Connection connection = exampleConfiguration.build("example_mybatis.xml");
        System.out.println("connection--" + connection);
    }

    @Test
    public void query() {
        Executor executor = new ExampleExecutor();
        Monster monster = executor.query("SELECT * FROM `monster` WHERE id=?", 1);
        System.out.println("monster--" + monster);
    }

    // 同上
    @Test
    public void selectOne() {
        ExampleSqlSession exampleSqlSession = new ExampleSqlSession();
        Monster monster = exampleSqlSession.selectOne("SELECT * FROM `monster` WHERE id=?", 1);
        System.out.println("monster--" + monster);
    }

    @Test
    public void readMapper() {
        ExampleConfiguration exampleConfiguration = new ExampleConfiguration();
        MapperBean mapperBean = exampleConfiguration.readMapper("MonsterMapper.xml");
        System.out.println("mapperBean = " + mapperBean);
    }

    @Test
    public void getMapper() {
        ExampleSqlSession exampleSqlSession = new ExampleSqlSession();
        MonsterMapper mapper = exampleSqlSession.getMapper(MonsterMapper.class);
        System.out.println("mapper = " + mapper.getClass());
        Monster monster = mapper.selectMonsterById(1);
        System.out.println("monster = " + monster);
    }
}
