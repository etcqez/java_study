package preparedstatement_;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.sql.*;
import java.util.Properties;
import java.util.Scanner;

public class PreparedStatement_ {
    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);

        // 3 OR '1'='1' OR'
        // OR '1' = '1
        System.out.println("请输入管理员的id");
        String id = scanner.nextLine();
        System.out.println("请输入管理员的name");
        String name = scanner.nextLine();

        Properties properties = new Properties();
        properties.load(new FileInputStream("src/mysql.properties"));
        String user = properties.getProperty("user");
        String password = properties.getProperty("password");
        String url = properties.getProperty("url");
        String driver = properties.getProperty("driver");

        Class<?> aClass = Class.forName(driver);

        Connection connection = DriverManager.getConnection(url, user, password);

        String sql = "SELECT `id`, `name` FROM `monster` WHERE `id` = ? AND `name` = ?";
        PreparedStatement preparedStatement = connection.prepareStatement(sql);

        // 给 ? 赋值
        preparedStatement.setString(1, id);
        preparedStatement.setString(2, name);

        // 这里执行 executeQuery，不要在写sql
        ResultSet resultSet = preparedStatement.executeQuery();
        if (resultSet.next()) {
            System.out.println("恭喜，登录成功");
        } else{
            System.out.println("对不起，登录失败");
        }

        resultSet.close();
        preparedStatement.close();
        connection.close();
    }
}
