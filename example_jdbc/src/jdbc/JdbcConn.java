package jdbc;

import com.mysql.jdbc.Driver;
import org.junit.Test;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class JdbcConn {
    @Test
    public void connect02() throws InstantiationException, IllegalAccessException, ClassNotFoundException, SQLException {
        Class<?> aClass = Class.forName("com.mysql.jdbc.Driver");
        Driver driver = (Driver) aClass.newInstance();

        String url = "jdbc:mysql://localhost:3306/mybatis";
        Properties properties = new Properties();
        properties.setProperty("user", "root");
        properties.setProperty("password", "root");

        Connection conn = driver.connect(url, properties);
        System.out.println("方式2=" + conn);
    }

    @Test
    public void connect03() throws InstantiationException, IllegalAccessException, ClassNotFoundException, SQLException {
        Class<?> aClass = Class.forName("com.mysql.jdbc.Driver");
        Driver driver = (Driver) aClass.newInstance();

        String url = "jdbc:mysql://localhost:3306/mybatis";
        String user = "root";
        String password = "root";

        DriverManager.registerDriver(driver);
        Connection connection = DriverManager.getConnection(url, user, password);
        System.out.println("方式3=" + connection);
    }

    // 使用Class.forname自动完成注册驱动，简化代码
    // 这种方式获取连接是使用的最多的，推荐使用
    @Test
    public void connect04() throws InstantiationException, IllegalAccessException, ClassNotFoundException, SQLException {
        Class<?> aClass = Class.forName("com.mysql.jdbc.Driver");
//        Driver driver = (Driver) aClass.newInstance();

        String url = "jdbc:mysql://localhost:3306/mybatis";
        String user = "root";
        String password = "root";

//        DriverManager.registerDriver(driver);
        Connection connection = DriverManager.getConnection(url, user, password);
        System.out.println("方式4=" + connection);
    }

    // 方式5: 在4的基础上增加配置文件
    @Test
    public void connect05() throws InstantiationException, IllegalAccessException, ClassNotFoundException, SQLException, IOException {

        Properties properties = new Properties();
        properties.load(new FileInputStream("src/mysql.properties"));
        String user = properties.getProperty("user");
        String password = properties.getProperty("password");
        String url = properties.getProperty("url");
        String driver = properties.getProperty("driver");

        Class<?> aClass = Class.forName(driver);

        Connection connection = DriverManager.getConnection(url, user, password);

        System.out.println("方式5=" + connection);
    }
}
