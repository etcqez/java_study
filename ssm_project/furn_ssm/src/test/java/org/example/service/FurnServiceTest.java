package org.example.service;

import org.example.furn.bean.Furn;
import org.example.furn.service.FurnService;
import org.junit.Before;
import org.junit.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.math.BigDecimal;
import java.util.List;

public class FurnServiceTest {

    private ApplicationContext ioc;
    private FurnService furnService;

    @Before
    public void init() {
        ioc = new ClassPathXmlApplicationContext("applicationContext.xml");
        furnService = ioc.getBean(FurnService.class);
    }

    @Test
    public void save() {
        Furn furn = new Furn(null, "风扇", "松鼠家居", new BigDecimal(180), 888, 10, "assets/images/product-image/1.jpg");
        furnService.save(furn);
        System.out.println("ok");
    }

    @Test
    public void findAll() {
        List<Furn> furns = furnService.findAll();
        for (Furn furn : furns) {
            System.out.println("furn = " + furn);
        }
    }

    @Test
    public void update() {

        Furn furn = new Furn();
        furn.setId(13);
        furn.setName("北欧风格小桌子");
        furn.setMaker("大象家具");
            furn.setImgPath(null);

        furnService.update(furn);
        System.out.println("修改ok");
    }

    @Test
    public  void del() {

        furnService.del(20);
        System.out.println("删除ok");
    }

    @Test
    public void findByCondition() {
        List<Furn> furns = furnService.findByCondition("");
        for (Furn furn : furns) {
            System.out.println("furn = " + furn);
        }
    }

}
