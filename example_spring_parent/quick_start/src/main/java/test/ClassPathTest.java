package test;

import bean.Monster;
import org.junit.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.io.File;

public class ClassPathTest {

    @Test
    public void test() {
        String path = this.getClass().getResource("/").getPath();
        System.out.println(path);
        File file = new File(path);
        System.out.println(file);
    }

    @Test
    public void getMonster() {

        // 创建ApplicationContext窗口
        // 该容器和配置文件关联
        ApplicationContext ioc= new ClassPathXmlApplicationContext("beans.xml");
        Object monster01 = ioc.getBean("monster01");
        System.out.println(monster01.getClass());
        Monster monster02 = ioc.getBean("monster01", Monster.class);
        System.out.println("monster02 = " + monster02);
    }

}
