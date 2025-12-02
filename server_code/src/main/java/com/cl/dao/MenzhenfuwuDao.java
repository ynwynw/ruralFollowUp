package com.cl.dao;

import com.cl.entity.MenzhenfuwuEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.MenzhenfuwuView;


/**
 * 门诊服务
 * 
 * @author 
 * @email 
 * @date 2025-04-27 12:56:24
 */
public interface MenzhenfuwuDao extends BaseMapper<MenzhenfuwuEntity> {
	
	List<MenzhenfuwuView> selectListView(@Param("ew") Wrapper<MenzhenfuwuEntity> wrapper);

	List<MenzhenfuwuView> selectListView(Pagination page,@Param("ew") Wrapper<MenzhenfuwuEntity> wrapper);
	
	MenzhenfuwuView selectView(@Param("ew") Wrapper<MenzhenfuwuEntity> wrapper);


}
