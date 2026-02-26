package com.ljcds.demo.utils;

import cn.hutool.json.JSONObject;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.client.RestTemplate;

/**
 * @类名 ReqUtils
 * @描述 TODO
 * @作者 syn
 * @创建日期 2024/1/16 0016 9:21
 * @版本号 1.0
 * @参考地址
 **/
@Slf4j
public class ReqUtils {
    public static JSONObject req(RestTemplate restTemplate, JSONObject json, String url) {
        log.debug("请求参数={}", json);
        JSONObject jsonObject = restTemplate.postForObject(url, json, JSONObject.class);
        log.debug("返回结果={}", jsonObject);
        return jsonObject;
    }
}
 