package cn.alex.future;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

/**
 * Created by WCY on 2022/7/1
 */
public class FutureThreadPoolTest {
    public static void main(String[] args) throws Exception {
        long start = System.currentTimeMillis();

        ExecutorService threadPool = Executors.newFixedThreadPool(3);
        FutureTask<Object> futureTask1 = new FutureTask<>(() -> {
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return "futureTask1";
        });
        threadPool.submit(futureTask1);

        FutureTask<Object> futureTask2 = new FutureTask<>(() -> {
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return "futureTask2";
        });
        threadPool.submit(futureTask2);

        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println(futureTask1.get());
        System.out.println(futureTask2.get());

        // 释放线程池
        threadPool.shutdown();

        long end = System.currentTimeMillis();

        System.out.println(end - start);
    }
}
