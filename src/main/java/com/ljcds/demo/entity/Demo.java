package com.ljcds.demo.entity;

import com.alibaba.fastjson.JSONArray;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @类名 Demo
 * @描述 TODO
 * @作者 syn
 * @创建日期 2023/7/10 0010 9:59
 * @版本号 1.0
 * @参考地址
 **/
@Data
public class Demo {
    @NotBlank(message = "名字不能为空")
    private String name;
    private String phone;

    private String sex;

    private JSONArray json;

    private List<SysUser> userList;

    private LocalDateTime localDateTime;
}
 