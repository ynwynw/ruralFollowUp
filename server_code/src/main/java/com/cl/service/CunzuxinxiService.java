package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.CunzuxinxiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.CunzuxinxiView;


/**
 * 村组信息
 *
 * @author 
 * @email 
 * @date 2025-04-27 12:56:24
 */
public interface CunzuxinxiService extends IService<CunzuxinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<CunzuxinxiView> selectListView(Wrapper<CunzuxinxiEntity> wrapper);
   	
   	CunzuxinxiView selectView(@Param("ew") Wrapper<CunzuxinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<CunzuxinxiEntity> wrapper);
   	
   
}

