package org.example.mapper;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Options;
import org.example.entity.Monster;

import java.util.List;

//使用注解方式配置
public interface MonsterAnnotation {

    @Insert("INSERT INTO `monster` " +
            "(`age`, `birthday`, `email`, `gender`, `name`, `salary`) " +
            "VALUES (#{age}, #{birthday}, #{email}, #{gender}, #{name}, #{salary})")
    @Options(useGeneratedKeys = true, keyProperty = "id", keyColumn = "id")
    public void addMonster(Monster monster);

    public void deleteMonster(Integer id);

    public void updateMonster(Monster monster);

    public Monster getMonsterById(Integer id);

    public List<Monster> findAllMonster();

}
