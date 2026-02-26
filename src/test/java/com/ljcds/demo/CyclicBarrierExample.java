package com.ljcds.demo;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

class Worker implements Runnable {
    private final CyclicBarrier barrier;

    public Worker(CyclicBarrier barrier) {
        this.barrier = barrier;
    }

    @Override
    public void run() {
        try {
            System.out.println(Thread.currentThread().getName() + " is working...");
            // 模拟线程的工作
            Thread.sleep((long) (Math.random() * 1000));
            System.out.println(Thread.currentThread().getName() + " has reached the barrier.");
            // 线程到达屏障点，等待其他线程
            barrier.await();
            System.out.println(Thread.currentThread().getName() + " continues after the barrier.");
        } catch (InterruptedException | BrokenBarrierException e) {
            e.printStackTrace();
        }
    }
}

public class CyclicBarrierExample {
    public static void main(String[] args) {
        // 创建一个 CyclicBarrier 对象，指定需要等待的线程数量为 3
        CyclicBarrier barrier = new CyclicBarrier(3, () -> {
            System.out.println("All threads have reached the barrier. Starting the next phase...");
        });

        // 创建并启动 3 个线程
        for (int i = 0; i < 3; i++) {
            Thread thread = new Thread(new Worker(barrier), "Worker-" + (i + 1));
            thread.start();
        }
    }
}