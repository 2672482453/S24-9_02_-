package com.tjdz.chapter04.service.mp;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tjdz.chapter04.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
}
