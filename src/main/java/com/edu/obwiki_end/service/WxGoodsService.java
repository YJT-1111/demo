package com.edu.obwiki_end.service;

import com.edu.obwiki_end.common.Result;
import com.edu.obwiki_end.entity.WxGoods;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author 余俊霆
* @description 针对表【wx_goods】的数据库操作Service
* @createDate 2025-12-10 17:17:14
*/
public interface WxGoodsService extends IService<WxGoods> {
        Result getPageByGoods(int currentPage,int pageSize);
        Result getPageByKey(String searchkey,int currentPage,int pageSize);
        Result getCategoryList();
        Result getByCategory(String category);
}
