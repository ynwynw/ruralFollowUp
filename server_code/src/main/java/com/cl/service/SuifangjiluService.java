package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.SuifangjiluEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.SuifangjiluView;


/**
 * 随访记录
 *
 * @author 
 * @email 
 * @date 2025-04-27 12:56:24
 */
public interface SuifangjiluService extends IService<SuifangjiluEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<SuifangjiluView> selectListView(Wrapper<SuifangjiluEntity> wrapper);
   	
   	SuifangjiluView selectView(@Param("ew") Wrapper<SuifangjiluEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<SuifangjiluEntity> wrapper);
   	
   
    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<SuifangjiluEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<SuifangjiluEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<SuifangjiluEntity> wrapper);



}

