package com.cl.dao;

import com.cl.entity.SuifangpingjiaEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.SuifangpingjiaView;


/**
 * 随访评价
 * 
 * @author 
 * @email 
 * @date 2025-04-27 12:56:25
 */
public interface SuifangpingjiaDao extends BaseMapper<SuifangpingjiaEntity> {
	
	List<SuifangpingjiaView> selectListView(@Param("ew") Wrapper<SuifangpingjiaEntity> wrapper);

	List<SuifangpingjiaView> selectListView(Pagination page,@Param("ew") Wrapper<SuifangpingjiaEntity> wrapper);
	
	SuifangpingjiaView selectView(@Param("ew") Wrapper<SuifangpingjiaEntity> wrapper);


    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<SuifangpingjiaEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<SuifangpingjiaEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<SuifangpingjiaEntity> wrapper);



}
