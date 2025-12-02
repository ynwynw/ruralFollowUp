package com.cl.dao;

import com.cl.entity.CunxinxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.CunxinxiView;


/**
 * 村信息
 * 
 * @author 
 * @email 
 * @date 2025-04-27 12:56:24
 */
public interface CunxinxiDao extends BaseMapper<CunxinxiEntity> {
	
	List<CunxinxiView> selectListView(@Param("ew") Wrapper<CunxinxiEntity> wrapper);

	List<CunxinxiView> selectListView(Pagination page,@Param("ew") Wrapper<CunxinxiEntity> wrapper);
	
	CunxinxiView selectView(@Param("ew") Wrapper<CunxinxiEntity> wrapper);


}
