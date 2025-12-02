package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.JiankangjiaoyuEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.JiankangjiaoyuView;


/**
 * 健康教育
 *
 * @author 
 * @email 
 * @date 2025-04-27 12:56:25
 */
public interface JiankangjiaoyuService extends IService<JiankangjiaoyuEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<JiankangjiaoyuView> selectListView(Wrapper<JiankangjiaoyuEntity> wrapper);
   	
   	JiankangjiaoyuView selectView(@Param("ew") Wrapper<JiankangjiaoyuEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<JiankangjiaoyuEntity> wrapper);
   	
   
}

