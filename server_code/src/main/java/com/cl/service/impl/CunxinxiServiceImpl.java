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


import com.cl.dao.CunxinxiDao;
import com.cl.entity.CunxinxiEntity;
import com.cl.service.CunxinxiService;
import com.cl.entity.view.CunxinxiView;

@Service("cunxinxiService")
public class CunxinxiServiceImpl extends ServiceImpl<CunxinxiDao, CunxinxiEntity> implements CunxinxiService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<CunxinxiEntity> page = this.selectPage(
                new Query<CunxinxiEntity>(params).getPage(),
                new EntityWrapper<CunxinxiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<CunxinxiEntity> wrapper) {
		  Page<CunxinxiView> page =new Query<CunxinxiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<CunxinxiView> selectListView(Wrapper<CunxinxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public CunxinxiView selectView(Wrapper<CunxinxiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
