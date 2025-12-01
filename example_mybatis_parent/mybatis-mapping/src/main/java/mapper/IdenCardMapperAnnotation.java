package mapper;

import entity.IdenCard;
import org.apache.ibatis.annotations.Select;

public interface IdenCardMapperAnnotation {

    @Select("select * from idencard where id = #{id}")
    public IdenCard getIdenCardById(Integer id);


}
