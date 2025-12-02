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


import com.cl.dao.SuifangjiluDao;
import com.cl.entity.SuifangjiluEntity;
import com.cl.service.SuifangjiluService;
import com.cl.entity.view.SuifangjiluView;

@Service("suifangjiluService")
public class SuifangjiluServiceImpl extends ServiceImpl<SuifangjiluDao, SuifangjiluEntity> implements SuifangjiluService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<SuifangjiluEntity> page = this.selectPage(
                new Query<SuifangjiluEntity>(params).getPage(),
                new EntityWrapper<SuifangjiluEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<SuifangjiluEntity> wrapper) {
		  Page<SuifangjiluView> page =new Query<SuifangjiluView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<SuifangjiluView> selectListView(Wrapper<SuifangjiluEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public SuifangjiluView selectView(Wrapper<SuifangjiluEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<SuifangjiluEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<SuifangjiluEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<SuifangjiluEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
