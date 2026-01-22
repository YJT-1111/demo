package com.edu.obwiki_end.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.edu.obwiki_end.common.Result;
import com.edu.obwiki_end.common.ResultStatus;
import com.edu.obwiki_end.entity.WxGoods;
import com.edu.obwiki_end.service.WxBannerService;
import com.edu.obwiki_end.service.WxGoodsService;
import com.edu.obwiki_end.mapper.WxGoodsMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author 余俊霆
* @description 针对表【wx_goods】的数据库操作Service实现
* @createDate 2025-12-10 17:17:14
*/
@Service
public class WxGoodsServiceImpl extends ServiceImpl<WxGoodsMapper, WxGoods>
    implements WxGoodsService{
    @Autowired
    WxGoodsMapper wxGoodsMapper;


    @Override
    public Result getPageByGoods(int currentPage, int pageSize) {
        Page<WxGoods> page=new Page<>(currentPage,pageSize);
        Page<WxGoods> wxGoodsPage = wxGoodsMapper.selectPage(page, null);
        return  Result.success(wxGoodsPage);
    }

    @Override
    public Result getPageByKey(String searchkey, int currentPage, int pageSize) {
        Page<WxGoods> page=new Page<>(currentPage,pageSize);
        QueryWrapper<WxGoods> queryWrapper = new QueryWrapper<>();
        if(StringUtils.isNotBlank(searchkey)){
            queryWrapper.and(wrapper-> wrapper.like("goods_name",searchkey))
                    .or().like("category",searchkey)
                    .or().like("description",searchkey);
        }
        Page<WxGoods> resultPage = wxGoodsMapper.selectPage(page, queryWrapper);
        return Result.success(resultPage);
    }

    /**
     * 获取商品种类
     * @return Result对象，包含商品种类列表
     */
    @Override
    public Result getCategoryList() {
        List<String> categoryList = wxGoodsMapper.selectDistinctCategory();
        if (categoryList == null) {
            return Result.failure(ResultStatus.SERVER_ERROR);
        }
        return Result.success(categoryList);
    }

    /**
     * 通过种类获取列表
     * @param category 商品种类
     * @return Result对象，包含商品列表
     */
    @Override
    public Result getByCategory(String category) {
        //1. 创建条件查询构造器对象
        LambdaQueryWrapper<WxGoods> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        //2. 构造查询条件 根据对应的类别查询该类别下的相关的数据
        lambdaQueryWrapper.eq(WxGoods::getCategory, category);
        //3. 执行查询
        List<WxGoods> goodsList = wxGoodsMapper.selectList(lambdaQueryWrapper);
        //4. 判空
        if (goodsList == null) {
            return Result.failure(ResultStatus.SERVER_ERROR);
        }
        //5. 返回查询的类别下的数据返回到客户端
        return Result.success(goodsList);
    }
}




