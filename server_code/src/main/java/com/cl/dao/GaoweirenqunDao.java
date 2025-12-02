package com.cl.dao;

import com.cl.entity.GaoweirenqunEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.GaoweirenqunView;


/**
 * 高危人群
 * 
 * @author 
 * @email 
 * @date 2025-04-27 12:56:24
 */
public interface GaoweirenqunDao extends BaseMapper<GaoweirenqunEntity> {
	
	List<GaoweirenqunView> selectListView(@Param("ew") Wrapper<GaoweirenqunEntity> wrapper);

	List<GaoweirenqunView> selectListView(Pagination page,@Param("ew") Wrapper<GaoweirenqunEntity> wrapper);
	
	GaoweirenqunView selectView(@Param("ew") Wrapper<GaoweirenqunEntity> wrapper);


}
