package com.ljcds.demo.controller;

import com.alibaba.rocketmq.shade.com.alibaba.fastjson.JSONObject;
import com.ljcds.demo.service.DemoService;
import com.ljcds.demo.entity.SysUser;
import com.ljcds.demo.utils.TokenUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author: syn
 * @create: 2023/1/28 0028
 * @Description:
 * @FileName: DemoController
 * @History:
 * @自定义内容：
 */
@Slf4j
@RestController
@RequestMapping("/aaaaa")
public class DemoController {
    @Autowired
    private DemoService demoService;

    /**
     * @Description: 随机data1 data2
     * @author: gfk
     * @date:
     * @return:
     */
    @RequestMapping("/demo")
    public JSONObject reidsDemo() throws InterruptedException {
        return demoService.redisDemo();
    }

    /* *
     * @description: 每五秒删最早一条，新增一条新的当前时间的随机data数据
     * @date: 2023/4/6 0006 15:28
     * @author: syn
     */
    @RequestMapping("/demo1")
    public JSONObject reidsDemo1() throws InterruptedException {
        return demoService.redisDemo1();
    }

    /* *
     * @description: 调换1跟2的value
     * @date: 2023/4/6 0006 15:29
     * @author: syn
     */
    @RequestMapping("/demo2")
    public JSONObject reidsDemo2() throws InterruptedException {
        return demoService.redisDemo2();
    }


    /* *
     * @description:  默认是0，value随机生成1-5
     * @date: 2023/4/6 0006 15:29
     * @author: syn
     */
    @RequestMapping("/demo3")
    public JSONObject reidsDemo3() throws InterruptedException {
        return demoService.redisDemo3();
    }


    /* *
     * @description:  初始0条，无限增长 模拟一直增长的直播间数据
     * @date: 2023/4/6 0006 15:29
     * @author: syn
     */
    @RequestMapping("/demo4")
    public JSONObject reidsDemo4() throws InterruptedException {
        return demoService.redisDemo4();
    }


    /**
     * @Description: 登录（固定数据）
     * @author: gfk
     * @date:
     * @return:
     */
    @PostMapping(value = "/login")
    @ResponseBody
    public Map<String, Object> login(String username, String password) {

        Map<String, Object> map = new HashMap<>();
        SysUser user = new SysUser(username, password);

        if (demoService.login(user)) {
            String token = TokenUtil.sign(user);
            if (token != null) {
                map.put("code", "10000");
                map.put("message", "认证成功");
                map.put("token", token);
                return map;
            }
        }

        map.put("code", "0000");
        map.put("message", "认证失败");
        return map;

    }

    /**
     * @Description: 获取用户列表demo (固定数据)
     * @author: gfk
     * @date:
     * @return:
     */
    @PostMapping(value = "/getList")
    public List<SysUser> getList() {
        List userList = demoService.getList();
        return userList;

    }


    /* *
     * @description:测试配置value
     * @date: 2023/5/12 0012 10:28
     * @author: syn
     */
    @RequestMapping("/test")
    public void test() {
        demoService.test();
    }


    //回调开始
    @GetMapping("/callTestStart")
    public void callTestStart(String orderId) {
        demoService.callTestStart(orderId);
    }

    //回调终止
    @GetMapping("/callTestStop")
    public void callTestStop(String orderId) {
        demoService.callTestStop(orderId);
    }


    //aop测试接口
    @RequestMapping("/testAop")
    public void testAop() {
        demoService.testAop();
    }

    @GetMapping("/hello")
    public String getStr(){
        return "hello,javadaily";
    }

    @GetMapping("/error1")
    public void empty(){
        throw  new RuntimeException("自定义异常");
    }


    @GetMapping("/mybatisBatch")
    public void mybatisBatch() throws Exception {
        demoService.mybatisBatch();
    }

    @GetMapping("/async")
    public void async(){
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");


        Date date = new Date();
        System.out.println("开始时间：" + sdf.format(date));

        for (int i = 0; i < 20; i++) {
            demoService.performTaskWithPool();

//            log.info("单线程执行");
//            for (int x = 0; x < 900000000; x++) {
//                if (x % 10 == 0) {
//                    x = x + 2;
//                }
//            }
        }

        Date date1 = new Date();
        System.out.println("结束时间：" + sdf.format(date1));
    }
}