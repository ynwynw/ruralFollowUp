package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.MenzhenfuwuEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.MenzhenfuwuView;


/**
 * 门诊服务
 *
 * @author 
 * @email 
 * @date 2025-04-27 12:56:24
 */
public interface MenzhenfuwuService extends IService<MenzhenfuwuEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<MenzhenfuwuView> selectListView(Wrapper<MenzhenfuwuEntity> wrapper);
   	
   	MenzhenfuwuView selectView(@Param("ew") Wrapper<MenzhenfuwuEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<MenzhenfuwuEntity> wrapper);
   	
   
}

