package com.tjdz.chapter04.service;

import com.tjdz.chapter04.entity.House;

import java.util.List;

public interface HouseService {
    List<House> listAll();
    List<House> search(String keyword);
    House getById(Integer id);
    void add(House house);
    void update(House house);
    void delete(Integer id);
    long countByStatus(String status);
    long countTotal();
}
