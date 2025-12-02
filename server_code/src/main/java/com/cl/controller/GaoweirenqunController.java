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

import com.cl.entity.GaoweirenqunEntity;
import com.cl.entity.view.GaoweirenqunView;

import com.cl.service.GaoweirenqunService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 高危人群
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-27 12:56:24
 */
@RestController
@RequestMapping("/gaoweirenqun")
public class GaoweirenqunController {
    @Autowired
    private GaoweirenqunService gaoweirenqunService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,GaoweirenqunEntity gaoweirenqun,
                                                                                                                                HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                            if(tableName.equals("yonghu")) {
                    gaoweirenqun.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                                                                                                                                                                                                    EntityWrapper<GaoweirenqunEntity> ew = new EntityWrapper<GaoweirenqunEntity>();
                                                                                                                                                                                                    
        
        
        PageUtils page = gaoweirenqunService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, gaoweirenqun), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,GaoweirenqunEntity gaoweirenqun,
		HttpServletRequest request){
        EntityWrapper<GaoweirenqunEntity> ew = new EntityWrapper<GaoweirenqunEntity>();

		PageUtils page = gaoweirenqunService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, gaoweirenqun), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( GaoweirenqunEntity gaoweirenqun){
       	EntityWrapper<GaoweirenqunEntity> ew = new EntityWrapper<GaoweirenqunEntity>();
      	ew.allEq(MPUtil.allEQMapPre( gaoweirenqun, "gaoweirenqun")); 
        return R.ok().put("data", gaoweirenqunService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(GaoweirenqunEntity gaoweirenqun){
        EntityWrapper< GaoweirenqunEntity> ew = new EntityWrapper< GaoweirenqunEntity>();
 		ew.allEq(MPUtil.allEQMapPre( gaoweirenqun, "gaoweirenqun")); 
		GaoweirenqunView gaoweirenqunView =  gaoweirenqunService.selectView(ew);
		return R.ok("查询高危人群成功").put("data", gaoweirenqunView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        GaoweirenqunEntity gaoweirenqun = gaoweirenqunService.selectById(id);
		gaoweirenqun = gaoweirenqunService.selectView(new EntityWrapper<GaoweirenqunEntity>().eq("id", id));
        return R.ok().put("data", gaoweirenqun);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        GaoweirenqunEntity gaoweirenqun = gaoweirenqunService.selectById(id);
		gaoweirenqun = gaoweirenqunService.selectView(new EntityWrapper<GaoweirenqunEntity>().eq("id", id));
        return R.ok().put("data", gaoweirenqun);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增高危人群")
    public R save(@RequestBody GaoweirenqunEntity gaoweirenqun, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(gaoweirenqun);
        gaoweirenqunService.insert(gaoweirenqun);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @SysLog("新增高危人群")
    @RequestMapping("/add")
    public R add(@RequestBody GaoweirenqunEntity gaoweirenqun, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(gaoweirenqun);
        gaoweirenqunService.insert(gaoweirenqun);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改高危人群")
    public R update(@RequestBody GaoweirenqunEntity gaoweirenqun, HttpServletRequest request){
        //ValidatorUtils.validateEntity(gaoweirenqun);
        gaoweirenqunService.updateById(gaoweirenqun);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除高危人群")
    public R delete(@RequestBody Long[] ids){
        gaoweirenqunService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	






    /**
     * 总数量
     */
    @RequestMapping("/count")
    public R count(@RequestParam Map<String, Object> params,GaoweirenqunEntity gaoweirenqun, HttpServletRequest request){
        String tableName = request.getSession().getAttribute("tableName").toString();
        if(tableName.equals("yonghu")) {
            gaoweirenqun.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
        }
        EntityWrapper<GaoweirenqunEntity> ew = new EntityWrapper<GaoweirenqunEntity>();
        int count = gaoweirenqunService.selectCount(MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, gaoweirenqun), params), params));
        return R.ok().put("data", count);
    }



}
