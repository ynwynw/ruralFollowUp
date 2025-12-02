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

import com.cl.entity.MenzhenfuwuEntity;
import com.cl.entity.view.MenzhenfuwuView;

import com.cl.service.MenzhenfuwuService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 门诊服务
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-27 12:56:24
 */
@RestController
@RequestMapping("/menzhenfuwu")
public class MenzhenfuwuController {
    @Autowired
    private MenzhenfuwuService menzhenfuwuService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,MenzhenfuwuEntity menzhenfuwu,
                                                                                                                                                                    HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                            if(tableName.equals("yonghu")) {
                    menzhenfuwu.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                                                                                                                                                                                                                                                if(tableName.equals("yihurenyuan")) {
                    menzhenfuwu.setGonghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                            EntityWrapper<MenzhenfuwuEntity> ew = new EntityWrapper<MenzhenfuwuEntity>();
                                                                                                                                                                                                                                                                
        
        
        PageUtils page = menzhenfuwuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, menzhenfuwu), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,MenzhenfuwuEntity menzhenfuwu,
		HttpServletRequest request){
        EntityWrapper<MenzhenfuwuEntity> ew = new EntityWrapper<MenzhenfuwuEntity>();

		PageUtils page = menzhenfuwuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, menzhenfuwu), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( MenzhenfuwuEntity menzhenfuwu){
       	EntityWrapper<MenzhenfuwuEntity> ew = new EntityWrapper<MenzhenfuwuEntity>();
      	ew.allEq(MPUtil.allEQMapPre( menzhenfuwu, "menzhenfuwu")); 
        return R.ok().put("data", menzhenfuwuService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(MenzhenfuwuEntity menzhenfuwu){
        EntityWrapper< MenzhenfuwuEntity> ew = new EntityWrapper< MenzhenfuwuEntity>();
 		ew.allEq(MPUtil.allEQMapPre( menzhenfuwu, "menzhenfuwu")); 
		MenzhenfuwuView menzhenfuwuView =  menzhenfuwuService.selectView(ew);
		return R.ok("查询门诊服务成功").put("data", menzhenfuwuView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        MenzhenfuwuEntity menzhenfuwu = menzhenfuwuService.selectById(id);
		menzhenfuwu = menzhenfuwuService.selectView(new EntityWrapper<MenzhenfuwuEntity>().eq("id", id));
        return R.ok().put("data", menzhenfuwu);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        MenzhenfuwuEntity menzhenfuwu = menzhenfuwuService.selectById(id);
		menzhenfuwu = menzhenfuwuService.selectView(new EntityWrapper<MenzhenfuwuEntity>().eq("id", id));
        return R.ok().put("data", menzhenfuwu);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增门诊服务")
    public R save(@RequestBody MenzhenfuwuEntity menzhenfuwu, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(menzhenfuwu);
        menzhenfuwuService.insert(menzhenfuwu);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @SysLog("新增门诊服务")
    @RequestMapping("/add")
    public R add(@RequestBody MenzhenfuwuEntity menzhenfuwu, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(menzhenfuwu);
        menzhenfuwuService.insert(menzhenfuwu);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改门诊服务")
    public R update(@RequestBody MenzhenfuwuEntity menzhenfuwu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(menzhenfuwu);
        menzhenfuwuService.updateById(menzhenfuwu);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除门诊服务")
    public R delete(@RequestBody Long[] ids){
        menzhenfuwuService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
