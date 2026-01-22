package com.edu.obwiki_end.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.edu.obwiki_end.common.Result;
import com.edu.obwiki_end.common.ResultStatus;
import com.edu.obwiki_end.entity.WxUser;
import com.edu.obwiki_end.mapper.WxUserMapper;
import com.edu.obwiki_end.service.WxUserService;
import org.springframework.stereotype.Service;

/**
 * @author 余俊霆
 * @description 针对表【wx_user】的数据库操作Service实现
 * @createDate 2025-12-10 14:44:13
 */
@Service
public class WxUserServiceImpl extends ServiceImpl<WxUserMapper, WxUser> implements WxUserService {

    // 重写注册方法（修复核心：去掉方法内的@Autowired和嵌套方法）
    @Override
    public Result register(WxUser wxUser) {
        // 1. 创建Lambda查询构造器，查询用户名是否已存在
        LambdaQueryWrapper<WxUser> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(WxUser::getUsername, wxUser.getUsername());

        // 2. 用baseMapper查询（无需手动注入WxUserMapper）
        WxUser existUser = baseMapper.selectOne(lambdaQueryWrapper);

        // 3. 判断用户名是否已存在
        if (existUser != null) {
            return Result.failure("用户已存在");
        }

        // 4. 插入新用户
        int insertRow = baseMapper.insert(wxUser);
        if (insertRow > 0) {
            return Result.success("注册成功");
        } else {
            return Result.failure("注册失败");
        }
    }

    // 重写登录方法（补充基础逻辑，可根据需求完善）
    @Override
    public Result login(WxUser wxUser) {
        // 1. 查询用户是否存在
        LambdaQueryWrapper<WxUser> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(WxUser::getUsername, wxUser.getUsername())
                .eq(WxUser::getPassword, wxUser.getPassword());

        WxUser loginUser = baseMapper.selectOne(lambdaQueryWrapper);

        // 2. 返回登录结果
        if (loginUser != null) {
            return Result.success("登录成功", loginUser); // 可携带用户信息返回
        } else {
            return Result.failure("用户名或密码错误");
        }
    }
    @Override
    public Result<WxUser> getUserInfo() {
        // 1. 创建 QueryWrapper 对象（替代 LambdaQueryWrapper）
        QueryWrapper<WxUser> queryWrapper = new QueryWrapper<>();

        // 2. 构建查询条件（示例：查询用户名不为空的用户，可根据业务调整）
        queryWrapper.eq("username", "test_user"); // 直接写数据库字段名

        // 3. 执行查询
        WxUser user = baseMapper.selectOne(queryWrapper);

        // 4. 结果返回
        return user != null ? Result.success(user) : Result.failure(ResultStatus.SERVER_ERROR, null);
    }
}