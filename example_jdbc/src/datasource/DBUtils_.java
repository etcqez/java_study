package datasource;

import  org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;
import org.apache.commons.dbutils.handlers.ScalarHandler;
import org.junit.Test;
import utils.JDBCUtils;

import java.sql.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class DBUtils_ {

    @Test
    public void testQueryMany() throws SQLException {

        Connection connection = JDBCUtilsByDruid.getConnection();

        QueryRunner queryRunner = new QueryRunner();
        String sql = "SELECT * FROM `monster`";
        List<Monster> list = queryRunner.query(connection, sql, new BeanListHandler<>(Monster.class));
        for (Monster monster : list) {
            System.out.println(monster);
        }


        JDBCUtilsByDruid.close(null, null, connection);
    }

    // 返回的结果是单行记录(单个bean对象)
    @Test
    public void testQuerySingle() throws SQLException {

        Connection connection = JDBCUtilsByDruid.getConnection();

        QueryRunner queryRunner = new QueryRunner();
        String sql = "SELECT * FROM `monster` WHERE id=?";
        Monster monster = queryRunner.query(connection, sql, new BeanHandler<>(Monster.class), 1);
        System.out.println(monster);

        JDBCUtilsByDruid.close(null, null, connection);
    }

    // 返回的结果是单行单列
    @Test
    public void testQueryScalar() throws SQLException {

        Connection connection = JDBCUtilsByDruid.getConnection();

        QueryRunner queryRunner = new QueryRunner();
        String sql = "SELECT `name` FROM `monster` WHERE id=?";
        Object object = queryRunner.query(connection, sql, new ScalarHandler(), 1);
        System.out.println(object);

        JDBCUtilsByDruid.close(null, null, connection);
    }

    @Test
    public void testDML() throws SQLException {

        Connection connection = JDBCUtilsByDruid.getConnection();

        QueryRunner queryRunner = new QueryRunner();
        String sql = "        INSERT INTO `monster`\n" +
                "        (`age`, `birthday`, `email`, `gender`, `name`, `salary`)\n" +
                "        VALUES (20, ?, 'text@test.com', 1, 'tom', 1000)\n";
        int affectedRow = queryRunner.update(connection, sql, new Date(System.currentTimeMillis()));
        System.out.println(affectedRow > 0 ? "执行成功" : "执行没有影响到表");

        JDBCUtilsByDruid.close(null, null, connection);

    }
}
