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

import com.cl.entity.SuifangfanganEntity;
import com.cl.entity.view.SuifangfanganView;

import com.cl.service.SuifangfanganService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 随访方案
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-27 12:56:24
 */
@RestController
@RequestMapping("/suifangfangan")
public class SuifangfanganController {
    @Autowired
    private SuifangfanganService suifangfanganService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,SuifangfanganEntity suifangfangan,
                                                                                                                                HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                            if(tableName.equals("yonghu")) {
                    suifangfangan.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                                                                                                                                                                                                    EntityWrapper<SuifangfanganEntity> ew = new EntityWrapper<SuifangfanganEntity>();
                                                                                                                                                                                                    
        
        
        PageUtils page = suifangfanganService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, suifangfangan), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,SuifangfanganEntity suifangfangan,
		HttpServletRequest request){
        EntityWrapper<SuifangfanganEntity> ew = new EntityWrapper<SuifangfanganEntity>();

		PageUtils page = suifangfanganService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, suifangfangan), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( SuifangfanganEntity suifangfangan){
       	EntityWrapper<SuifangfanganEntity> ew = new EntityWrapper<SuifangfanganEntity>();
      	ew.allEq(MPUtil.allEQMapPre( suifangfangan, "suifangfangan")); 
        return R.ok().put("data", suifangfanganService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(SuifangfanganEntity suifangfangan){
        EntityWrapper< SuifangfanganEntity> ew = new EntityWrapper< SuifangfanganEntity>();
 		ew.allEq(MPUtil.allEQMapPre( suifangfangan, "suifangfangan")); 
		SuifangfanganView suifangfanganView =  suifangfanganService.selectView(ew);
		return R.ok("查询随访方案成功").put("data", suifangfanganView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        SuifangfanganEntity suifangfangan = suifangfanganService.selectById(id);
		suifangfangan = suifangfanganService.selectView(new EntityWrapper<SuifangfanganEntity>().eq("id", id));
        return R.ok().put("data", suifangfangan);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        SuifangfanganEntity suifangfangan = suifangfanganService.selectById(id);
		suifangfangan = suifangfanganService.selectView(new EntityWrapper<SuifangfanganEntity>().eq("id", id));
        return R.ok().put("data", suifangfangan);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增随访方案")
    public R save(@RequestBody SuifangfanganEntity suifangfangan, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(suifangfangan);
        suifangfanganService.insert(suifangfangan);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @SysLog("新增随访方案")
    @RequestMapping("/add")
    public R add(@RequestBody SuifangfanganEntity suifangfangan, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(suifangfangan);
        suifangfanganService.insert(suifangfangan);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改随访方案")
    public R update(@RequestBody SuifangfanganEntity suifangfangan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(suifangfangan);
        suifangfanganService.updateById(suifangfangan);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除随访方案")
    public R delete(@RequestBody Long[] ids){
        suifangfanganService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
