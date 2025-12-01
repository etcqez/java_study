package org.example.examplemybatis.sqlsession;

import org.example.entity.Monster;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ExampleExecutor implements Executor{

    private ExampleConfiguration exampleConfiguration = new ExampleConfiguration();

    // 只能根据id查询一个monster
    @Override
    public <T> T query(String sql, Object parameter) {
        Connection connection = getConnection();
        ResultSet set = null;
        PreparedStatement preparedStatement = null;

        try {
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, parameter.toString());
            set = preparedStatement.executeQuery();

            Monster monster = new Monster();

            while (set.next()) {
                monster.setId(set.getInt("id"));
                monster.setName(set.getString("name"));
                monster.setAge(set.getInt("age"));
                monster.setEmail(set.getString("email"));
                monster.setGender(set.getInt("gender"));
                monster.setBirthday(set.getDate("birthday"));
                monster.setSalary(set.getDouble("salary"));
            }
            return (T) monster;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                if(set != null) {
                    set.close();
                }
                if(preparedStatement != null) {
                    preparedStatement.close();
                }
                if(connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }

    private Connection getConnection() {
        return exampleConfiguration.build("example_mybatis.xml");
    }
}
