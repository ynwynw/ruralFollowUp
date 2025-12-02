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


import com.cl.dao.JiankangjiaoyuDao;
import com.cl.entity.JiankangjiaoyuEntity;
import com.cl.service.JiankangjiaoyuService;
import com.cl.entity.view.JiankangjiaoyuView;

@Service("jiankangjiaoyuService")
public class JiankangjiaoyuServiceImpl extends ServiceImpl<JiankangjiaoyuDao, JiankangjiaoyuEntity> implements JiankangjiaoyuService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<JiankangjiaoyuEntity> page = this.selectPage(
                new Query<JiankangjiaoyuEntity>(params).getPage(),
                new EntityWrapper<JiankangjiaoyuEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<JiankangjiaoyuEntity> wrapper) {
		  Page<JiankangjiaoyuView> page =new Query<JiankangjiaoyuView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<JiankangjiaoyuView> selectListView(Wrapper<JiankangjiaoyuEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public JiankangjiaoyuView selectView(Wrapper<JiankangjiaoyuEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
