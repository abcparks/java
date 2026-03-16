package cn.alex.memorymodel;

import java.util.HashSet;
import java.util.Set;

/**
 * Created by WCY on 2022/6/30
 */
public class VolatileSerialTest {
    static int x, y, a, b;

    /*
        指令重排原则
        as-if-serial: 不管怎么排序, 保证单线程运行结果不能出错
        happens-before:
            程序顺序原则, 锁原则, volatile原则
     */

    public static void main(String[] args) throws InterruptedException {
        Set<String> resultSet = new HashSet<>();

        for (int i = 0; i < 100000; i++) {
            x = 0;
            y = 0;
            a = 0;
            b = 0;
            Thread one = new Thread(() -> {
                a = y;
                x = 1;
            });

            Thread two = new Thread(() -> {
                b = x;
                y = 1;
            });

            one.start();
            two.start();
            one.join();
            two.join();

            // 正常情况, 其它情况指令重排导致
            // 0 1 1 1
            // 1 0 1 1
            resultSet.add("a=" + a + ", b=" + b + ", x=" + x + ", y=" + y);
        }

        resultSet.forEach(System.out::println);
    }
}
