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


import com.cl.dao.SuifangfanganDao;
import com.cl.entity.SuifangfanganEntity;
import com.cl.service.SuifangfanganService;
import com.cl.entity.view.SuifangfanganView;

@Service("suifangfanganService")
public class SuifangfanganServiceImpl extends ServiceImpl<SuifangfanganDao, SuifangfanganEntity> implements SuifangfanganService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<SuifangfanganEntity> page = this.selectPage(
                new Query<SuifangfanganEntity>(params).getPage(),
                new EntityWrapper<SuifangfanganEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<SuifangfanganEntity> wrapper) {
		  Page<SuifangfanganView> page =new Query<SuifangfanganView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<SuifangfanganView> selectListView(Wrapper<SuifangfanganEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public SuifangfanganView selectView(Wrapper<SuifangfanganEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
