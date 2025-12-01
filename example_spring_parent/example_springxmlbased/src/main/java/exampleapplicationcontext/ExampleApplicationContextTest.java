package exampleapplicationcontext;

import bean.Monster;
import org.dom4j.DocumentException;
import org.junit.Test;

public class ExampleApplicationContextTest {

    @Test
    public void test() throws Exception {
        ExampleApplicationContext ioc = new ExampleApplicationContext("beans.xml");
        Monster monster = (Monster)ioc.getBean("monster01");
        System.out.println("monster = " + monster);
        System.out.println("ok");
    }
}
