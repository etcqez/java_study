package exampleioc;

import annotation.ExampleSpringConfig;
import component.MyComponent;
import component.UserAction;
import component.UserDao;
import component.UserService;
import org.junit.Test;

public class ExampleSpringApplicationContextTest {

    @Test
    public void test() {
        ExampleSpringApplicationContext ioc = new ExampleSpringApplicationContext(ExampleSpringConfig.class);
        System.out.println("ok");

        UserAction userAction = (UserAction)ioc.getBean("userAction");
        System.out.println("userAction = " + userAction);

        MyComponent myComponent = (MyComponent)ioc.getBean("example");
        System.out.println("component = " + myComponent);

        UserDao userDao = (UserDao)ioc.getBean("userDao");
        System.out.println("userDao = " + userDao);

        UserService userService = (UserService) ioc.getBean("userService");
        System.out.println("userService = " + userService);
    }
}
