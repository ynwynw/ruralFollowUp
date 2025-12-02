package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.ManbingjiluEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ManbingjiluView;


/**
 * 慢病记录
 *
 * @author 
 * @email 
 * @date 2025-04-27 12:56:24
 */
public interface ManbingjiluService extends IService<ManbingjiluEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ManbingjiluView> selectListView(Wrapper<ManbingjiluEntity> wrapper);
   	
   	ManbingjiluView selectView(@Param("ew") Wrapper<ManbingjiluEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ManbingjiluEntity> wrapper);
   	
   
    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<ManbingjiluEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<ManbingjiluEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<ManbingjiluEntity> wrapper);



}

