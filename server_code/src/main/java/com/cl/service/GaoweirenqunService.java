package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.GaoweirenqunEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.GaoweirenqunView;


/**
 * 高危人群
 *
 * @author 
 * @email 
 * @date 2025-04-27 12:56:24
 */
public interface GaoweirenqunService extends IService<GaoweirenqunEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<GaoweirenqunView> selectListView(Wrapper<GaoweirenqunEntity> wrapper);
   	
   	GaoweirenqunView selectView(@Param("ew") Wrapper<GaoweirenqunEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<GaoweirenqunEntity> wrapper);
   	
   
}

