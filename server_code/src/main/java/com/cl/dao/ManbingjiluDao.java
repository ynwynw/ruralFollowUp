package com.cl.dao;

import com.cl.entity.ManbingjiluEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ManbingjiluView;


/**
 * 慢病记录
 * 
 * @author 
 * @email 
 * @date 2025-04-27 12:56:24
 */
public interface ManbingjiluDao extends BaseMapper<ManbingjiluEntity> {
	
	List<ManbingjiluView> selectListView(@Param("ew") Wrapper<ManbingjiluEntity> wrapper);

	List<ManbingjiluView> selectListView(Pagination page,@Param("ew") Wrapper<ManbingjiluEntity> wrapper);
	
	ManbingjiluView selectView(@Param("ew") Wrapper<ManbingjiluEntity> wrapper);


    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<ManbingjiluEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<ManbingjiluEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<ManbingjiluEntity> wrapper);



}
