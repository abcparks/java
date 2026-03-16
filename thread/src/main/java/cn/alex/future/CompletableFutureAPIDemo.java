package cn.alex.future;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Created by WCY on 2022/7/7
 */
public class CompletableFutureAPIDemo {
    public static void main(String[] args) throws Exception {
        CompletableFuture<String> completableFuture = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return "abc";
        });

        //System.out.println(completableFuture.get()); // 不见不散
        //System.out.println(completableFuture.get(2, TimeUnit.SECONDS)); // 只等两秒, 超时TimeoutException

        //System.out.println(completableFuture.getNow("now")); // 直接获取, 如果完成返回结果, 没有完成返回设置结果, 完成后调用结果未变
        //System.out.println(completableFuture.get());

        //System.out.println(completableFuture.complete("complete")); // 直接获取, 如果完成返回结果, 没有完成设置结果返回设置状态, 完成后调用结果已变
        //System.out.println(completableFuture.get());

        ExecutorService threadPool = Executors.newFixedThreadPool(3);
        //thenApply(threadPool);
        //handle(threadPool);
        //thenAccept(threadPool);
        //thenRun(threadPool);
        //applyToEither(threadPool);
        thenCombine(threadPool);
        threadPool.shutdown();
    }

    // 由于存在依赖关系, 当前步骤出现异常, 不走下一步
    public static void thenApply(ExecutorService threadPool) {
        CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return 1;
        }, threadPool).thenApply(v -> {
            int i = 1 / 0;
            return v + 2;
        }).thenApply(v -> {
            System.out.println("继续走");
            return v + 3;
        }).whenComplete((v, e) -> {
            if (e == null) {
                System.out.println("计算结果: " + v);
            }
        }).exceptionally(e -> {
            e.printStackTrace();
            return null;
        });
    }

    // 由于存在依赖关系, 当前步骤出现异常, 继续下一步
    public static void handle(ExecutorService threadPool) {
        CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return 1;
        }, threadPool).handle((v, e) -> {
            int i = 1 / 0;
            return v + 2;
        }).handle((v, e) -> {
            System.out.println("继续走");
            return v + 3;
        }).whenComplete((v, e) -> {
            if (e == null) {
                System.out.println("计算结果: " + v);
            }
        }).exceptionally(e -> {
            e.printStackTrace();
            return null;
        });
    }

    // 消费处理无返回值
    public static void thenAccept(ExecutorService threadPool) {
        CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return 1;
        }, threadPool).thenAccept((v) -> {
            //int i = 1 / 0;
            System.out.println(v);
        }).exceptionally(e -> {
            e.printStackTrace();
            return null;
        });
    }

    public static void thenRun(ExecutorService threadPool) {
        CompletableFuture.supplyAsync(() -> {
            return 123;
        }, threadPool).whenComplete((v, e) -> {
            if (e == null) {
                System.out.println(v);
            }
        }).thenRun(() -> {
            System.out.println("Hello world!");
        });
    }

    public static void applyToEither(ExecutorService threadPool) {
        CompletableFuture<String> completableFutureA = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return "A";
        }, threadPool);

        CompletableFuture<String> completableFutureB = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return "B";
        }, threadPool);

        completableFutureA.applyToEither(completableFutureB, (v) -> v).whenComplete((v, e) -> {
            System.out.println(v);
        });
    }

    public static void thenCombine(ExecutorService threadPool) {
        CompletableFuture<String> completableFutureA = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return "A";
        }, threadPool);

        CompletableFuture<String> completableFutureB = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return "B";
        }, threadPool);

        completableFutureA.thenCombine(completableFutureB, (A, B) -> {
            return A + B;
        }).whenComplete((v, e) -> {
            System.out.println(v);
        });
    }
}
