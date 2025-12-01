package mapper;


import entity.Monster;

import java.util.List;

public interface MonsterMapper {
    public Monster getMonsterById (Integer id);
    public List<Monster> findAllMonster();
}
