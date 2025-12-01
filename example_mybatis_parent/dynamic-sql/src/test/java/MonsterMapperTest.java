import entity.Monster;
import mapper.MonsterMapper;
import org.apache.ibatis.session.SqlSession;
import org.junit.Before;
import org.junit.Test;
import util.MyBatisUtils;

import java.util.HashMap;
import java.util.List;

public class MonsterMapperTest {

    private SqlSession sqlSession;
    private MonsterMapper monsterMapper;

    @Before
    public void init() {
        sqlSession = MyBatisUtils.getSqlSession();
        monsterMapper = sqlSession.getMapper(MonsterMapper.class);
        System.out.println("monsterMapper = " + monsterMapper.getClass());
    }

    @Test
    public void findMonsterByAge() {
        List<Monster> monsters = monsterMapper.findMonsterByAge(-1);
        for (Monster monster : monsters) {
            System.out.println("monster = " + monster);
        }
        if (sqlSession != null) {
            sqlSession.close();
        }
        System.out.println("操作成功");
    }

    @Test
    public void findMonsterByIdAndName() {
        Monster monster = new Monster();
//        monster.setAge(-111);
//        monster.setName("牛魔王");
        List<Monster> monsters = monsterMapper.findMonsterByIdAndName(monster);
        for (Monster monster1 : monsters) {
            System.out.println("monster1 = " + monster1);
        }
    }

    @Test
    public void findMonsterByAgeOrName_choose() {

        HashMap<String, Object> map = new HashMap<>();
//        map.put("name", "牛魔王");
//        map.put("age", 50);

        List<Monster> monsters = monsterMapper.findMonsterByAgeOrName_choose(map);
        for (Monster monster : monsters) {
            System.out.println("monster = " + monster);
        }

        if (sqlSession != null) {
            sqlSession.close();
        }
    }

    @Test
    public void findMonsterByAge_forEach() {

        HashMap<String, Object> map = new HashMap<>();
//        map.put("ids", Arrays.asList(10));

        List<Monster> monsters = monsterMapper.findMonsterById_forEach(map);
        for (Monster monster : monsters) {
            System.out.println("monster = " + monster);
        }

        if (sqlSession != null) {
            sqlSession.close();
        }
    }

    @Test
    public void findMonsterByName_Trim() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("name", "牛魔王");
        map.put("age", 90);

        List<Monster> monsters = monsterMapper.findMonsterByName_Trim(map);
        for (Monster monster : monsters) {
            System.out.println("monster = " + monster);
        }

        if (sqlSession != null) {
            sqlSession.close();
        }
    }

    @Test
    public void updateMonster_set() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("id", 1);
        map.put("name", "牛魔王2-100");
        map.put("age", 90);
        map.put("email", "110@qq.com");

        monsterMapper.updateMonster_set(map);
        if (sqlSession != null) {
            sqlSession.commit();
            sqlSession.close();
        }
    }
}
