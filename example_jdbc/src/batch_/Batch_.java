package batch_;

import org.junit.Test;
import utils.JDBCUtils;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class Batch_ {

    //    传统的方式耗时=1565ms
    @Test
    public void noBatch() throws Exception {

        Connection connect = JDBCUtils.getConnect();
        String sql = "INSERT INTO `monster` \n" +
                "(`age`, `birthday`, `email`, `gender`, `name`, `salary`) \n" +
                "VALUES (?, ?, ?, ?, ?, ?)\n";
        PreparedStatement preparedStatement = connect.prepareStatement(sql);

        System.out.println("开始执行");
        long start = System.currentTimeMillis();

        for (int i = 0; i < 5000; i++) {
            preparedStatement.setInt(1, 20);
            preparedStatement.setDate(2, new java.sql.Date(System.currentTimeMillis()));
            preparedStatement.setString(3, "test@test.com");
            preparedStatement.setInt(4, 0);
            preparedStatement.setString(5, "tom" + i);
            preparedStatement.setInt(6, 10000);
            preparedStatement.executeUpdate();
        }
        long end = System.currentTimeMillis();
        System.out.println("传统的方式耗时=" + (end - start) + "ms");
        JDBCUtils.close(null, preparedStatement, connect);
    }

    @Test
    public void batch() throws Exception {

        Connection connect = JDBCUtils.getConnect();
        String sql = "INSERT INTO `monster` \n" +
                "(`age`, `birthday`, `email`, `gender`, `name`, `salary`) \n" +
                "VALUES (?, ?, ?, ?, ?, ?)\n";
        PreparedStatement preparedStatement = connect.prepareStatement(sql);

        System.out.println("开始执行");
        long start = System.currentTimeMillis();

        for (int i = 0; i < 5000; i++) {
            preparedStatement.setInt(1, 20);
            preparedStatement.setDate(2, new java.sql.Date(System.currentTimeMillis()));
            preparedStatement.setString(3, "test@test.com");
            preparedStatement.setInt(4, 0);
            preparedStatement.setString(5, "tom" + i);
            preparedStatement.setInt(6, 10000);

            // 加入到批处理包中
            preparedStatement.addBatch();
            // 当有1000条记录时，批量执行
            if ((i + 1) % 100 == 0) {
                preparedStatement.executeBatch();
                // 清空
                preparedStatement.clearBatch();
            }
        }
        long end = System.currentTimeMillis();
        System.out.println("批量的方式耗时=" + (end - start) + "ms");
        JDBCUtils.close(null, preparedStatement, connect);

    }
}
