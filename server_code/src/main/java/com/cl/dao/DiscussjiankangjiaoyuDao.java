package com.cl.dao;

import com.cl.entity.DiscussjiankangjiaoyuEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.DiscussjiankangjiaoyuView;


/**
 * 健康教育评论表
 * 
 * @author 
 * @email 
 * @date 2025-04-27 12:56:25
 */
public interface DiscussjiankangjiaoyuDao extends BaseMapper<DiscussjiankangjiaoyuEntity> {
	
	List<DiscussjiankangjiaoyuView> selectListView(@Param("ew") Wrapper<DiscussjiankangjiaoyuEntity> wrapper);

	List<DiscussjiankangjiaoyuView> selectListView(Pagination page,@Param("ew") Wrapper<DiscussjiankangjiaoyuEntity> wrapper);
	
	DiscussjiankangjiaoyuView selectView(@Param("ew") Wrapper<DiscussjiankangjiaoyuEntity> wrapper);


}
