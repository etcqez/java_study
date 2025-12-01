package org.example.exmaplespringboot;

import org.apache.catalina.LifecycleException;
import org.apache.catalina.startup.Tomcat;

public class ExampleSpringApplication {

    //创建tomcat对象，并关联spring容器
    public static void run() {
        Tomcat tomcat = new Tomcat();
        //让tomcat可以将将请求转发到spring web 容器，因此需要进行关联
        ///abc是application context
        tomcat.addWebapp("/abc","/Users/f/example_springboot/example_springboot");
        tomcat.setPort(9090);
        try {
            tomcat.start();
            System.out.println("等待请求");
            tomcat.getServer().await();
        } catch (LifecycleException e) {
            throw new RuntimeException(e);
        }
    }
}
