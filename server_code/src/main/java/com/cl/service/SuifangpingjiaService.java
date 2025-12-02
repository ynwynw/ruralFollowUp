package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.SuifangpingjiaEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.SuifangpingjiaView;


/**
 * 随访评价
 *
 * @author 
 * @email 
 * @date 2025-04-27 12:56:25
 */
public interface SuifangpingjiaService extends IService<SuifangpingjiaEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<SuifangpingjiaView> selectListView(Wrapper<SuifangpingjiaEntity> wrapper);
   	
   	SuifangpingjiaView selectView(@Param("ew") Wrapper<SuifangpingjiaEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<SuifangpingjiaEntity> wrapper);
   	
   
    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<SuifangpingjiaEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<SuifangpingjiaEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<SuifangpingjiaEntity> wrapper);



}

