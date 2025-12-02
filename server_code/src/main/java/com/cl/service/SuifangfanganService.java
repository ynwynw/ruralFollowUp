package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.SuifangfanganEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.SuifangfanganView;


/**
 * 随访方案
 *
 * @author 
 * @email 
 * @date 2025-04-27 12:56:24
 */
public interface SuifangfanganService extends IService<SuifangfanganEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<SuifangfanganView> selectListView(Wrapper<SuifangfanganEntity> wrapper);
   	
   	SuifangfanganView selectView(@Param("ew") Wrapper<SuifangfanganEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<SuifangfanganEntity> wrapper);
   	
   
}

