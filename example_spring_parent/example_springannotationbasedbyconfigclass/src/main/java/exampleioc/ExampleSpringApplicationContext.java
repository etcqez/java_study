package exampleioc;

import annotation.ComponentScan;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.io.File;
import java.net.URL;
import java.util.concurrent.ConcurrentHashMap;

public class ExampleSpringApplicationContext {

    private Class configClass;
    private final ConcurrentHashMap<String, Object> ioc = new ConcurrentHashMap<>();

    public ExampleSpringApplicationContext(Class configClass) {
        this.configClass = configClass;
        System.out.println("configClass = " + configClass);
        ComponentScan componentScan = (ComponentScan) this.configClass.getDeclaredAnnotation(ComponentScan.class);

        String packageName = componentScan.value();
        System.out.println("要扫描的包 = " + packageName);

        ClassLoader classLoader = ExampleSpringApplicationContext.class.getClassLoader();
        URL resource = classLoader.getResource("component");
        System.out.println("resource = " + resource);

        File file = new File(resource.getFile());
        if (file.isDirectory()) {
            File[] files = file.listFiles();
            for (File f : files) {
//                System.out.println("f = " + f);
                String absolutePath = f.getAbsolutePath();
//                System.out.println("absolutePath = " + absolutePath);

                if (absolutePath.endsWith(".class")) {
                    int indexofbackslash = absolutePath.lastIndexOf("/");
                    String className = absolutePath.substring(indexofbackslash + 1, absolutePath.lastIndexOf(".class"));
                    System.out.println("className = " + className);
                    String classFullName = packageName + "." + className;

                    // 判断注解 Component
                    try {
                        Class<?> aClass = classLoader.loadClass(classFullName);
                        if (aClass.isAnnotationPresent(Component.class) ||
                                aClass.isAnnotationPresent(Service.class) ||
                                aClass.isAnnotationPresent(Controller.class) ||
                                aClass.isAnnotationPresent(Repository.class)) {

                            if (aClass.isAnnotationPresent(Component.class)) {
                                Component component = aClass.getDeclaredAnnotation(Component.class);
                                String id = component.value();

                                if (!"".equals(id)) {
                                    className = id;
                                }
                            }
                            // 反射
                            Class<?> clazz = Class.forName(classFullName);
                            Object instance = clazz.newInstance();

                            ioc.put(StringUtils.uncapitalize(className), instance);
                        }
                    } catch (ClassNotFoundException e) {
                        throw new RuntimeException(e);

                    } catch (InstantiationException e) {
                        throw new RuntimeException(e);
                    } catch (IllegalAccessException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
    }

    public Object getBean(String beanName) {
        return ioc.get(beanName);
    }
}
