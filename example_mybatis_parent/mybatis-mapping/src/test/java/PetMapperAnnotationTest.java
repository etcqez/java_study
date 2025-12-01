import entity.Pet;
import entity.User;
import mapper.PetMapperAnnotation;
import org.apache.ibatis.session.SqlSession;
import org.junit.Before;
import org.junit.Test;
import util.MyBatisUtils;

import java.util.List;

public class PetMapperAnnotationTest {

    SqlSession sqlSession;
    PetMapperAnnotation petMapperAnnotation;

    @Before
    public void init() {
        sqlSession = MyBatisUtils.getSqlSession();
        petMapperAnnotation = sqlSession.getMapper(PetMapperAnnotation.class);
    }

    @Test
    public void getPetByUserId() {
        List<Pet> pets = petMapperAnnotation.getPetByUserId(1);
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
        Pet pet = petMapperAnnotation.getPetById(4);
        System.out.println("宠物信息-" + pet.getId() + "-" + pet.getNickname());
        User user = pet.getUser();
        System.out.println("主人信息-" + user.getId() + "-" + user.getName());

        if (sqlSession != null) {
            sqlSession.close();
        }
    }
}
