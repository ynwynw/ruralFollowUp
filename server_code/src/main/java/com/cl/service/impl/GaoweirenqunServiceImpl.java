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


import com.cl.dao.GaoweirenqunDao;
import com.cl.entity.GaoweirenqunEntity;
import com.cl.service.GaoweirenqunService;
import com.cl.entity.view.GaoweirenqunView;

@Service("gaoweirenqunService")
public class GaoweirenqunServiceImpl extends ServiceImpl<GaoweirenqunDao, GaoweirenqunEntity> implements GaoweirenqunService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<GaoweirenqunEntity> page = this.selectPage(
                new Query<GaoweirenqunEntity>(params).getPage(),
                new EntityWrapper<GaoweirenqunEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<GaoweirenqunEntity> wrapper) {
		  Page<GaoweirenqunView> page =new Query<GaoweirenqunView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<GaoweirenqunView> selectListView(Wrapper<GaoweirenqunEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public GaoweirenqunView selectView(Wrapper<GaoweirenqunEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
