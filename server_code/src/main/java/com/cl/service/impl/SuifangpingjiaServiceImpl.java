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


import com.cl.dao.SuifangpingjiaDao;
import com.cl.entity.SuifangpingjiaEntity;
import com.cl.service.SuifangpingjiaService;
import com.cl.entity.view.SuifangpingjiaView;

@Service("suifangpingjiaService")
public class SuifangpingjiaServiceImpl extends ServiceImpl<SuifangpingjiaDao, SuifangpingjiaEntity> implements SuifangpingjiaService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<SuifangpingjiaEntity> page = this.selectPage(
                new Query<SuifangpingjiaEntity>(params).getPage(),
                new EntityWrapper<SuifangpingjiaEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<SuifangpingjiaEntity> wrapper) {
		  Page<SuifangpingjiaView> page =new Query<SuifangpingjiaView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<SuifangpingjiaView> selectListView(Wrapper<SuifangpingjiaEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public SuifangpingjiaView selectView(Wrapper<SuifangpingjiaEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<SuifangpingjiaEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<SuifangpingjiaEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<SuifangpingjiaEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
