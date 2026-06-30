package com.tjdz.chapter04.service;

import com.tjdz.chapter04.entity.Viewing;

import java.util.List;

public interface ViewingService {
    List<Viewing> listAll();
    Viewing getById(Integer id);
    void add(Viewing viewing);
    void update(Viewing viewing);
    void updateStatus(Integer id, String status);
    void delete(Integer id);
    long countByStatus(String status);
}
