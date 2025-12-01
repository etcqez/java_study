package dao_.test;

import dao_.dao.MonsterDAO;
import dao_.domain.Monster;
import org.junit.Test;

import java.util.Date;
import java.util.List;

public class TestDAO {

    @Test
    public void testMonsterDAO() {

        MonsterDAO monsterDAO = new MonsterDAO();
        // 查询
        List<Monster> monsters = monsterDAO.queryMulti("SELECT * FROM `monster` WHERE age=?", Monster.class, 20);
        System.out.println("===查询结果===");
        for (Monster monster : monsters) {
            System.out.println(monster);
        }

        // 查询单行记录
        Monster monster = monsterDAO.querySingle("SELECT * FROM `monster` WHERE age=?", Monster.class, 10);
        System.out.println("===查询单行结果===");
        System.out.println(monster);

        // 查询单行单列
        Object object = monsterDAO.queryScalar("SELECT `name` FROM `monster` WHERE age=?", 10);
        System.out.println("===查询单行单列===");
        System.out.println(object);

        // dml
        int update = monsterDAO.update("        INSERT INTO `monster`\n" +
                "        (`age`, `birthday`, `email`, `gender`, `name`, `salary`)\n" +
                "        VALUES (20, ?, 'text@test.com', 1, 'tom', 1000)\n", new Date(System.currentTimeMillis()));
        System.out.println(update > 0 ? "执行成功" : "执行没有影响到表");
    }
}
