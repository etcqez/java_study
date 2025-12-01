package org.example.furn.test;

import org.example.furn.bean.Furn;
import org.example.furn.dao.FurnMapper;
import org.junit.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.math.BigDecimal;

public class FurnMapperTest {

    @Test
    public void insertSelective() {

        ApplicationContext ioc = new ClassPathXmlApplicationContext("applicationContext.xml");
        FurnMapper furnMapper = ioc.getBean(FurnMapper.class);
//        System.out.println("furnMapper = " + furnMapper.getClass());
        Furn furn = new Furn(null, "沙发~~", "松鼠家居", new BigDecimal(180), 888, 10, "assets/img_01");
        int affected = furnMapper.insertSelective(furn);
        System.out.println("affected = " + affected);
        System.out.println("操作成功");
    }

    @Test
    public void deleteByPrimaryKey() {
        ApplicationContext ioc = new ClassPathXmlApplicationContext("applicationContext.xml");
        FurnMapper furnMapper = ioc.getBean(FurnMapper.class);
        int affected = furnMapper.deleteByPrimaryKey(6);
        System.out.println("affected = " + affected);
        System.out.println("操作成功");
    }

    @Test
    public void updateByPrimaryKey() {
        ApplicationContext ioc = new ClassPathXmlApplicationContext("applicationContext.xml");
        FurnMapper furnMapper = ioc.getBean(FurnMapper.class);
        Furn furn = new Furn();
        furn.setId(5);
        furn.setName("大象风格家居");
        //会修改所有的字段，如果没有设置字段对应的属性值，那么默认是空
//        int affected = furnMapper.updateByPrimaryKey(furn);
        int affected = furnMapper.updateByPrimaryKeySelective(furn);
        System.out.println("affected = " + affected);
        System.out.println("操作成功");
    }

    @Test
    public void selectByPrimaryKey() {
        ApplicationContext ioc = new ClassPathXmlApplicationContext("applicationContext.xml");
        FurnMapper furnMapper = ioc.getBean(FurnMapper.class);

        Furn furn = furnMapper.selectByPrimaryKey(1);
        System.out.println("furn = " + furn);
        System.out.println("操作成功");
    }
}
