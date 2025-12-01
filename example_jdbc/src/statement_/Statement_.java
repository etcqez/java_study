package statement_;

import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Properties;
import java.util.Scanner;

/**
 * statement的注入问题
 */
public class Statement_ {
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

        Statement statement = connection.createStatement();
        String sql = "SELECT `id`, `name` FROM `monster` WHERE `id` = " + id + " AND `name` = '" + name + "'";

        ResultSet resultSet = statement.executeQuery(sql);
        if (resultSet.next()) {
            System.out.println("恭喜，登录成功");
        } else{
            System.out.println("对不起，登录失败");
        }

        resultSet.close();
        statement.close();
        connection.close();

    }
}
