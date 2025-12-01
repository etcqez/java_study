package exampleapplicationcontext;

import bean.Monster;
import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.Element;
import org.dom4j.io.SAXReader;

import java.io.File;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 这个程序用于实现Spring的一个简单窗口机制
 * 这里仅实现如何将beans.xml文件进行解析，并生成对象，放入到容器中
 */
public class ExampleApplicationContext {

    private ConcurrentHashMap<String,Object> singletonObjects = new ConcurrentHashMap<>();

    public ExampleApplicationContext(String iocBeanXmlFile) throws Exception {

        // 得到类加载路径
        String path = this.getClass().getResource("/").getPath();

        SAXReader saxReader = new SAXReader();
        Document document = saxReader.read(new File(path + iocBeanXmlFile));

        Element rootElement = document.getRootElement();
        Element bean = (Element) rootElement.elements("bean").get(0);

        String id = bean.attributeValue("id");
        String  classFullPath = bean.attributeValue("class");

        System.out.println("id = " + id);
        System.out.println("classFullPath = " + classFullPath);
        List<Element> property = bean.elements("property");

        int monsterId = Integer.parseInt(property.get(0).attributeValue("value"));
        String name = property.get(1).attributeValue("value");
        String skill = property.get(2).attributeValue("value");

        System.out.println("monsterId = " + monsterId);
        System.out.println("name = " + name);
        System.out.println("skill = " + skill);

        // 此时就有
        // 类的全路径 属性 属性值
        // 使用反射 创建对象
        Class<?> aClass = Class.forName(classFullPath);
        Monster o = (Monster)aClass.newInstance();

//        Method[] declaredMethods = aClass.getDeclaredMethods();
        // 这里简化
        o.setMonsterId(monsterId);
        o.setName(name);
        o.setSkill(skill);

        // 放入
        singletonObjects.put(id,o);
    }

    public Object getBean(String id) {
        return singletonObjects.get(id);
    }
}
