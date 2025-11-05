package com.liujie.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


/**
 * 动态模版创建
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MainTemplateConfig {

    //需求分析
    // 新增作者注释
    // 修改提示信息
    // 控制循环开启

    private String author;
    private String outputText;
    private boolean isLoop;








}
