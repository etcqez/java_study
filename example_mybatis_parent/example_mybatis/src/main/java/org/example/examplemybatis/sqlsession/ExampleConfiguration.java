package org.example.examplemybatis.sqlsession;

import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.Element;
import org.dom4j.io.SAXReader;
import org.example.examplemybatis.config.Function;
import org.example.examplemybatis.config.MapperBean;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * 读取文件
 * mybatis配置文件
 * mapper文件
 */
public class ExampleConfiguration {

    private static ClassLoader loader = ClassLoader.getSystemClassLoader();

    public Connection build(String resource) {
        Connection connection = null;
        try {
            InputStream stream = loader.getResourceAsStream(resource);
            SAXReader saxReader = new SAXReader();
            Document document = saxReader.read(stream);
            Element rootElement = document.getRootElement();
            System.out.println("root=" + rootElement);

            connection = evalDataSource(rootElement);
        } catch (DocumentException e) {
            throw new RuntimeException(e);
        }
        return connection;
    }

    private Connection evalDataSource(Element node) {

        if (!("database".equals(node.getName()))) {
            throw new RuntimeException("root 节点应该是<database>");
        }
        String driverClassName = null;
        String url = null;
        String username = null;
        String password = null;

        for (Object item : node.elements("property")) {
            Element i = (Element) item;
            String name = i.attributeValue("name");
            String value = i.attributeValue("value");

            if (name == null || value == null) {
                throw new RuntimeException("property 节点没有设置name或者value属性");
            }

            switch (name) {
                case "url":
                    url = value;
                    break;
                case "driverClassName":
                    driverClassName = value;
                    break;
                case "username":
                    username = value;
                    break;
                case "password":
                    password = value;
                    break;
                default:
                    throw new RuntimeException("属性名没有匹配到..");
            }
        }
        Connection connection = null;
        try {
            Class.forName(driverClassName);
            connection = DriverManager.getConnection(url, username, password);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return connection;
    }

    // 用来封装mapperBean的方法
    public MapperBean readMapper(String path) {
        MapperBean mapperBean = new MapperBean();

        try {
            InputStream stream = loader.getResourceAsStream(path);
            SAXReader saxReader = new SAXReader();
            Document document = saxReader.read(stream);
            Element rootElement = document.getRootElement();

            String namespace = rootElement.attributeValue("namespace").trim();
            mapperBean.setInterfaceName(namespace);

            // 得到root的迭代器
            Iterator rootIterator = rootElement.elementIterator();
            List<Function> list = new ArrayList<>();
            while (rootIterator.hasNext()) {
                // dom4j Element
                Element e = (Element) rootIterator.next();
                Function function = new Function();
                String sqlType = e.getName().trim();
                String funcName = e.attributeValue("id").trim();
                String resultType = e.attributeValue("resultType").trim();
                String sql = e.getText().trim();

                // 封装
                function.setSql(sql);
                function.setFuncName(funcName);
                function.setSqlType(sqlType);

                // function的 resultType 是Object实例
                // 用反射创建对象
                Object object = Class.forName(resultType).newInstance();
                function.setResultType(object);
                function.setResultType(object);
                list.add(function);
            }
            mapperBean.setFunctions(list);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return mapperBean;
    }
}
