package mapper;

import entity.Pet;
import org.apache.ibatis.annotations.*;

import java.util.List;

public interface PetMapperAnnotation {

    // id = "PetResultMap" 就是给Results取一个名字，为了复用
    @Select(value = "select *  From  mybatis_pet where user_id = #{userId}")
    @Results(id = "PetResultMap", value = {
            @Result(id = true, property = "id", column = "id"),
            @Result(property = "nickname", column = "nickname"),
            @Result(property = "user", column = "user_id", one = @One(select = "mapper.UserMapperAnnotation.getUserById"))
    })
    List<Pet> getPetByUserId(Integer userId);

    @Select("select *  From  mybatis_pet where id=#{id}")
    @ResultMap("PetResultMap")
    Pet getPetById(Integer id);
}
