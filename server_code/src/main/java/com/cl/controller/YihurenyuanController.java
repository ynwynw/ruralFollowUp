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

import com.cl.entity.YihurenyuanEntity;
import com.cl.entity.view.YihurenyuanView;

import com.cl.service.YihurenyuanService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 医护人员
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-27 12:56:24
 */
@RestController
@RequestMapping("/yihurenyuan")
public class YihurenyuanController {
    @Autowired
    private YihurenyuanService yihurenyuanService;



	@Autowired
	private TokenService tokenService;
	
	/**
	 * 登录
	 */
	@IgnoreAuth
	@RequestMapping(value = "/login")
	public R login(String username, String password, String captcha, HttpServletRequest request) {
		YihurenyuanEntity u = yihurenyuanService.selectOne(new EntityWrapper<YihurenyuanEntity>().eq("gonghao", username));
        if(u==null || !u.getMima().equals(password)) {
            return R.error("账号或密码不正确");
        }
		String token = tokenService.generateToken(u.getId(), username,"yihurenyuan",  "医护人员" );
		return R.ok().put("token", token);
	}


	
	/**
     * 注册
     */
	@IgnoreAuth
    @RequestMapping("/register")
    public R register(@RequestBody YihurenyuanEntity yihurenyuan){
    	//ValidatorUtils.validateEntity(yihurenyuan);
                            YihurenyuanEntity u = yihurenyuanService.selectOne(new EntityWrapper<YihurenyuanEntity>().eq("gonghao", yihurenyuan.getGonghao()));
                                                                                                		if(u!=null) {
			return R.error("注册用户已存在");
		}
		Long uId = new Date().getTime();
		yihurenyuan.setId(uId);
        yihurenyuanService.insert(yihurenyuan);
        return R.ok();
    }

	
	/**
	 * 退出
	 */
	@RequestMapping("/logout")
	public R logout(HttpServletRequest request) {
		request.getSession().invalidate();
		return R.ok("退出成功");
	}
	
	/**
     * 获取用户的session用户信息
     */
    @RequestMapping("/session")
    public R getCurrUser(HttpServletRequest request){
    	Long id = (Long)request.getSession().getAttribute("userId");
        return R.ok().put("data", yihurenyuanService.selectView(new EntityWrapper<YihurenyuanEntity>().eq("id", id)));
    }
    
    /**
     * 密码重置
     */
    @IgnoreAuth
	@RequestMapping(value = "/resetPass")
    public R resetPass(String username, HttpServletRequest request){
    	YihurenyuanEntity u = yihurenyuanService.selectOne(new EntityWrapper<YihurenyuanEntity>().eq("gonghao", username));
    	if(u==null) {
    		return R.error("账号不存在");
    	}
        u.setMima("123456");
        yihurenyuanService.updateById(u);
        return R.ok("密码已重置为：123456");
    }






    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,YihurenyuanEntity yihurenyuan,
                                                                                                                                HttpServletRequest request){
                                    EntityWrapper<YihurenyuanEntity> ew = new EntityWrapper<YihurenyuanEntity>();
                                                                                                                                                                                                    
        
        
        PageUtils page = yihurenyuanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yihurenyuan), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,YihurenyuanEntity yihurenyuan,
		HttpServletRequest request){
        EntityWrapper<YihurenyuanEntity> ew = new EntityWrapper<YihurenyuanEntity>();

		PageUtils page = yihurenyuanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yihurenyuan), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( YihurenyuanEntity yihurenyuan){
       	EntityWrapper<YihurenyuanEntity> ew = new EntityWrapper<YihurenyuanEntity>();
      	ew.allEq(MPUtil.allEQMapPre( yihurenyuan, "yihurenyuan")); 
        return R.ok().put("data", yihurenyuanService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(YihurenyuanEntity yihurenyuan){
        EntityWrapper< YihurenyuanEntity> ew = new EntityWrapper< YihurenyuanEntity>();
 		ew.allEq(MPUtil.allEQMapPre( yihurenyuan, "yihurenyuan")); 
		YihurenyuanView yihurenyuanView =  yihurenyuanService.selectView(ew);
		return R.ok("查询医护人员成功").put("data", yihurenyuanView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        YihurenyuanEntity yihurenyuan = yihurenyuanService.selectById(id);
		yihurenyuan = yihurenyuanService.selectView(new EntityWrapper<YihurenyuanEntity>().eq("id", id));
        return R.ok().put("data", yihurenyuan);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        YihurenyuanEntity yihurenyuan = yihurenyuanService.selectById(id);
		yihurenyuan = yihurenyuanService.selectView(new EntityWrapper<YihurenyuanEntity>().eq("id", id));
        return R.ok().put("data", yihurenyuan);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增医护人员")
    public R save(@RequestBody YihurenyuanEntity yihurenyuan, HttpServletRequest request){
        if(yihurenyuanService.selectCount(new EntityWrapper<YihurenyuanEntity>().eq("gonghao", yihurenyuan.getGonghao()))>0) {
            return R.error("工号已存在");
        }
    	yihurenyuan.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(yihurenyuan);
        YihurenyuanEntity u = yihurenyuanService.selectOne(new EntityWrapper<YihurenyuanEntity>().eq("gonghao", yihurenyuan.getGonghao()));
		if(u!=null) {
			return R.error("用户已存在");
		}
		yihurenyuan.setId(new Date().getTime());
        yihurenyuanService.insert(yihurenyuan);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @SysLog("新增医护人员")
    @RequestMapping("/add")
    public R add(@RequestBody YihurenyuanEntity yihurenyuan, HttpServletRequest request){
        if(yihurenyuanService.selectCount(new EntityWrapper<YihurenyuanEntity>().eq("gonghao", yihurenyuan.getGonghao()))>0) {
            return R.error("工号已存在");
        }
    	yihurenyuan.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(yihurenyuan);
        YihurenyuanEntity u = yihurenyuanService.selectOne(new EntityWrapper<YihurenyuanEntity>().eq("gonghao", yihurenyuan.getGonghao()));
		if(u!=null) {
			return R.error("用户已存在");
		}
		yihurenyuan.setId(new Date().getTime());
        yihurenyuanService.insert(yihurenyuan);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改医护人员")
    public R update(@RequestBody YihurenyuanEntity yihurenyuan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(yihurenyuan);
        yihurenyuanService.updateById(yihurenyuan);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除医护人员")
    public R delete(@RequestBody Long[] ids){
        yihurenyuanService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	






    /**
     * 总数量
     */
    @RequestMapping("/count")
    public R count(@RequestParam Map<String, Object> params,YihurenyuanEntity yihurenyuan, HttpServletRequest request){
        EntityWrapper<YihurenyuanEntity> ew = new EntityWrapper<YihurenyuanEntity>();
        int count = yihurenyuanService.selectCount(MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yihurenyuan), params), params));
        return R.ok().put("data", count);
    }



}
