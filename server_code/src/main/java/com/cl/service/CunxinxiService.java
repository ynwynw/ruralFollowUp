package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.CunxinxiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.CunxinxiView;


/**
 * 村信息
 *
 * @author 
 * @email 
 * @date 2025-04-27 12:56:24
 */
public interface CunxinxiService extends IService<CunxinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<CunxinxiView> selectListView(Wrapper<CunxinxiEntity> wrapper);
   	
   	CunxinxiView selectView(@Param("ew") Wrapper<CunxinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<CunxinxiEntity> wrapper);
   	
   
}

