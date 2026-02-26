package com.ljcds.demo.service;

import com.alibaba.rocketmq.shade.com.alibaba.fastjson.JSONObject;
import com.ljcds.demo.entity.SysUser;

import java.util.List;

/**
 * @author: gfk
 * @create: 2023/1/28 0028
 * @Description:
 * @FileName: DemoService
 * @History:
 * @自定义内容：
 */
public interface DemoService {
    JSONObject redisDemo() throws InterruptedException;

    JSONObject redisDemo1() throws InterruptedException;

    JSONObject redisDemo2() throws InterruptedException;

    JSONObject redisDemo3() throws InterruptedException;

    JSONObject redisDemo4() throws InterruptedException;

    boolean login(SysUser user);

    List<SysUser> getList();

    void test();

    void callTestStart(String orderId);

    void callTestStop(String orderId);

    void testAop();

    void mybatisBatch() throws Exception;

    void performTaskWithPool();
}