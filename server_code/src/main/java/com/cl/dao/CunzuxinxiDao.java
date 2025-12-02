package com.cl.dao;

import com.cl.entity.CunzuxinxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.CunzuxinxiView;


/**
 * 村组信息
 * 
 * @author 
 * @email 
 * @date 2025-04-27 12:56:24
 */
public interface CunzuxinxiDao extends BaseMapper<CunzuxinxiEntity> {
	
	List<CunzuxinxiView> selectListView(@Param("ew") Wrapper<CunzuxinxiEntity> wrapper);

	List<CunzuxinxiView> selectListView(Pagination page,@Param("ew") Wrapper<CunzuxinxiEntity> wrapper);
	
	CunzuxinxiView selectView(@Param("ew") Wrapper<CunzuxinxiEntity> wrapper);


}
