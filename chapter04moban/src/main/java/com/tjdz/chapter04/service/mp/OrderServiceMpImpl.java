package com.tjdz.chapter04.service.mp;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.tjdz.chapter04.entity.House;
import com.tjdz.chapter04.entity.Order;
import com.tjdz.chapter04.entity.User;
import com.tjdz.chapter04.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class OrderServiceMpImpl implements OrderService {

    @Autowired
    private OrderMapper orderMapper;
    @Autowired
    private HouseMapper houseMapper;
    @Autowired
    private UserMapper userMapper;

    private void fillRefs(Order o) {
        House h = houseMapper.selectById(o.getHouseId());
        if (h != null) {
            o.setHouseTitle(h.getTitle());
            o.setHouseNo(h.getHouseNo());
        }
        User t = userMapper.selectById(o.getTenantId());
        if (t != null) o.setTenantName(t.getRealName());
        User l = userMapper.selectById(o.getLandlordId());
        if (l != null) o.setLandlordName(l.getRealName());
    }

    @Override
    public List<Order> listAll() {
        List<Order> orders = orderMapper.selectList(null);
        for (Order o : orders) fillRefs(o);
        return orders;
    }

    @Override
    public Order getById(Integer id) {
        Order o = orderMapper.selectById(id);
        if (o != null) fillRefs(o);
        return o;
    }

    @Override
    public void add(Order order) {
        orderMapper.insert(order);
    }

    @Override
    public void update(Order order) {
        orderMapper.updateById(order);
    }

    @Override
    public void delete(Integer id) {
        orderMapper.deleteById(id);
    }

    @Override
    public List<Order> search(String keyword) {
        QueryWrapper<Order> w = new QueryWrapper<>();
        w.like("order_no", keyword);
        List<Order> orders = orderMapper.selectList(w);
        for (Order o : orders) fillRefs(o);
        return orders;
    }

    @Override
    public long countByStatus(String status) {
        QueryWrapper<Order> w = new QueryWrapper<>();
        w.eq("status", status);
        return orderMapper.selectCount(w);
    }

    @Override
    public BigDecimal sumActiveRent() {
        QueryWrapper<Order> w = new QueryWrapper<>();
        w.eq("status", "进行中");
        List<Order> orders = orderMapper.selectList(w);
        BigDecimal sum = BigDecimal.ZERO;
        for (Order o : orders) {
            if (o.getRentPrice() != null) sum = sum.add(o.getRentPrice());
        }
        return sum;
    }
}
