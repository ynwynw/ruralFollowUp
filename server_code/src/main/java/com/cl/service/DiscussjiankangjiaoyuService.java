package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.DiscussjiankangjiaoyuEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.DiscussjiankangjiaoyuView;


/**
 * 健康教育评论表
 *
 * @author 
 * @email 
 * @date 2025-04-27 12:56:25
 */
public interface DiscussjiankangjiaoyuService extends IService<DiscussjiankangjiaoyuEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscussjiankangjiaoyuView> selectListView(Wrapper<DiscussjiankangjiaoyuEntity> wrapper);
   	
   	DiscussjiankangjiaoyuView selectView(@Param("ew") Wrapper<DiscussjiankangjiaoyuEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DiscussjiankangjiaoyuEntity> wrapper);
   	
   
}

