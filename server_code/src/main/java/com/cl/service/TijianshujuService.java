package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.TijianshujuEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.TijianshujuView;


/**
 * 体检数据
 *
 * @author 
 * @email 
 * @date 2025-04-27 12:56:25
 */
public interface TijianshujuService extends IService<TijianshujuEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<TijianshujuView> selectListView(Wrapper<TijianshujuEntity> wrapper);
   	
   	TijianshujuView selectView(@Param("ew") Wrapper<TijianshujuEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<TijianshujuEntity> wrapper);
   	
   
}

