package com.tjdz.chapter04.service.mp;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.tjdz.chapter04.entity.House;
import com.tjdz.chapter04.entity.User;
import com.tjdz.chapter04.entity.Viewing;
import com.tjdz.chapter04.service.ViewingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ViewingServiceMpImpl implements ViewingService {

    @Autowired
    private ViewingMapper viewingMapper;
    @Autowired
    private HouseMapper houseMapper;
    @Autowired
    private UserMapper userMapper;

    private void fillRefs(Viewing v) {
        House h = houseMapper.selectById(v.getHouseId());
        if (h != null) v.setHouseTitle(h.getTitle());
        User t = userMapper.selectById(v.getTenantId());
        if (t != null) v.setTenantName(t.getRealName());
    }

    @Override
    public List<Viewing> listAll() {
        List<Viewing> list = viewingMapper.selectList(null);
        for (Viewing v : list) fillRefs(v);
        return list;
    }

    @Override
    public Viewing getById(Integer id) {
        Viewing v = viewingMapper.selectById(id);
        if (v != null) fillRefs(v);
        return v;
    }

    @Override
    public void add(Viewing viewing) {
        viewingMapper.insert(viewing);
    }

    @Override
    public void update(Viewing viewing) {
        viewingMapper.updateById(viewing);
    }

    @Override
    public void updateStatus(Integer id, String status) {
        Viewing v = viewingMapper.selectById(id);
        if (v != null) {
            v.setStatus(status);
            viewingMapper.updateById(v);
        }
    }

    @Override
    public void delete(Integer id) {
        viewingMapper.deleteById(id);
    }

    @Override
    public long countByStatus(String status) {
        QueryWrapper<Viewing> w = new QueryWrapper<>();
        w.eq("status", status);
        return viewingMapper.selectCount(w);
    }
}
