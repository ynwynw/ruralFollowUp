package com.cl.dao;

import com.cl.entity.JiankangjiaoyuEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.JiankangjiaoyuView;


/**
 * 健康教育
 * 
 * @author 
 * @email 
 * @date 2025-04-27 12:56:25
 */
public interface JiankangjiaoyuDao extends BaseMapper<JiankangjiaoyuEntity> {
	
	List<JiankangjiaoyuView> selectListView(@Param("ew") Wrapper<JiankangjiaoyuEntity> wrapper);

	List<JiankangjiaoyuView> selectListView(Pagination page,@Param("ew") Wrapper<JiankangjiaoyuEntity> wrapper);
	
	JiankangjiaoyuView selectView(@Param("ew") Wrapper<JiankangjiaoyuEntity> wrapper);


}
