package myioc;

import annotation.ComponentScan;
import org.apache.avalon.framework.configuration.ConfigurationException;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.io.File;
import java.util.concurrent.ConcurrentHashMap;

public class MyApplicationContext {

    private final ConcurrentHashMap ioc = new ConcurrentHashMap();

    public MyApplicationContext(Class clazz) throws ConfigurationException, ClassNotFoundException, InstantiationException, IllegalAccessException {

        if (!clazz.isAnnotationPresent(ComponentScan.class)) {
            throw new ConfigurationException("配置类没有配置@ComponentScan");
        }

        ComponentScan componentScan = (ComponentScan) clazz.getDeclaredAnnotation(ComponentScan.class);
        String packageName = componentScan.value();
        String packagePath = packageName.replace('.', '/');
        System.out.println("packagePath = " + packagePath);

        String path = clazz.getClassLoader().getResource(packagePath).getPath();
        System.out.println("path = " + path);
        File file = new File(path);
        if (file.isDirectory()) {
            for (File f : file.listFiles()) {

                String fileName = f.getAbsolutePath();
                if(fileName.endsWith(".class")){
                    System.out.println("fileName = " + fileName);

                    int indexOfBackSplash = fileName.lastIndexOf("/");
                    String className = fileName.substring(indexOfBackSplash + 1, fileName.lastIndexOf(".class"));
                    System.out.println("className = " + className);
                    String classFullName = packageName + "." + className;

                    Class<?> aClass = Class.forName(classFullName);
                    if (aClass.isAnnotationPresent(Component.class) ||
                    aClass.isAnnotationPresent(Repository.class) ||
                            aClass.isAnnotationPresent(Service.class) ||
                            aClass.isAnnotationPresent(Controller.class)){

                        System.out.println("aClass = " + aClass);
                        Object o = aClass.newInstance();
                        ioc.put(StringUtils.uncapitalize(className), o);
                    }

                }
            }
        }
    }

    public Object getBean(String beanName) {
        return ioc.get(beanName);
    }
}
