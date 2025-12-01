package com.etcqez.furn;

import com.etcqez.furn.bean.Furn;
import com.etcqez.furn.mapper.FurnMapper;
import com.etcqez.furn.service.FurnService;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import javax.annotation.Resource;
import java.util.List;

@SpringBootTest
public class ApplicationTest {

    @Resource
    private FurnMapper furnMapper;

    @Resource
    private FurnService furnService;

    @Test
    public void testFurnMapper() {

        System.out.println("furnMapper.getClass() = " + furnMapper.getClass());
        Furn furn = furnMapper.selectById(2);
        System.out.println("furn = " + furn);
    }

    @Test
    public void testFurnService() {
        List<Furn> list = furnService.list();
        for (Furn furn : list) {
            System.out.println("furn = " + furn);
        }
    }
}
