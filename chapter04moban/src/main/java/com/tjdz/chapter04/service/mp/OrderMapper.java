package com.tjdz.chapter04.service.mp;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tjdz.chapter04.entity.Order;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface OrderMapper extends BaseMapper<Order> {
}
