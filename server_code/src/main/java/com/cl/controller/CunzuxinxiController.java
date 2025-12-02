package com.cl.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;

import com.cl.utils.ValidatorUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.cl.annotation.IgnoreAuth;
import com.cl.annotation.SysLog;

import com.cl.entity.CunzuxinxiEntity;
import com.cl.entity.view.CunzuxinxiView;

import com.cl.service.CunzuxinxiService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 村组信息
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-27 12:56:24
 */
@RestController
@RequestMapping("/cunzuxinxi")
public class CunzuxinxiController {
    @Autowired
    private CunzuxinxiService cunzuxinxiService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,CunzuxinxiEntity cunzuxinxi,
                                                                                                                HttpServletRequest request){
                                    EntityWrapper<CunzuxinxiEntity> ew = new EntityWrapper<CunzuxinxiEntity>();
                                                                                                                                                                    
        
        
        PageUtils page = cunzuxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, cunzuxinxi), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,CunzuxinxiEntity cunzuxinxi,
		HttpServletRequest request){
        EntityWrapper<CunzuxinxiEntity> ew = new EntityWrapper<CunzuxinxiEntity>();

		PageUtils page = cunzuxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, cunzuxinxi), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( CunzuxinxiEntity cunzuxinxi){
       	EntityWrapper<CunzuxinxiEntity> ew = new EntityWrapper<CunzuxinxiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( cunzuxinxi, "cunzuxinxi")); 
        return R.ok().put("data", cunzuxinxiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(CunzuxinxiEntity cunzuxinxi){
        EntityWrapper< CunzuxinxiEntity> ew = new EntityWrapper< CunzuxinxiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( cunzuxinxi, "cunzuxinxi")); 
		CunzuxinxiView cunzuxinxiView =  cunzuxinxiService.selectView(ew);
		return R.ok("查询村组信息成功").put("data", cunzuxinxiView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        CunzuxinxiEntity cunzuxinxi = cunzuxinxiService.selectById(id);
		cunzuxinxi = cunzuxinxiService.selectView(new EntityWrapper<CunzuxinxiEntity>().eq("id", id));
        return R.ok().put("data", cunzuxinxi);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        CunzuxinxiEntity cunzuxinxi = cunzuxinxiService.selectById(id);
		cunzuxinxi = cunzuxinxiService.selectView(new EntityWrapper<CunzuxinxiEntity>().eq("id", id));
        return R.ok().put("data", cunzuxinxi);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增村组信息")
    public R save(@RequestBody CunzuxinxiEntity cunzuxinxi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(cunzuxinxi);
        cunzuxinxiService.insert(cunzuxinxi);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @SysLog("新增村组信息")
    @RequestMapping("/add")
    public R add(@RequestBody CunzuxinxiEntity cunzuxinxi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(cunzuxinxi);
        cunzuxinxiService.insert(cunzuxinxi);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改村组信息")
    public R update(@RequestBody CunzuxinxiEntity cunzuxinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(cunzuxinxi);
        cunzuxinxiService.updateById(cunzuxinxi);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除村组信息")
    public R delete(@RequestBody Long[] ids){
        cunzuxinxiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
