package cn.alex.future;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/**
 * Created by WCY on 2022/7/1
 */
public class FutureTest {

    public static void main(String[] args) throws Exception {
        // callable
        FutureTask<Object> callableFutureTask = new FutureTask<>(new MyThread());
        // runnable
        FutureTask<Object> runnableFutureTask = new FutureTask<>(() -> {
            System.out.println("Hello World!");
        }, null);

        Thread thread = new Thread(callableFutureTask);
        thread.start();

        /*
            // 轮询是否完成
            while(callableFutureTask.isDone()) {
                Object result = callableFutureTask.get();
            }
         */
        Object result = callableFutureTask.get(); // 如果传入runnable接口实现, 由于没有返回值, 会一直死循环
        System.out.println("result = " + result);
    }
}

class MyThread implements Callable<Object> {
    @Override
    public Object call() throws Exception {
        System.out.println("纸上得来终觉浅, 绝知此事要躬行!");
        return "Callable";
    }
}
