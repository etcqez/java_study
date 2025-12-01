import entity.Person;
import mapper.PersonMapperAnnotation;
import org.apache.ibatis.session.SqlSession;
import org.junit.Before;
import org.junit.Test;
import util.MyBatisUtils;

public class PersonMapperAnnotationTest {

    SqlSession sqlSession;
    PersonMapperAnnotation personMapperAnnotation;

    @Before
    public void init() {

        SqlSession sqlSession = MyBatisUtils.getSqlSession();
        personMapperAnnotation = sqlSession.getMapper(PersonMapperAnnotation.class);
    }

    @Test
    public void getPersonById() {

        Person person = personMapperAnnotation.getPersonById(1);
        System.out.println("person = " + person);

        if (sqlSession  != null) {
            sqlSession.close();
        }
    }
}
