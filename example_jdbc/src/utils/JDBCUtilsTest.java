package utils;

import org.junit.Test;

import java.sql.*;

public class JDBCUtilsTest {

    @Test
    public void testDML() {

        Connection connect = JDBCUtils.getConnect();

//        10, NULL, 'xx@xx.com', 1, 'kate', 10000
        String sql = "INSERT INTO `monster` \n" +
                "(`age`, `birthday`, `email`, `gender`, `name`, `salary`) \n" +
                "VALUES (?, ?, ?, ?, ?, ?)\n";

        PreparedStatement preparedStatement = null;
        try {
            preparedStatement = connect.prepareStatement(sql);
            preparedStatement.setInt(1, 20);
            preparedStatement.setDate(2, new java.sql.Date(System.currentTimeMillis()));
            preparedStatement.setString(3, "test@test.com");
            preparedStatement.setInt(4, 0);
            preparedStatement.setString(5, "tom");
            preparedStatement.setInt(6, 10000);
            preparedStatement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            JDBCUtils.close(null, preparedStatement, connect);
        }
    }

    @Test
    public void testSelect() {
        Connection connect = JDBCUtils.getConnect();
        String sql = "SELECT * FROM `monster`\n";
        ResultSet resultSet = null;
        PreparedStatement preparedStatement = null;
        try {
            preparedStatement = connect.prepareStatement(sql);
            resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                int id = resultSet.getInt(1);
                String name = resultSet.getString(2);
                Date birthday = resultSet.getDate(3);
                System.out.println(id + "\t" + name + "\t" + birthday);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {

            JDBCUtils.close(resultSet, preparedStatement, connect);
        }

    }
}
