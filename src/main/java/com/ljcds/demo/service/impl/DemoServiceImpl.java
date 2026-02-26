package com.ljcds.demo.service.impl;

import com.alibaba.rocketmq.shade.com.alibaba.fastjson.JSON;
import com.alibaba.rocketmq.shade.com.alibaba.fastjson.JSONArray;
import com.alibaba.rocketmq.shade.com.alibaba.fastjson.JSONObject;
import com.ljcds.demo.dao.MybatisBatchDao;
import com.ljcds.demo.entity.MybatisBatch;
import com.ljcds.demo.service.DemoService;
import com.ljcds.demo.entity.SysUser;
import com.ljcds.demo.utils.DynamicScheduleTask;
import com.ljcds.demo.utils.MybatisBatchUtils;
import com.ljcds.demo.utils.MybatisBatchUtils1;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.TimeUnit;

/**
 * @author: syn
 * @create: 2023/1/28 0028
 * @Description:
 * @FileName: DemoServiceImpl
 * @History:
 * @自定义内容：
 */
@Slf4j
@Service
public class DemoServiceImpl implements DemoService {
    @Value("${ids}")
    private String ids;

//    @Value("${ids}")
//    private List<Integer> listInt;

    @Value("${ids}")
    private List<String> listStr;

    @Autowired
    private RedisTemplate redisTemplate;

    @Autowired
    private DynamicScheduleTask task;

    @Autowired
    private MybatisBatchDao mybatisBatchDao;

    @Override
    public JSONObject redisDemo() throws InterruptedException {
//        Object ceshi = redisTemplate.opsForValue().get("ceshi");
//
//        if (Objects.nonNull(ceshi)){
//            return JSONObject.parseObject(JSON.toJSONString(ceshi));
//        }
        String s = "{\n" +
                "  \"dimensions\": [\"product\", \"data1\", \"data2\"],\n" +
                "  \"source\": [\n" +
                "    { \"product\": \"09:40\", \"data1\": 120, \"data2\": 130 },\n" +
                "    { \"product\": \"09:41\", \"data1\": 200, \"data2\": 130 },\n" +
                "    { \"product\": \"09:42\", \"data1\": 150, \"data2\": 312 },\n" +
                "    { \"product\": \"09:43\", \"data1\": 80, \"data2\": 268 },\n" +
                "    { \"product\": \"09:44\", \"data1\": 70, \"data2\": 155 },\n" +
                "    { \"product\": \"09:45\", \"data1\": 110, \"data2\": 117 },\n" +
                "    { \"product\": \"09:46\", \"data1\": 130, \"data2\": 160 }\n" +
                "  ]\n" +
                "}";

        JSONObject jsonObject = JSONObject.parseObject(s);
        JSONArray sources = JSONObject.parseArray(jsonObject.getString("source"));
        JSONArray jsonArray = new JSONArray();
        //格式化格式
        String format = "hh:mm";
        for (int i = 0; i < sources.size(); i++) {
            JSONObject source = JSONObject.parseObject(sources.get(i).toString());
            int num = (int) (Math.random() * 100);
            int num2 = (int) (Math.random() * 100);
            source.put("data1", num);
            source.put("data2", num2);
//            LocalDateTime localDateTime = LocalDateTime.now().plusMinutes(-i);
//            String format1 = localDateTime.format(DateTimeFormatter.ofPattern(format));
//            source.put("product",format1);
            jsonArray.add(source);
        }
        jsonObject.put("source", jsonArray);
        log.info("" + jsonObject);


        JSONObject jsonObject2 = new JSONObject();
        jsonObject2.put("code", 200);
        jsonObject2.put("data", jsonObject);

        redisTemplate.opsForValue().set("ceshi", jsonObject2, 60, TimeUnit.SECONDS);
        return JSONObject.parseObject(JSON.toJSONString(redisTemplate.opsForValue().get("ceshi")));


//        redisTemplate.opsForValue().set("ceshi", "123", 5, TimeUnit.SECONDS);
//        Thread.sleep(50000);
//        log.info("测试key={}", redisTemplate.opsForValue().get("ceshi"));
//        Thread.sleep(11000);
//        log.info("测试key={}", redisTemplate.opsForValue().get("ceshi"));

    }

    @Override
    public JSONObject redisDemo1() throws InterruptedException {
        Object diaoyong = redisTemplate.opsForValue().get("diaoyong");

        if (Objects.nonNull(diaoyong)) {
            return JSONObject.parseObject(JSON.toJSONString(diaoyong));
        }
        JSONArray jsonArray = new JSONArray();
        JSONObject jsonObject = new JSONObject();

        JSONObject jsonObjectAll = new JSONObject();
        int num = (int) (Math.random() * 100);
        int num2 = (int) (Math.random() * 100);
        String format = "hh:mm:ss";
        if (Objects.nonNull(redisTemplate.opsForValue().get("ceshi2"))) {
            JSONObject jsonObject1 = JSONObject.parseObject(redisTemplate.opsForValue().get("ceshi2").toString());
            JSONObject jsonObject2 = JSONObject.parseObject(jsonObject1.getString("data"));
            JSONArray jsonArray1 = JSONObject.parseArray(jsonObject2.getString("source"));
            if (jsonArray1.size() == 7) {
                jsonArray1.remove(jsonArray1.get(0));
            }
            JSONObject jsonObject3 = new JSONObject();
            saveJson(jsonObject3, num, num2, format);
            jsonArray1.add(jsonObject3);
            jsonObjectAll.put("source", jsonArray1);
            List<String> list = new ArrayList<>();
            list.add("product");
            list.add("data1");
            list.add("data2");
            jsonObjectAll.put("dimensions", list);

            JSONObject jsonObject4 = new JSONObject();
            jsonObject4.put("code", 200);
            jsonObject4.put("data", jsonObjectAll);
            redisTemplate.opsForValue().set("ceshi2", jsonObject4, 360000, TimeUnit.SECONDS);

            redisTemplate.opsForValue().set("diaoyong", jsonObject4, 5, TimeUnit.SECONDS);
            return JSONObject.parseObject(JSON.toJSONString(redisTemplate.opsForValue().get("ceshi2")));

        }

        saveJson(jsonObject, num, num2, format);
        jsonArray.add(jsonObject);
        jsonObjectAll.put("source", jsonArray);

        List<String> list = new ArrayList<>();
        list.add("product");
        list.add("data1");
        list.add("data2");
        jsonObjectAll.put("dimensions", list);

        JSONObject jsonObject2 = new JSONObject();
        jsonObject2.put("code", 200);
        jsonObject2.put("data", jsonObjectAll);

        redisTemplate.opsForValue().set("ceshi2", jsonObject2, 360000, TimeUnit.SECONDS);

        redisTemplate.opsForValue().set("diaoyong", jsonObject2, 5, TimeUnit.SECONDS);
        return JSONObject.parseObject(JSON.toJSONString(redisTemplate.opsForValue().get("ceshi2")));
    }

    @Override
    public JSONObject redisDemo2() throws InterruptedException {

        String s = "";

        if (Objects.nonNull(redisTemplate.opsForValue().get("ceshi3"))) {
            JSONObject jsonObject = JSONObject.parseObject(redisTemplate.opsForValue().get("ceshi3").toString());
            s = jsonObject.getString("data");
        } else {
            s = "[\n" +
                    "  { \"name\": \"荣成\", \"value\": 26700 },\n" +
                    "  { \"name\": \"河南\", \"value\": 20700 },\n" +
                    "  { \"name\": \"河北\", \"value\": 18700 },\n" +
                    "  { \"name\": \"徐州\", \"value\": 17800 },\n" +
                    "  { \"name\": \"漯河\", \"value\": 16756 },\n" +
                    "  { \"name\": \"三门峡\", \"value\": 12343 },\n" +
                    "  { \"name\": \"郑州\", \"value\": 9822 },\n" +
                    "  { \"name\": \"周口\", \"value\": 8912 },\n" +
                    "  { \"name\": \"濮阳\", \"value\": 6834 },\n" +
                    "  { \"name\": \"信阳\", \"value\": 5875 },\n" +
                    "  { \"name\": \"新乡\", \"value\": 3832 },\n" +
                    "  { \"name\": \"大同\", \"value\": 1811 }\n" +
                    "]";
        }


        JSONArray jsonArray = JSONObject.parseArray(s);
        JSONArray jsonArray1 = new JSONArray();
        for (int i = 0; i < jsonArray.size(); i++) {
            JSONObject jsonObject2 = JSONObject.parseObject(jsonArray.get(i).toString());
            if (i == 0 || i == 1) {
                JSONObject jsonObject = new JSONObject();
                if (i == 0) {
                    jsonObject = JSONObject.parseObject(jsonArray.get(1).toString());
                    jsonObject.put("name", jsonObject2.getString("name"));
                    jsonObject.put("value", jsonObject.getString("value"));

                } else {
                    jsonObject = JSONObject.parseObject(jsonArray.get(0).toString());
                    jsonObject.put("name", jsonObject2.getString("name"));
                    jsonObject.put("value", jsonObject.getString("value"));
                }
                jsonArray1.add(jsonObject);
            } else {
                JSONObject jsonObject = JSONObject.parseObject(jsonArray.get(i).toString());
                jsonArray1.add(jsonObject);
            }


        }

        JSONObject jsonObject2 = new JSONObject();
        jsonObject2.put("code", 200);
        jsonObject2.put("data", jsonArray1);

        redisTemplate.opsForValue().set("ceshi3", jsonObject2, 360000, TimeUnit.SECONDS);


        return jsonObject2;
    }

    @Override
    public JSONObject redisDemo3() throws InterruptedException {

        String s = "";

        if (Objects.nonNull(redisTemplate.opsForValue().get("ceshi4"))) {
            JSONObject jsonObject = JSONObject.parseObject(redisTemplate.opsForValue().get("ceshi4").toString());
            s = jsonObject.getString("data");
        } else {
            s = "[\n" +
                    "  { \"name\": \"荣成\", \"value\": 0 },\n" +
                    "  { \"name\": \"河南\", \"value\": 0 },\n" +
                    "  { \"name\": \"河北\", \"value\": 0 },\n" +
                    "  { \"name\": \"徐州\", \"value\": 0 },\n" +
                    "  { \"name\": \"漯河\", \"value\": 0 },\n" +
                    "  { \"name\": \"三门峡\", \"value\": 0 },\n" +
                    "  { \"name\": \"郑州\", \"value\": 0 },\n" +
                    "  { \"name\": \"周口\", \"value\": 0 },\n" +
                    "  { \"name\": \"濮阳\", \"value\": 0 },\n" +
                    "  { \"name\": \"信阳\", \"value\": 0 },\n" +
                    "  { \"name\": \"新乡\", \"value\": 0 },\n" +
                    "  { \"name\": \"大同\", \"value\": 0 }\n" +
                    "]";
        }


        JSONArray jsonArray = JSONObject.parseArray(s);
        JSONArray jsonArray1 = new JSONArray();
        for (int i = 0; i < jsonArray.size(); i++) {
            int num = (int) (Math.random() * 5 + 1);

            JSONObject jsonObject = JSONObject.parseObject(jsonArray.get(i).toString());
            jsonObject.put("value", jsonObject.getIntValue("value") + num);

            jsonArray1.add(jsonObject);
        }

        JSONObject jsonObject2 = new JSONObject();
        jsonObject2.put("code", 200);
        jsonObject2.put("data", jsonArray1);
        redisTemplate.opsForValue().set("ceshi4", jsonObject2, 360000, TimeUnit.SECONDS);
        return jsonObject2;
    }

    @Override
    public JSONObject redisDemo4() throws InterruptedException {

        if (Objects.isNull(redisTemplate.opsForValue().get("ceshi5"))) {
            JSONObject jsonObjectAll = new JSONObject();
            JSONArray jsonArray = new JSONArray();
            JSONObject jsonObject = new JSONObject();
            int num = (int) (Math.random() * 100);
            int num2 = (int) (Math.random() * 100);
            jsonObject.put("data1", num);
            jsonObject.put("data2", num2);
            String format = "hh:mm:ss";
            String format2 = LocalDateTime.now().format(DateTimeFormatter.ofPattern(format));
            jsonObject.put("product", format2);
            jsonArray.add(jsonObject);
            jsonObjectAll.put("source", jsonArray);

            List<String> list = new ArrayList<>();
            list.add("product");
            list.add("data1");
            list.add("data2");

            jsonObjectAll.put("dimensions", list);
            JSONObject jsonObject2 = new JSONObject();
            jsonObject2.put("code", 200);
            jsonObject2.put("data", jsonObjectAll);

            redisTemplate.opsForValue().set("ceshi5", jsonObject2, 999999, TimeUnit.SECONDS);
            return JSONObject.parseObject(JSON.toJSONString(redisTemplate.opsForValue().get("ceshi5")));
        } else {
            JSONObject jsonObject = JSONObject.parseObject(redisTemplate.opsForValue().get("ceshi5").toString());
            JSONObject data = JSONObject.parseObject(jsonObject.getString("data"));
            JSONArray jsonArray = JSONObject.parseArray(data.getString("source"));
            JSONObject jsonObject2 = new JSONObject();
            int num = (int) (Math.random() * 100);
            int num2 = (int) (Math.random() * 100);
            jsonObject2.put("data1", num);
            jsonObject2.put("data2", num2);
            String format = "hh:mm:ss";
            String format2 = LocalDateTime.now().format(DateTimeFormatter.ofPattern(format));
            jsonObject2.put("product", format2);
            jsonArray.add(jsonObject2);

            List<String> list = new ArrayList<>();
            list.add("product");
            list.add("data1");
            list.add("data2");
            JSONObject jsonObjectAll = new JSONObject();
            jsonObjectAll.put("source", jsonArray);
            jsonObjectAll.put("dimensions", list);
            JSONObject jsonObject3 = new JSONObject();
            jsonObject3.put("code", 200);
            jsonObject3.put("data", jsonObjectAll);

            redisTemplate.opsForValue().set("ceshi5", jsonObject3, 999999, TimeUnit.SECONDS);
            return JSONObject.parseObject(JSON.toJSONString(redisTemplate.opsForValue().get("ceshi5")));
        }


    }

    private void saveJson(JSONObject jsonObject, int num, int num2, String format) {
        jsonObject.put("data1", num);
        jsonObject.put("data2", num2);
        String format2 = LocalDateTime.now().format(DateTimeFormatter.ofPattern(format));
        jsonObject.put("product", format2);
    }

    //此处可对username与password进行任意约定加密与数据库中储存的加密数据对比判断账号密码是否正确
    @Override
    public boolean login(SysUser user) {
        String username = user.getUsername();
        String password = user.getPassword();
        if (username.equals("king") && password.equals("123")) {
            return true;
        }
        return false;
    }

    @Override
    public List<SysUser> getList() {
        SysUser user1 = new SysUser("king1", "12345");
        SysUser user2 = new SysUser("king2", "12345");
        SysUser user3 = new SysUser("king3", "12345");
        List<SysUser> list = new ArrayList<>();
        list.add(user1);
        list.add(user2);
        list.add(user3);
        return list;
    }

    @Override
    public void test() {
        log.info(ids);
//        log.info("集合int={}",listInt);
        log.info("集合str={}", listStr);
        log.info("转str={}", listStr.toString());
    }


    @Override
    public void callTestStart(String orderId) {
        task.add(orderId);
    }

    @Override
    public void callTestStop(String orderId) {
        task.stop(orderId);
    }

    @Override
    public void testAop() {
        System.out.println("方法执行中");
    }

    @Override
    public void mybatisBatch() throws Exception {
        List<MybatisBatch> list = new ArrayList<>();
        for (int i = 0; i < 10000; i++) {
            MybatisBatch mybatisBatch = new MybatisBatch();
            mybatisBatch.setName("姓名" + i);
            mybatisBatch.setPhone("12345678911");
            list.add(mybatisBatch);
        }
        log.info("开始时间戳" + System.currentTimeMillis());
//        MybatisBatchUtils.insertBatch(list); //执行时间不到一秒

//        for (MybatisBatch item : list) {  //执行时间大约15秒
//            mybatisBatchDao.batchInsert(item);
//        }

        MybatisBatchUtils1 mybatisBatchUtils1=new MybatisBatchUtils1();
        mybatisBatchUtils1.batchUpdateOrInsert(list, MybatisBatchDao.class, (item, demo) -> demo.batchInsert(item));
        log.info("结束时间戳" + System.currentTimeMillis());
    }


    @Async("customExecutor")
    public void performTaskWithPool() {
        log.info("异步执行");
        for (int x = 0; x < 900000000; x++) {
            if (x % 10 == 0) {
                x = x + 2;
            }
        }
    }
}