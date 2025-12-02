package com.cl.dao;

import com.cl.entity.SuifangjiluEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.SuifangjiluView;


/**
 * 随访记录
 * 
 * @author 
 * @email 
 * @date 2025-04-27 12:56:24
 */
public interface SuifangjiluDao extends BaseMapper<SuifangjiluEntity> {
	
	List<SuifangjiluView> selectListView(@Param("ew") Wrapper<SuifangjiluEntity> wrapper);

	List<SuifangjiluView> selectListView(Pagination page,@Param("ew") Wrapper<SuifangjiluEntity> wrapper);
	
	SuifangjiluView selectView(@Param("ew") Wrapper<SuifangjiluEntity> wrapper);


    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<SuifangjiluEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<SuifangjiluEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<SuifangjiluEntity> wrapper);



}
