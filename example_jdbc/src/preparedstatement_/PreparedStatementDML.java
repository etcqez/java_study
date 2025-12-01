package preparedstatement_;

import java.io.FileInputStream;
import java.sql.*;
import java.util.Date;
import java.util.Properties;
import java.util.Scanner;

public class PreparedStatementDML {
    public static void main(String[] args) throws Exception {

        Properties properties = new Properties();
        properties.load(new FileInputStream("src/mysql.properties"));
        String user = properties.getProperty("user");
        String password = properties.getProperty("password");
        String url = properties.getProperty("url");
        String driver = properties.getProperty("driver");

        Class<?> aClass = Class.forName(driver);

        Connection connection = DriverManager.getConnection(url, user, password);

        String sql = "INSERT INTO `monster` \n" +
                "(`age`, `birthday`, `email`, `gender`, `name`, `salary`) \n" +
                "VALUES (?, ?, ?, ?, ?, ?)\n";
        PreparedStatement preparedStatement = connection.prepareStatement(sql);

        // 给 ? 赋值
//        100, NULL, 'xx@qq.com', 1, 'jerry', 1000
        preparedStatement.setInt(1, 100);
        preparedStatement.setDate(2, null);
        preparedStatement.setString(3, "xx@qq.com");
        preparedStatement.setInt(4, 1);
        preparedStatement.setString(5, "jerry");
        preparedStatement.setInt(6, 1000);

        int rows = preparedStatement.executeUpdate();
        System.out.println(rows > 0 ? "执行成功" : "执行失败");

        preparedStatement.close();
        connection.close();
    }
}
