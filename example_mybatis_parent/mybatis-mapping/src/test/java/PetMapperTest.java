import entity.Pet;
import entity.User;
import mapper.PetMapper;
import org.apache.ibatis.session.SqlSession;
import org.junit.Before;
import org.junit.Test;
import util.MyBatisUtils;

import java.util.List;

public class PetMapperTest {

    SqlSession sqlSession;
    PetMapper petMapper;

    @Before
    public void init() {
        sqlSession = MyBatisUtils.getSqlSession();
        petMapper = sqlSession.getMapper(PetMapper.class);
    }

    @Test
    public void getPetByUserId() {
        List<Pet> pets = petMapper.getPetByUserId(1);
        for (Pet pet : pets) {
            System.out.println("宠物信息-" + pet.getId() + "-" + pet.getNickname());
            User user = pet.getUser();
            System.out.println("主人信息-" + user.getId() + "-" + user.getName());
        }

        if (sqlSession != null) {
            sqlSession.close();
        }
    }

    @Test
    public void getPetById() {
        Pet pet = petMapper.getPetById(4);
        System.out.println("宠物信息-" + pet.getId() + "-" + pet.getNickname());
        User user = pet.getUser();
        System.out.println("主人信息-" + user.getId() + "-" + user.getName());

        if (sqlSession != null) {
            sqlSession.close();
        }
    }
}
