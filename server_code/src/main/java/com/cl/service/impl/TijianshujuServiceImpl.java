package com.cl.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.cl.utils.PageUtils;
import com.cl.utils.Query;


import com.cl.dao.TijianshujuDao;
import com.cl.entity.TijianshujuEntity;
import com.cl.service.TijianshujuService;
import com.cl.entity.view.TijianshujuView;

@Service("tijianshujuService")
public class TijianshujuServiceImpl extends ServiceImpl<TijianshujuDao, TijianshujuEntity> implements TijianshujuService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<TijianshujuEntity> page = this.selectPage(
                new Query<TijianshujuEntity>(params).getPage(),
                new EntityWrapper<TijianshujuEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<TijianshujuEntity> wrapper) {
		  Page<TijianshujuView> page =new Query<TijianshujuView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<TijianshujuView> selectListView(Wrapper<TijianshujuEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public TijianshujuView selectView(Wrapper<TijianshujuEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
