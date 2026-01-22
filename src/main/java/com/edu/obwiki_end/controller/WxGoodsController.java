package com.edu.obwiki_end.controller;

import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.edu.obwiki_end.common.Result;
import com.edu.obwiki_end.entity.WxGoods;
import com.edu.obwiki_end.service.WxGoodsService;
import org.apache.tomcat.util.http.fileupload.FileItemStream;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;


@RestController
@CrossOrigin
@RequestMapping("/goods")
public class WxGoodsController {

    @Autowired
    WxGoodsService wxGoodsService;


    @RequestMapping("/getPageByGoods")
    public Result getPageByGoods(
            @RequestParam(defaultValue = "1") Integer currentPage,
            @RequestParam(defaultValue = "6") Integer pageSize) throws InterruptedException {
        Thread.sleep(1000);
        Page<WxGoods> page = new Page<>(currentPage, pageSize);
        Page<WxGoods> goodsPage = wxGoodsService.query().page(page);
        return Result.success(goodsPage);
    }


    @RequestMapping("/getPageQueryByGoods")
    public Result getPageQuerByGoods(
            String searchkey,
            int currentPage,
            int pageSize)throws InterruptedException{

        Result result;
        // 判断关键字是否为空
        if (StringUtils.isBlank(searchkey)) {

            result = Result.success(wxGoodsService.getPageByGoods(currentPage, pageSize));
        } else {

            result = Result.success(wxGoodsService.getPageByKey(searchkey, currentPage, pageSize));
        }
        return result;

}


    @GetMapping("/findCategoryList")
    public Result findCategoryList() {

        return wxGoodsService.getCategoryList();
    }


    @GetMapping("/findByCategory")
    public Result getByCategory(@RequestParam("category") String category) {

        return wxGoodsService.getByCategory(category);
    }
}