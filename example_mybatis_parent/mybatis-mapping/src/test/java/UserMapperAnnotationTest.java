import entity.Pet;
import entity.User;
import mapper.UserMapperAnnotation;
import org.apache.ibatis.session.SqlSession;
import org.junit.Before;
import org.junit.Test;
import util.MyBatisUtils;

public class UserMapperAnnotationTest {

    SqlSession sqlSession;
    UserMapperAnnotation userMapperAnnotation;

    @Before
    public void init() {
        sqlSession = MyBatisUtils.getSqlSession();
        userMapperAnnotation = sqlSession.getMapper(UserMapperAnnotation.class);
    }

    @Test
    public void getUserById() {
        User user = userMapperAnnotation.getUserById(1);

        System.out.println("user信息-" + user.getId() + "-" + user.getName());
        for (Pet pet : user.getPets()) {
            System.out.println("养的宠物信息-" + pet.getId() + "-" + pet.getNickname());
        }

        if (sqlSession != null) {
            sqlSession.close();
        }
    }

}
