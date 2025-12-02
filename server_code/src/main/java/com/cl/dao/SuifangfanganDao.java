package com.cl.dao;

import com.cl.entity.SuifangfanganEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.SuifangfanganView;


/**
 * 随访方案
 * 
 * @author 
 * @email 
 * @date 2025-04-27 12:56:24
 */
public interface SuifangfanganDao extends BaseMapper<SuifangfanganEntity> {
	
	List<SuifangfanganView> selectListView(@Param("ew") Wrapper<SuifangfanganEntity> wrapper);

	List<SuifangfanganView> selectListView(Pagination page,@Param("ew") Wrapper<SuifangfanganEntity> wrapper);
	
	SuifangfanganView selectView(@Param("ew") Wrapper<SuifangfanganEntity> wrapper);


}
