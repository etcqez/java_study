import entity.IdenCard;
import mapper.IdenCardMapperAnnotation;
import org.apache.ibatis.session.SqlSession;
import org.junit.Before;
import org.junit.Test;
import util.MyBatisUtils;

public class IdenCardMapperAnnotationTest {

    SqlSession sqlSession;
    IdenCardMapperAnnotation idenCardMapperAnnotation;

    @Before
    public void init() {
        sqlSession = MyBatisUtils.getSqlSession();
        idenCardMapperAnnotation = sqlSession.getMapper(IdenCardMapperAnnotation.class);
    }

    @Test
    public void getIdenCardById() {
        IdenCard idenCard = idenCardMapperAnnotation.getIdenCardById(1);
        System.out.println("idenCard = " + idenCard);

        if (sqlSession != null) {
            sqlSession.close();
        }
    }
}
