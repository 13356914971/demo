package com.ljcds.demo;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

public class ReentrantLockExample {
    private ReentrantLock lock = new ReentrantLock();

    public void someMethod() {
        lock.lock();
        try {
            System.out.println("线程 " + Thread.currentThread().getName() + " 获取到锁，正在执行临界区代码");
        } finally {
            lock.unlock();
            System.out.println("线程 " + Thread.currentThread().getName() + " 释放了锁");
        }
    }

    public void someInterruptibleMethod() {
        try {
            lock.lockInterruptibly();
            try {
                System.out.println("线程 " + Thread.currentThread().getName() + " 通过可中断方式获取到锁，正在执行临界区代码");
            } finally {
                lock.unlock();
            }
        } catch (InterruptedException e) {
            System.out.println("线程 " + Thread.currentThread().getName() + " 在获取锁时被中断");
            Thread.currentThread().interrupt();
        }
    }

    public void tryLockMethod() {
        if (lock.tryLock()) {
            try {
                System.out.println("线程 " + Thread.currentThread().getName() + " 通过tryLock获取到锁，正在执行临界区代码");
            } finally {
                lock.unlock();
            }
        } else {
            System.out.println("线程 " + Thread.currentThread().getName() + " 尝试获取锁失败");
        }
    }

    public void tryLockWithTimeoutMethod() {
        try {
            if (lock.tryLock(5, TimeUnit.SECONDS)) {
                try {
                    System.out.println("线程 " + Thread.currentThread().getName() + " 在5秒内获取到锁，正在执行临界区代码");
                } finally {
                    lock.unlock();
                }
            } else {
                System.out.println("线程 " + Thread.currentThread().getName() + " 在5秒内未能获取到锁");
            }
        } catch (InterruptedException e) {
            System.out.println("线程 " + Thread.currentThread().getName() + " 在尝试获取锁时被中断");
            Thread.currentThread().interrupt();
        }
    }

    public static void main(String[] args) {
        ReentrantLockExample example = new ReentrantLockExample();
        Thread someMethod = new Thread(() -> example.someMethod());
        Thread someInterruptibleMethod = new Thread(() -> example.someInterruptibleMethod());
        Thread tryLockMethod = new Thread(() -> example.tryLockMethod());
        Thread tryLockWithTimeoutMethod = new Thread(() -> example.tryLockWithTimeoutMethod());

        // someMethod 首先获取到了锁
        someMethod.start();
        // someInterruptibleMethod 获取锁失败的原因是  someMethod获取的锁还没有被释放
        someInterruptibleMethod.start();
        // someInterruptibleMethod 可被此方法中断获取不到锁
//        someInterruptibleMethod.interrupt();
        tryLockMethod.start();
        //tryLockWithTimeoutMethod设置xx秒内上面的线程执行完代码并释放了锁之后才能获取到锁
        tryLockWithTimeoutMethod.start();
    }
}