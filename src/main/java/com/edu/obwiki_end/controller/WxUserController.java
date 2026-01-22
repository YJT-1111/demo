package com.edu.obwiki_end.controller;

import com.edu.obwiki_end.common.Result;
import com.edu.obwiki_end.entity.WxUser;
import com.edu.obwiki_end.service.WxUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 用户模块控制器（注册+登录接口）
 */
@RestController
@CrossOrigin //
@RequestMapping("/wxUser") // 接口统一前缀
public class WxUserController {
    @Autowired
    private WxUserService wxUserService;

    /**
     * 用户注册接口
     * 请求方式：POST
     * 请求地址：http://localhost:8080/wxUser/register
     * 请求参数：{"username":"xxx","password":"xxx"}（JSON格式）
     */
    @PostMapping("/register")
    public Result register(@RequestBody WxUser wxUser) {

        System.out.println("注册请求-用户名：" + wxUser.getUsername());
        System.out.println("注册请求-密码：" + wxUser.getPassword());


        Result registerResult = wxUserService.register(wxUser);
        System.out.println("用户注册返回结果：" + registerResult);

        return registerResult;
    }



    @PostMapping("/login")
    public Result login(@RequestBody WxUser wxUser) {
        // 打印接收到的用户参数（调试用）
        System.out.println("登录请求-用户名：" + wxUser.getUsername());
        System.out.println("登录请求-密码：" + wxUser.getPassword());

        // 调用业务层登录方法
        Result loginResult = wxUserService.login(wxUser);
        System.out.println("用户登录返回结果：" + loginResult);

        return loginResult;
    }


    @GetMapping("/findUserInfo")
    public Result<WxUser> findUserInfo() {

        return wxUserService.getUserInfo();
    }


    @GetMapping("/checkTokenStatus")
    public Result checkTokenStatus() {
        return Result.success("token是有效的");
    }
}