package cn.alex.threadpool;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/**
 * Created by WCY on 2022/7/5
 */
public class ThreadPoolTest {
    public static void main(String[] args) {
        //ExecutorService threadPool = Executors.newFixedThreadPool(3);
        //threadPool.shutdown();

        /*
            threadPool.execute(Runnable);
            threadPool.submit(Callable);
         */

        /*
           int corePoolSize                     核心线程数
           int maximumPoolSize                  最大线程数
           long keepAliveTime                   最大空闲时间
           TimeUnit unit                        时间单位
           BlockingQueue<Runnable> workQueue    阻塞队列
           ThreadFactory threadFactory          线程工厂
           RejectedExecutionHandler handler     拒绝策略
         */
        ThreadPoolExecutor executor = new ThreadPoolExecutor(2, 4, 10, TimeUnit.MILLISECONDS, new ArrayBlockingQueue<>(2),
                new ThreadFactory() {
                    @Override
                    public Thread newThread(Runnable r) {
                        Thread thread = new Thread(r);
                        thread.setName("abc");
                        return thread;
                    }
                }, new ThreadPoolExecutor.AbortPolicy());

        executor.execute(() -> {
            for (int i = 0; i < 10; i++) {
                System.out.println(i);
            }
        });

        executor.shutdown();

        // 正数的补码等于源码, 负数的补码 = 源码+1 再取反, 计算机存储补码, 位运算也是根据补码进行计算
        System.out.println(0b11111111111111111111111111111111); // -1 (0b表示二进制)
        System.out.println(0b10000000000000000000000000000000); // -2147483648

        System.out.println(-1 << 29); // 11100000000000000000000000000000 左移29位, 右边补0

        //11111111111111111111111111111111
        //10100000000000000000000000000000

        /*
            // 是一个int类型的数值, 表达两个状态, 1 声明当前线程池的状态 2 声明线程线程数
            // 高三位: 线程池状态 低29位: 线程池中线程个数
            private final AtomicInteger ctl = new AtomicInteger(ctlOf(RUNNING, 0));
            private static final int COUNT_BITS = Integer.SIZE - 3; // 29 方便后面计算
            private static final int CAPACITY   = (1 << COUNT_BITS) - 1; // 通过位运算算出最大容量

            // 线程池状态
            private static final int RUNNING    = -1 << COUNT_BITS; 111代表线程池为RUNNING状态, 线程池正常接收任务
            private static final int SHUTDOWN   =  0 << COUNT_BITS; 000代表线程池为SHUTDOWN状态, 不接收新任务, 但是内部还会处理阻塞队列中的任务, 正在进行的任务也正常处理
            private static final int STOP       =  1 << COUNT_BITS; 001代表线程池为STOP状态, 不接收新任务, 也不处理阻塞队列中的任务, 同时会中断正在执行的任务
            private static final int TIDYING    =  2 << COUNT_BITS; 010代表线程池为TIDYING状态,
            private static final int TERMINATED =  3 << COUNT_BITS; 011代表线程池为TERMINATED状态,

            // Packing and unpacking ctl
            private static int runStateOf(int c)     { return c & ~CAPACITY; }
            private static int workerCountOf(int c)  { return c & CAPACITY; }
            private static int ctlOf(int rs, int wc) { return rs | wc; }
         */

        System.out.println(1 << 29);
        System.out.println(2 | 2);

    }
}
