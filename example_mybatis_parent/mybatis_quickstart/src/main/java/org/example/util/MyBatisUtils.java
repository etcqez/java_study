package org.example.util;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.IOException;
import java.io.InputStream;

public class MyBatisUtils {
    private static SqlSessionFactory sqlSessionFactory;
    //编写静态代码块-初始化sqlSessionFactory
    static {
        try {
            // 配置文件
            String resource = "mybatis-config.xml";
            InputStream resourceAsStream = Resources.getResourceAsStream(resource);
            sqlSessionFactory = new SqlSessionFactoryBuilder().build(resourceAsStream);
            System.out.println("sqlSessionFactory = " + sqlSessionFactory);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public  static SqlSession getSqlSession() {
        return sqlSessionFactory.openSession();
    }
}
