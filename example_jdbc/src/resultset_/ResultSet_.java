package resultset_;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.*;
import java.util.Properties;

public class ResultSet_ {
    public static void main(String[] args) throws IOException, ClassNotFoundException, SQLException {

        Properties properties = new Properties();
        properties.load(new FileInputStream("src/mysql.properties"));
        String user = properties.getProperty("user");
        String password = properties.getProperty("password");
        String url = properties.getProperty("url");
        String driver = properties.getProperty("driver");

        Class<?> aClass = Class.forName(driver);

        Connection connection = DriverManager.getConnection(url, user, password);

        Statement statement = connection.createStatement();
        String sql = "SELECT `id`, `name`, `birthday` FROM `monster`\n";

        // 执行查询语句，该语句返回单个ResultSet对象
        ResultSet resultSet = statement.executeQuery(sql);

        // 使用while取出数据
        while (resultSet.next()) {
            int id = resultSet.getInt(1);
            String name = resultSet.getString(2);
            Date birthday = resultSet.getDate(3);
            System.out.println(id + "\t" + name + "\t" + birthday);
        }

        // 关闭连接
        resultSet.close();
        statement.close();
        connection.close();

    }
}
