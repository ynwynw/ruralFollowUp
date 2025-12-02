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


import com.cl.dao.CunzuxinxiDao;
import com.cl.entity.CunzuxinxiEntity;
import com.cl.service.CunzuxinxiService;
import com.cl.entity.view.CunzuxinxiView;

@Service("cunzuxinxiService")
public class CunzuxinxiServiceImpl extends ServiceImpl<CunzuxinxiDao, CunzuxinxiEntity> implements CunzuxinxiService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<CunzuxinxiEntity> page = this.selectPage(
                new Query<CunzuxinxiEntity>(params).getPage(),
                new EntityWrapper<CunzuxinxiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<CunzuxinxiEntity> wrapper) {
		  Page<CunzuxinxiView> page =new Query<CunzuxinxiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<CunzuxinxiView> selectListView(Wrapper<CunzuxinxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public CunzuxinxiView selectView(Wrapper<CunzuxinxiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
