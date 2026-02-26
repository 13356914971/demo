package com.ljcds.demo.utils;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class MyAspect {
    @Before("execution(* com.ljcds.demo.service.DemoService*.*(..))")
    public void beforeMethod(JoinPoint joinPoint) {
        // 前置通知的逻辑
        System.out.println("方法执行前：" + joinPoint.getSignature().getName());
    }


    @After("execution(* com.ljcds.demo.service.DemoService*.*(..))")
    public void afterMethod(JoinPoint joinPoint) {
        // 后置通知的逻辑
        System.out.println("方法执行后：" + joinPoint.getSignature().getName());
    }
}