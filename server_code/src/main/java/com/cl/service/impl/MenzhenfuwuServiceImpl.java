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


import com.cl.dao.MenzhenfuwuDao;
import com.cl.entity.MenzhenfuwuEntity;
import com.cl.service.MenzhenfuwuService;
import com.cl.entity.view.MenzhenfuwuView;

@Service("menzhenfuwuService")
public class MenzhenfuwuServiceImpl extends ServiceImpl<MenzhenfuwuDao, MenzhenfuwuEntity> implements MenzhenfuwuService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<MenzhenfuwuEntity> page = this.selectPage(
                new Query<MenzhenfuwuEntity>(params).getPage(),
                new EntityWrapper<MenzhenfuwuEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<MenzhenfuwuEntity> wrapper) {
		  Page<MenzhenfuwuView> page =new Query<MenzhenfuwuView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<MenzhenfuwuView> selectListView(Wrapper<MenzhenfuwuEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public MenzhenfuwuView selectView(Wrapper<MenzhenfuwuEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
