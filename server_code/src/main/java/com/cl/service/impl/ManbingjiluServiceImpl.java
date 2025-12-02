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


import com.cl.dao.ManbingjiluDao;
import com.cl.entity.ManbingjiluEntity;
import com.cl.service.ManbingjiluService;
import com.cl.entity.view.ManbingjiluView;

@Service("manbingjiluService")
public class ManbingjiluServiceImpl extends ServiceImpl<ManbingjiluDao, ManbingjiluEntity> implements ManbingjiluService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ManbingjiluEntity> page = this.selectPage(
                new Query<ManbingjiluEntity>(params).getPage(),
                new EntityWrapper<ManbingjiluEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ManbingjiluEntity> wrapper) {
		  Page<ManbingjiluView> page =new Query<ManbingjiluView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<ManbingjiluView> selectListView(Wrapper<ManbingjiluEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ManbingjiluView selectView(Wrapper<ManbingjiluEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<ManbingjiluEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<ManbingjiluEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<ManbingjiluEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
