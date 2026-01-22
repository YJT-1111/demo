package com.edu.obwiki_end.mapper;

import com.edu.obwiki_end.entity.WxGoods;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
* @author 余俊霆
* @description 针对表【wx_goods】的数据库操作Mapper
* @createDate 2025-12-10 17:17:14
* @Entity com.edu.obwiki_end.entity.WxGoods
*/
@Repository
public interface WxGoodsMapper extends BaseMapper<WxGoods> {
    @Select("select DISTINCT category from wx_goods")
    List<String>  selectDistinctCategory();

}




