package com.edu.obwiki_end.controller;

import com.edu.obwiki_end.common.Result;
import com.edu.obwiki_end.entity.WxBanner;
import com.edu.obwiki_end.service.WxBannerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@CrossOrigin
@RequestMapping("/WxBanner")
public class WxBannerController {
    @Autowired
    WxBannerService wxBannerService;

    @RequestMapping("findBanners")
    public Result finfBanners(){
        List<WxBanner> list = wxBannerService.list();
        return Result.success(list);
    }
}
