package mapper;


import entity.Monster;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

public interface MonsterMapper {

    public List<Monster> findMonsterByAge(@Param(value = "age") Integer age);
    List<Monster> findMonsterByIdAndName(Monster monster);
    List<Monster> findMonsterByAgeOrName_choose(Map<String, Object> map);
    List<Monster> findMonsterById_forEach(Map<String, Object> map);
    List<Monster> findMonsterByName_Trim(Map<String, Object> map);
    void updateMonster_set(Map<String, Object> map);
}
