package datasource;

import org.junit.Test;
import utils.JDBCUtils;

import java.sql.*;
import java.util.ArrayList;

public class JDBCUtilsByDruidTest {

    @Test
    public void testSelect() {
        Connection connect = null;
        String sql = "SELECT `id`, `name`, `birthday` FROM `monster`\n";
        ResultSet resultSet = null;
        PreparedStatement preparedStatement = null;
        try {
            connect = JDBCUtilsByDruid.getConnection();
            System.out.println(connect.getClass());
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

            JDBCUtilsByDruid.close(resultSet, preparedStatement, connect);
        }

    }

    // 使用土方法来解决ResultSet 封装成 ArrayList
    @Test
    public void testSelectToArrayList() {
        Connection connect = null;
        String sql = "SELECT `id`, `name`, `birthday` FROM `monster`\n";
        ResultSet resultSet = null;
        PreparedStatement preparedStatement = null;
        ArrayList<Monster> list = new ArrayList<>();
        try {
            connect = JDBCUtilsByDruid.getConnection();
            System.out.println(connect.getClass());
            preparedStatement = connect.prepareStatement(sql);
            resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                int id = resultSet.getInt(1);
                String name = resultSet.getString(2);
                Date birthday = resultSet.getDate(3);

                list.add(new Monster(id, 11, name, "x@x.com", birthday,100,1));
                System.out.println(id + "\t" + name + "\t" + birthday);
            }
            System.out.println("list集合中的数据=" + list);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {

            JDBCUtilsByDruid.close(resultSet, preparedStatement, connect);
        }

    }

}
