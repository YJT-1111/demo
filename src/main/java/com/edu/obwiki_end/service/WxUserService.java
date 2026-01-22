package com.edu.obwiki_end.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.edu.obwiki_end.common.Result;
import com.edu.obwiki_end.entity.WxUser;

public interface WxUserService extends IService<WxUser> {

    Result register(WxUser wxUser);
    Result login(WxUser wxUser);


    Result<WxUser> getUserInfo();
}