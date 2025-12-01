package org.example.mapper;

import org.example.entity.Monster;

import java.util.List;

public interface MonsterMapper {
    public void addMonster(Monster monster);
    public void deleteMonster(Integer id);
    public void updateMonster(Monster monster);
    public Monster getMonsterById (Integer id);
    public List<Monster> findAllMonster();
}
