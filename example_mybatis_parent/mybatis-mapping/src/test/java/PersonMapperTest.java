import entity.Person;
import mapper.PersonMapper;
import org.apache.ibatis.session.SqlSession;
import org.junit.Before;
import org.junit.Test;
import util.MyBatisUtils;

public class PersonMapperTest {

    private SqlSession sqlSession;
    private PersonMapper personMapper;

    @Before
    public void init() {
        sqlSession = MyBatisUtils.getSqlSession();
        personMapper = sqlSession.getMapper(PersonMapper.class);
    }

    @Test
    public void getPersonById() {
        Person person = personMapper.getPersonById(1);
        System.out.println("person = " + person);

        if (sqlSession != null) {
            sqlSession.close();
        }
    }

    @Test
    public void getPersonById2() {
        Person person = personMapper.getPersonById2(1);
        System.out.println("person = " + person);

        if (sqlSession != null) {
            sqlSession.close();
        }
    }

}
