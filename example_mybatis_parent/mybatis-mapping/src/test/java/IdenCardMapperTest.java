import entity.IdenCard;
import mapper.IdenCardMapper;
import org.apache.ibatis.session.SqlSession;
import org.junit.Before;
import org.junit.Test;
import util.MyBatisUtils;

public class IdenCardMapperTest {

    private SqlSession sqlSession;
    private IdenCardMapper idenCardMapper;

    @Before
    public void init() {
        sqlSession = MyBatisUtils.getSqlSession();
        idenCardMapper = sqlSession.getMapper(IdenCardMapper.class);
    }

    @Test
    public void getIdenCardById() {
        IdenCard idenCard = idenCardMapper.getIdenCardById(1);
        System.out.println(idenCard);

        if (sqlSession != null) {
            sqlSession.close();
        }
    }

    @Test
    public void getIdenCardById2() {
        IdenCard idenCard = idenCardMapper.getIdenCardById2(200);
        System.out.println(idenCard);

        if (sqlSession != null) {
            sqlSession.close();
        }
    }

}
