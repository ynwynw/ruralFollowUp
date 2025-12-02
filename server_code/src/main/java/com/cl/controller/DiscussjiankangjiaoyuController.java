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

import com.cl.entity.DiscussjiankangjiaoyuEntity;
import com.cl.entity.view.DiscussjiankangjiaoyuView;

import com.cl.service.DiscussjiankangjiaoyuService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 健康教育评论表
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-27 12:56:25
 */
@RestController
@RequestMapping("/discussjiankangjiaoyu")
public class DiscussjiankangjiaoyuController {
    @Autowired
    private DiscussjiankangjiaoyuService discussjiankangjiaoyuService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,DiscussjiankangjiaoyuEntity discussjiankangjiaoyu,
                                                                                                                            HttpServletRequest request){
                                    EntityWrapper<DiscussjiankangjiaoyuEntity> ew = new EntityWrapper<DiscussjiankangjiaoyuEntity>();
                                                                                                                                                                                        
        
        
        PageUtils page = discussjiankangjiaoyuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussjiankangjiaoyu), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,DiscussjiankangjiaoyuEntity discussjiankangjiaoyu,
		HttpServletRequest request){
        EntityWrapper<DiscussjiankangjiaoyuEntity> ew = new EntityWrapper<DiscussjiankangjiaoyuEntity>();

		PageUtils page = discussjiankangjiaoyuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussjiankangjiaoyu), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( DiscussjiankangjiaoyuEntity discussjiankangjiaoyu){
       	EntityWrapper<DiscussjiankangjiaoyuEntity> ew = new EntityWrapper<DiscussjiankangjiaoyuEntity>();
      	ew.allEq(MPUtil.allEQMapPre( discussjiankangjiaoyu, "discussjiankangjiaoyu")); 
        return R.ok().put("data", discussjiankangjiaoyuService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(DiscussjiankangjiaoyuEntity discussjiankangjiaoyu){
        EntityWrapper< DiscussjiankangjiaoyuEntity> ew = new EntityWrapper< DiscussjiankangjiaoyuEntity>();
 		ew.allEq(MPUtil.allEQMapPre( discussjiankangjiaoyu, "discussjiankangjiaoyu")); 
		DiscussjiankangjiaoyuView discussjiankangjiaoyuView =  discussjiankangjiaoyuService.selectView(ew);
		return R.ok("查询健康教育评论表成功").put("data", discussjiankangjiaoyuView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        DiscussjiankangjiaoyuEntity discussjiankangjiaoyu = discussjiankangjiaoyuService.selectById(id);
		discussjiankangjiaoyu = discussjiankangjiaoyuService.selectView(new EntityWrapper<DiscussjiankangjiaoyuEntity>().eq("id", id));
        return R.ok().put("data", discussjiankangjiaoyu);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        DiscussjiankangjiaoyuEntity discussjiankangjiaoyu = discussjiankangjiaoyuService.selectById(id);
		discussjiankangjiaoyu = discussjiankangjiaoyuService.selectView(new EntityWrapper<DiscussjiankangjiaoyuEntity>().eq("id", id));
        return R.ok().put("data", discussjiankangjiaoyu);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增健康教育评论表")
    public R save(@RequestBody DiscussjiankangjiaoyuEntity discussjiankangjiaoyu, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(discussjiankangjiaoyu);
        discussjiankangjiaoyuService.insert(discussjiankangjiaoyu);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @SysLog("新增健康教育评论表")
    @RequestMapping("/add")
    public R add(@RequestBody DiscussjiankangjiaoyuEntity discussjiankangjiaoyu, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(discussjiankangjiaoyu);
        discussjiankangjiaoyuService.insert(discussjiankangjiaoyu);
        return R.ok();
    }

     /**
     * 获取用户密保
     */
    @RequestMapping("/security")
    @IgnoreAuth
    public R security(@RequestParam String username){
        DiscussjiankangjiaoyuEntity discussjiankangjiaoyu = discussjiankangjiaoyuService.selectOne(new EntityWrapper<DiscussjiankangjiaoyuEntity>().eq("", username));
        return R.ok().put("data", discussjiankangjiaoyu);
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @IgnoreAuth
    public R update(@RequestBody DiscussjiankangjiaoyuEntity discussjiankangjiaoyu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(discussjiankangjiaoyu);
        discussjiankangjiaoyuService.updateById(discussjiankangjiaoyu);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除健康教育评论表")
    public R delete(@RequestBody Long[] ids){
        discussjiankangjiaoyuService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	
	/**
     * 前端智能排序
     */
	@IgnoreAuth
    @RequestMapping("/autoSort")
    public R autoSort(@RequestParam Map<String, Object> params,DiscussjiankangjiaoyuEntity discussjiankangjiaoyu, HttpServletRequest request,String pre){
        EntityWrapper<DiscussjiankangjiaoyuEntity> ew = new EntityWrapper<DiscussjiankangjiaoyuEntity>();
        Map<String, Object> newMap = new HashMap<String, Object>();
        Map<String, Object> param = new HashMap<String, Object>();
		Iterator<Map.Entry<String, Object>> it = param.entrySet().iterator();
		while (it.hasNext()) {
			Map.Entry<String, Object> entry = it.next();
			String key = entry.getKey();
			String newKey = entry.getKey();
			if (pre.endsWith(".")) {
				newMap.put(pre + newKey, entry.getValue());
			} else if (StringUtils.isEmpty(pre)) {
				newMap.put(newKey, entry.getValue());
			} else {
				newMap.put(pre + "." + newKey, entry.getValue());
			}
		}
		params.put("sort", "clicktime");
        params.put("order", "desc");
		PageUtils page = discussjiankangjiaoyuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussjiankangjiaoyu), params), params));
        return R.ok().put("data", page);
    }









}
