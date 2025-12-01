package jdbc;

import com.mysql.jdbc.Driver;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

public class Jdbc01 {
    public static void main(String[] args) throws SQLException {

        // 注册驱动
        Driver driver = new Driver();

        // 得到连接
        String url = "jdbc:mysql://localhost:3306/mybatis";

        // 用户名密码放入Properties对象
        Properties properties = new Properties();
        properties.setProperty("user", "root");
        properties.setProperty("password", "root");

        Connection connect = driver.connect(url, properties);

        // 执行sql
        String sql = "INSERT INTO `monster` \n" +
                "(`age`, `birthday`, `email`, `gender`, `name`, `salary`) \n" +
                "VALUES (20, NULL, 'xx@xinlang.com', 0, 'jack', 100000)\n";
        Statement statement = connect.createStatement();
        int rows = statement.executeUpdate(sql);
        System.out.println(rows > 0 ? "成功" : "失败");

        // 关闭连接
        statement.close();
        connect.close();
    }
}
