package com.tjdz.chapter04.service.mp;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.tjdz.chapter04.entity.User;
import com.tjdz.chapter04.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceMpImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public List<User> listByRole(String role) {
        QueryWrapper<User> w = new QueryWrapper<>();
        w.eq("role", role);
        return userMapper.selectList(w);
    }

    @Override
    public User getById(Integer id) {
        return userMapper.selectById(id);
    }

    @Override
    public User login(String username, String password) {
        QueryWrapper<User> w = new QueryWrapper<>();
        w.eq("username", username).eq("password", password);
        return userMapper.selectOne(w);
    }

    @Override
    public List<User> search(String keyword) {
        QueryWrapper<User> w = new QueryWrapper<>();
        w.like("real_name", keyword).or().like("phone", keyword)
         .or().like("username", keyword);
        return userMapper.selectList(w);
    }
}
