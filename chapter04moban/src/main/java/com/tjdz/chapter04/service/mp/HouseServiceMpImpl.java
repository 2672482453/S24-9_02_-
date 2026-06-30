package com.tjdz.chapter04.service.mp;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.tjdz.chapter04.entity.House;
import com.tjdz.chapter04.entity.User;
import com.tjdz.chapter04.service.HouseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HouseServiceMpImpl implements HouseService {

    @Autowired
    private HouseMapper houseMapper;
    @Autowired
    private UserMapper userMapper;

    @Override
    public List<House> listAll() {
        List<House> houses = houseMapper.selectList(null);
        for (House h : houses) {
            User u = userMapper.selectById(h.getLandlordId());
            if (u != null) h.setLandlordName(u.getRealName());
        }
        return houses;
    }

    @Override
    public List<House> search(String keyword) {
        QueryWrapper<House> w = new QueryWrapper<>();
        w.like("title", keyword).or().like("house_no", keyword)
         .or().like("city", keyword).or().like("district", keyword)
         .or().like("address", keyword);
        List<House> houses = houseMapper.selectList(w);
        for (House h : houses) {
            User u = userMapper.selectById(h.getLandlordId());
            if (u != null) h.setLandlordName(u.getRealName());
        }
        return houses;
    }

    @Override
    public House getById(Integer id) {
        return houseMapper.selectById(id);
    }

    @Override
    public void add(House house) {
        houseMapper.insert(house);
    }

    @Override
    public void update(House house) {
        houseMapper.updateById(house);
    }

    @Override
    public void delete(Integer id) {
        houseMapper.deleteById(id);
    }

    @Override
    public long countByStatus(String status) {
        QueryWrapper<House> w = new QueryWrapper<>();
        w.eq("status", status);
        return houseMapper.selectCount(w);
    }

    @Override
    public long countTotal() {
        return houseMapper.selectCount(null);
    }
}
