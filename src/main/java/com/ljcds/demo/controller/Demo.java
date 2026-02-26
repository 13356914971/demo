package com.ljcds.demo.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.ljcds.demo.entity.SysUser;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Value;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.UUID;

/**
 * @author: syn
 * @create: 2023/2/9 0009
 * @Description:
 * @FileName: Demo
 * @History:
 * @自定义内容：
 */
@Slf4j
public class Demo {

    public static void main(String[] args) {

//
//        String a="g4";
//
//        String g = a.replace("g", "");
//        String s="";
//        for (int i=1;i<=Integer.parseInt(g);i++){
//            if (i==Integer.parseInt(g)){
//                s+=i;
//            }else {
//                s+=i+",";
//            }
//        }
//        System.out.println(s);
//        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//        Calendar beforeTime = Calendar.getInstance();
//        beforeTime.add(Calendar.MINUTE, -1);// 3分钟之前的时间
//        Date beforeD = beforeTime.getTime();
//        String time = sdf.format(beforeD);
//        System.out.println(time);


//        String time = "";
//            SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//            Calendar cal = Calendar.getInstance();
//            try {
//                Date date = format.parse("2023-04-08 10:47:50");
//                cal.setTime(date);
//                time = getTime(cal, 1);//本直播间最后创建时间加一分钟
//            } catch (ParseException e) {
//                e.printStackTrace();
//            }
//        System.out.println(time);

//        SysUser sysUser=new SysUser();
//        sysUser.setUsername("123");
//        System.out.println(JSON.toJSONString(sysUser));
//        String format = "HH:mm";
//        String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern(format));
//        System.out.println(time);
        LocalDateTime now = LocalDateTime.now();
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        LocalDateTime now1 = LocalDateTime.now();
        Duration duration = Duration.between(now, now1);
        log.info("分公司邀约排名耗时豪秒数={}", duration.toMillis());
    }

    private static String getTime(Calendar calendar, Integer minute) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        calendar.add(Calendar.MINUTE, minute);
        Date beforeD = calendar.getTime();
        return sdf.format(beforeD);
    }
}