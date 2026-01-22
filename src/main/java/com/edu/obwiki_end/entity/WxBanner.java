package com.edu.obwiki_end.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * @TableName wx_banner
 */
@TableName(value ="wx_banner")
@Data
public class WxBanner implements Serializable {
    private Integer bannerId;

    private String imgurl;

    private static final  long  serialVersionUID=1L;
}