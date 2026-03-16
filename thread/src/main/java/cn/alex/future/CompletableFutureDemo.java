package cn.alex.future;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;

/**
 * Created by WCY on 2022/7/5
 */
public class CompletableFutureDemo {
    public static void main(String[] args) {
        List<String> mallList = Arrays.asList("jd", "taobao", "tmall", "dangdang", "wph", "pdd");
        ExecutorService threadPool = Executors.newCachedThreadPool();

        List<CompletableFuture<String>> completableFutureList = mallList.stream().map(
                mall -> CompletableFuture.supplyAsync(() -> {
                            return "商城: " + mall;
                        }, threadPool)
                        .whenComplete((v, e) -> {
                            if (v != null && v.contains("d")) {
                                System.out.println("completed: " + v);
                            }
                            int result = 1 / 0;
                        }).exceptionally(e -> {
                            e.printStackTrace();
                            return "fail";
                        })
        ).collect(Collectors.toList());

        completableFutureList.stream().map(CompletableFuture::join).forEach(System.out::println);
        threadPool.shutdown();
    }

}
