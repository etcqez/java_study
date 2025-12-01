import entity.Pet;
import entity.User;
import mapper.UserMapper;
import org.apache.ibatis.session.SqlSession;
import org.junit.Before;
import org.junit.Test;
import util.MyBatisUtils;

public class UserMapperTest {

    SqlSession sqlSession;
    UserMapper userMapper;

    @Before
    public void init() {
        sqlSession = MyBatisUtils.getSqlSession();
        userMapper = sqlSession.getMapper(UserMapper.class);
    }

    @Test
    public void getUserById() {
        User user = userMapper.getUserById(2);

        System.out.println("user信息-" + user.getId() + "-" + user.getName());
        for (Pet pet : user.getPets()) {
            System.out.println("养的宠物信息-" + pet.getId() + "-" + pet.getNickname());
        }

        if (sqlSession != null) {
            sqlSession.close();
        }
    }

}
