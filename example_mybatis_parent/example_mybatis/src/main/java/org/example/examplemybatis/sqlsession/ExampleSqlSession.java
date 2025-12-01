package org.example.examplemybatis.sqlsession;

import java.lang.reflect.Proxy;

/**
 * 搭建Configuration和Executor之间的桥梁
 */
public class ExampleSqlSession {

    private Executor executor = new ExampleExecutor();
    private ExampleConfiguration exampleConfiguration = new ExampleConfiguration();

    public <T> T selectOne(String statement, Object parameter) {

        return executor.query(statement, parameter);
    }

    // clazz 是被动态代理的mapper，返回的是代理对象
    public <T> T getMapper(Class<T> clazz) {

        return (T) Proxy.newProxyInstance(clazz.getClassLoader(), new Class[]{clazz},
                new ExampleMapperProxy(exampleConfiguration,this,clazz));
    }

}
