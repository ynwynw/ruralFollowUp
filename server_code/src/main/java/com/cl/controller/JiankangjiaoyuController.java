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

import com.cl.entity.JiankangjiaoyuEntity;
import com.cl.entity.view.JiankangjiaoyuView;

import com.cl.service.JiankangjiaoyuService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;
import com.cl.service.StoreupService;
import com.cl.entity.StoreupEntity;

/**
 * 健康教育
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-27 12:56:25
 */
@RestController
@RequestMapping("/jiankangjiaoyu")
public class JiankangjiaoyuController {
    @Autowired
    private JiankangjiaoyuService jiankangjiaoyuService;

    @Autowired
    private StoreupService storeupService;








    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,JiankangjiaoyuEntity jiankangjiaoyu,
                                                                                                                                                                                HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                                                                                                                                                                                                    if(tableName.equals("yihurenyuan")) {
                    jiankangjiaoyu.setGonghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                                                                                                                                            EntityWrapper<JiankangjiaoyuEntity> ew = new EntityWrapper<JiankangjiaoyuEntity>();
                                                                                                                                                                                                                                                                                    
        
        
        PageUtils page = jiankangjiaoyuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jiankangjiaoyu), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,JiankangjiaoyuEntity jiankangjiaoyu,
		HttpServletRequest request){
        EntityWrapper<JiankangjiaoyuEntity> ew = new EntityWrapper<JiankangjiaoyuEntity>();

		PageUtils page = jiankangjiaoyuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jiankangjiaoyu), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( JiankangjiaoyuEntity jiankangjiaoyu){
       	EntityWrapper<JiankangjiaoyuEntity> ew = new EntityWrapper<JiankangjiaoyuEntity>();
      	ew.allEq(MPUtil.allEQMapPre( jiankangjiaoyu, "jiankangjiaoyu")); 
        return R.ok().put("data", jiankangjiaoyuService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(JiankangjiaoyuEntity jiankangjiaoyu){
        EntityWrapper< JiankangjiaoyuEntity> ew = new EntityWrapper< JiankangjiaoyuEntity>();
 		ew.allEq(MPUtil.allEQMapPre( jiankangjiaoyu, "jiankangjiaoyu")); 
		JiankangjiaoyuView jiankangjiaoyuView =  jiankangjiaoyuService.selectView(ew);
		return R.ok("查询健康教育成功").put("data", jiankangjiaoyuView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        JiankangjiaoyuEntity jiankangjiaoyu = jiankangjiaoyuService.selectById(id);
		jiankangjiaoyu = jiankangjiaoyuService.selectView(new EntityWrapper<JiankangjiaoyuEntity>().eq("id", id));
        return R.ok().put("data", jiankangjiaoyu);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        JiankangjiaoyuEntity jiankangjiaoyu = jiankangjiaoyuService.selectById(id);
		jiankangjiaoyu = jiankangjiaoyuService.selectView(new EntityWrapper<JiankangjiaoyuEntity>().eq("id", id));
        return R.ok().put("data", jiankangjiaoyu);
    }
    


    /**
     * 赞或踩
     */
    @RequestMapping("/thumbsup/{id}")
    public R vote(@PathVariable("id") String id,String type){
        JiankangjiaoyuEntity jiankangjiaoyu = jiankangjiaoyuService.selectById(id);
        if(type.equals("1")) {
        	jiankangjiaoyu.setThumbsupNumber(jiankangjiaoyu.getThumbsupNumber()+1);
        } else {
        	jiankangjiaoyu.setCrazilyNumber(jiankangjiaoyu.getCrazilyNumber()+1);
        }
        jiankangjiaoyuService.updateById(jiankangjiaoyu);
        return R.ok("投票成功");
    }

    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增健康教育")
    public R save(@RequestBody JiankangjiaoyuEntity jiankangjiaoyu, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(jiankangjiaoyu);
        jiankangjiaoyuService.insert(jiankangjiaoyu);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @SysLog("新增健康教育")
    @RequestMapping("/add")
    public R add(@RequestBody JiankangjiaoyuEntity jiankangjiaoyu, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(jiankangjiaoyu);
        jiankangjiaoyuService.insert(jiankangjiaoyu);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改健康教育")
    public R update(@RequestBody JiankangjiaoyuEntity jiankangjiaoyu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(jiankangjiaoyu);
        jiankangjiaoyuService.updateById(jiankangjiaoyu);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除健康教育")
    public R delete(@RequestBody Long[] ids){
        jiankangjiaoyuService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
