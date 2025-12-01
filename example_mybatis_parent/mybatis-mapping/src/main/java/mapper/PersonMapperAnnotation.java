package mapper;

import entity.Person;
import org.apache.ibatis.annotations.One;
import org.apache.ibatis.annotations.Result;
import org.apache.ibatis.annotations.Results;
import org.apache.ibatis.annotations.Select;

public interface PersonMapperAnnotation {

    @Select("select id as example_id, name, card_id from person where person.id = #{id}")
    @Results({
            @Result(id = true, property = "id", column = "example_id"),
            @Result(property = "name", column = "name"),
            @Result(property = "card", column = "card_id", one = @One(select = "mapper.IdenCardMapper.getIdenCardById"))
    })
    Person getPersonById(Integer id);
}
