package com.cl.dao;

import com.cl.entity.TijianshujuEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.TijianshujuView;


/**
 * 体检数据
 * 
 * @author 
 * @email 
 * @date 2025-04-27 12:56:25
 */
public interface TijianshujuDao extends BaseMapper<TijianshujuEntity> {
	
	List<TijianshujuView> selectListView(@Param("ew") Wrapper<TijianshujuEntity> wrapper);

	List<TijianshujuView> selectListView(Pagination page,@Param("ew") Wrapper<TijianshujuEntity> wrapper);
	
	TijianshujuView selectView(@Param("ew") Wrapper<TijianshujuEntity> wrapper);


}
