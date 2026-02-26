package com.ljcds.demo.utils;


import lombok.extern.slf4j.Slf4j;

import org.springframework.context.annotation.Configuration;

import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ScheduledFuture;

/**
 * 定时任务推送实现类
 *
 * @author:syn
 * @date:2022年11月29日 下午5:29:43
 */
@Slf4j
@Configuration // 1.主要用于标记配置类，兼备Component的效果。
@EnableScheduling // 2.开启定时任务
public class DynamicScheduleTask {

    // 1分钟
    private final Long PERIOD = 60000L;

    /**
     * 以下两个都是线程安全的集合类。
     */
    public Map<String, ScheduledFuture<?>> taskMap = new ConcurrentHashMap<>();

    private final ThreadPoolTaskScheduler syncScheduler;

    public DynamicScheduleTask(ThreadPoolTaskScheduler syncScheduler) {
        this.syncScheduler = syncScheduler;
    }

    public DynamicScheduleTask() {
        this.syncScheduler = new ThreadPoolTaskScheduler();
    }

    /**
     * 添加一个动态任务
     *
     * @return
     */
    public void add(String orderId) {
        // 此处的逻辑是 ，如果当前已经有这个名字的任务存在，先删除之前的，再添加现在的。（即重复就覆盖）
//        if (null != taskMap.get(orderId)) {
//            stop(orderId);
//            log.info("停止后的syncScheduler数量={}",syncScheduler.getActiveCount());
//        }
        // schedule :调度给定的Runnable ，在指定的执行时间调用它。
        // 一旦调度程序关闭或返回的ScheduledFuture被取消，执行将结束。
        // 参数：
        // 任务 – 触发器触发时执行的 Runnable
        // startTime – 任务所需的执行时间（如果这是过去，则任务将立即执行，即尽快执行）
        syncScheduler.initialize();
        log.info("初始化后的syncScheduler数量={}", syncScheduler.getActiveCount());
        ScheduledFuture<?> schedule = syncScheduler.scheduleAtFixedRate(getRunnable(orderId),
                PERIOD);

        log.info("添加完定时任务后的syncScheduler数量={}", syncScheduler.getActiveCount());
        taskMap.put(orderId, schedule);
        log.info("定时任务数量={}", taskMap.size());
    }


    /**
     * 运行任务
     *
     * @return
     */
    public Runnable getRunnable(String orderId) {
        return () -> {
            log.info("---动态定时任务运行---");
            log.info("---end--------");
        };
    }


    /**
     * 停止任务
     *
     * @param name
     * @return
     */
    public Boolean stop(String name) {
        log.info("停止定时任务={}", name);
        if (null == taskMap.get(name)) {
            return false;
        }
        ScheduledFuture<?> scheduledFuture = taskMap.get(name);
        scheduledFuture.cancel(true);
        taskMap.remove(name);
        return true;
    }
}
