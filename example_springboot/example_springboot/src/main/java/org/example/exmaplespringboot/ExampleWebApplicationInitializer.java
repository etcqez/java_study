package org.example.exmaplespringboot;

import org.example.exmaplespringboot.config.Config;
import org.springframework.web.WebApplicationInitializer;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.ServletRegistration;

/**
 * 1. 创建我们的Spring容器
 * 2. 加载/关联Spring容器的配置-按照注解的方式
 * 3. 完成Spring容器配置的bean的创建，依赖注入
 * 4. 创建前端控制器DispatcherService，并让其持有Spring容器
 * 5. 当DispatcherServlet持有容器，就可以进行分发映射
 * 6. 这个onStartup是Tomcat调用，并把ServletContext对象传入
 */
public class ExampleWebApplicationInitializer implements WebApplicationInitializer {
    @Override
    public void onStartup(ServletContext servletContext) throws ServletException {

        System.out.println("startup...");
        //容器
        AnnotationConfigWebApplicationContext ac = new AnnotationConfigWebApplicationContext();
        //注册配置类
        ac.register(Config.class);
        //完成bean的创建和配置
        ac.refresh();

        //创建注册非常重要的前端控制器
        DispatcherServlet dispatcherServlet = new DispatcherServlet(ac);

        ServletRegistration.Dynamic registration = servletContext.addServlet("app", dispatcherServlet);

        //当tomcat启动时，加载dispatcherServlet
        registration.setLoadOnStartup(1);
        registration.addMapping("/");

    }
}
