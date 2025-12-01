package org.example.examplemybatis.sqlsession;

import org.example.examplemybatis.config.Function;
import org.example.examplemybatis.config.MapperBean;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.List;

// 动态生成mapper对象
public class ExampleMapperProxy implements InvocationHandler {

    // 执行sql
    private ExampleSqlSession exampleSqlSession;
    // 配置文件名字
    private String mapperFile;
    // 生成接口对象映射
    private ExampleConfiguration exampleConfiguration;

    // class是mapper的接口名
    public ExampleMapperProxy(ExampleConfiguration exampleConfiguration, ExampleSqlSession exampleSqlSession, Class clazz) {
        this.exampleConfiguration = exampleConfiguration;
        this.exampleSqlSession = exampleSqlSession;
        this.mapperFile = clazz.getSimpleName() + ".xml";
    }


    // 当执行Mapper接口对象方法时，会执行到invoke方法
    // method 是mapper中的一个方法
    // invoke 是被代理对象执行的
    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {

        // 接口对象的映射
        MapperBean mapperBean = exampleConfiguration.readMapper(this.mapperFile);

        // 判断的方法的所在的类名
        if (!method.getDeclaringClass().getName().equals(mapperBean.getInterfaceName())) {
            return null;
        }

        // 接口对象所有方法映射
        List<Function> functions = mapperBean.getFunctions();

        if (null != functions && 0 != functions.size()) {

            for (Function function : functions) {

                // 判断代理方法执行的方法名
                if (method.getName().equals(function.getFuncName())) {

                    // 判断要执行的方法种类
                    // 简化 只处理select 因为sqlSession只写了一种
                    if ("select".equalsIgnoreCase(function.getSqlType())) {

                        return exampleSqlSession.selectOne(function.getSql(), args[0]);
                    }
                }
            }
        }

        return null;
    }
}
