package myioc;

import annotation.ExampleSpringConfig;
import component.mycomponent.MyComponent;
import component.mycomponent.UserAction;
import component.mycomponent.UserDao;
import component.mycomponent.UserService;
import org.apache.avalon.framework.configuration.ConfigurationException;
import org.junit.Test;

public class MyApplicationContextTest {

    @Test
    public void testApplicationContext() throws ConfigurationException, ClassNotFoundException, InstantiationException, IllegalAccessException {
        MyApplicationContext ioc = new MyApplicationContext(ExampleSpringConfig.class);
        System.out.println("ok");

        MyComponent myComponent = (MyComponent)ioc.getBean("myComponent");
        System.out.println("myComponent = " + myComponent);
        UserService userService = (UserService) ioc.getBean("userService");
        System.out.println("userService = " + userService);
        UserDao userDao = (UserDao) ioc.getBean("userDao");
        System.out.println("userDao = " + userDao);
        UserAction userAction = (UserAction) ioc.getBean("userAction");
        System.out.println("userAction = " + userAction);
    }
}
