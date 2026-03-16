package cn.alex.future;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Created by WCY on 2022/7/1
 */
public class CompletableFutureTest {
    public static void main(String[] args) throws Exception {
        // 无返回值
        ExecutorService threadPool = Executors.newFixedThreadPool(2);
        CompletableFuture<Void> completableFuture = CompletableFuture.runAsync(() -> {
            // ForkJoinPool.commonPool-worker-1 默认线程池
            System.out.println(Thread.currentThread().getName());
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("runAsync");
        }, threadPool);
        System.out.println(completableFuture.get());
        threadPool.shutdown();

        // 有返回值
        completable();
    }

    private static void completable() throws Exception {
        ExecutorService threadPool = Executors.newFixedThreadPool(2);
        CompletableFuture<Object> completableFuture = CompletableFuture.supplyAsync(() -> {
            // ForkJoinPool.commonPool-worker-1 默认线程池
            System.out.println(Thread.currentThread().getName());
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("supplyAsync");
            return "Hello World!";
        }, threadPool);
        System.out.println(completableFuture.get());
        threadPool.shutdown();
    }

}
