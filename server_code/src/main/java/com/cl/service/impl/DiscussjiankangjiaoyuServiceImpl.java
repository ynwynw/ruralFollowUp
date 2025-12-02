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


import com.cl.dao.DiscussjiankangjiaoyuDao;
import com.cl.entity.DiscussjiankangjiaoyuEntity;
import com.cl.service.DiscussjiankangjiaoyuService;
import com.cl.entity.view.DiscussjiankangjiaoyuView;

@Service("discussjiankangjiaoyuService")
public class DiscussjiankangjiaoyuServiceImpl extends ServiceImpl<DiscussjiankangjiaoyuDao, DiscussjiankangjiaoyuEntity> implements DiscussjiankangjiaoyuService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscussjiankangjiaoyuEntity> page = this.selectPage(
                new Query<DiscussjiankangjiaoyuEntity>(params).getPage(),
                new EntityWrapper<DiscussjiankangjiaoyuEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DiscussjiankangjiaoyuEntity> wrapper) {
		  Page<DiscussjiankangjiaoyuView> page =new Query<DiscussjiankangjiaoyuView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<DiscussjiankangjiaoyuView> selectListView(Wrapper<DiscussjiankangjiaoyuEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscussjiankangjiaoyuView selectView(Wrapper<DiscussjiankangjiaoyuEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
