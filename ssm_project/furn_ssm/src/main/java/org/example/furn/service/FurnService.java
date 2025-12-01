package org.example.furn.service;

import org.example.furn.bean.Furn;

import java.util.List;

public interface FurnService {

    void save(Furn furn);
    List<Furn> findAll();
    void update(Furn furn);
    Furn findById(Integer id);
    void del(Integer id);
    List<Furn> findByCondition(String name);
}
