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

import com.cl.entity.CunxinxiEntity;
import com.cl.entity.view.CunxinxiView;

import com.cl.service.CunxinxiService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 村信息
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-27 12:56:24
 */
@RestController
@RequestMapping("/cunxinxi")
public class CunxinxiController {
    @Autowired
    private CunxinxiService cunxinxiService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,CunxinxiEntity cunxinxi,
                                                                                            HttpServletRequest request){
                                    EntityWrapper<CunxinxiEntity> ew = new EntityWrapper<CunxinxiEntity>();
                                                                                                                                        
        
        
        PageUtils page = cunxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, cunxinxi), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,CunxinxiEntity cunxinxi,
		HttpServletRequest request){
        EntityWrapper<CunxinxiEntity> ew = new EntityWrapper<CunxinxiEntity>();

		PageUtils page = cunxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, cunxinxi), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( CunxinxiEntity cunxinxi){
       	EntityWrapper<CunxinxiEntity> ew = new EntityWrapper<CunxinxiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( cunxinxi, "cunxinxi")); 
        return R.ok().put("data", cunxinxiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(CunxinxiEntity cunxinxi){
        EntityWrapper< CunxinxiEntity> ew = new EntityWrapper< CunxinxiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( cunxinxi, "cunxinxi")); 
		CunxinxiView cunxinxiView =  cunxinxiService.selectView(ew);
		return R.ok("查询村信息成功").put("data", cunxinxiView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        CunxinxiEntity cunxinxi = cunxinxiService.selectById(id);
		cunxinxi = cunxinxiService.selectView(new EntityWrapper<CunxinxiEntity>().eq("id", id));
        return R.ok().put("data", cunxinxi);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        CunxinxiEntity cunxinxi = cunxinxiService.selectById(id);
		cunxinxi = cunxinxiService.selectView(new EntityWrapper<CunxinxiEntity>().eq("id", id));
        return R.ok().put("data", cunxinxi);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增村信息")
    public R save(@RequestBody CunxinxiEntity cunxinxi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(cunxinxi);
        cunxinxiService.insert(cunxinxi);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @SysLog("新增村信息")
    @RequestMapping("/add")
    public R add(@RequestBody CunxinxiEntity cunxinxi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(cunxinxi);
        cunxinxiService.insert(cunxinxi);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改村信息")
    public R update(@RequestBody CunxinxiEntity cunxinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(cunxinxi);
        cunxinxiService.updateById(cunxinxi);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除村信息")
    public R delete(@RequestBody Long[] ids){
        cunxinxiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
