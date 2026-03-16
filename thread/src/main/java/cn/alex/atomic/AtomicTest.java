package cn.alex.atomic;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Created by WCY on 2022/7/4
 */
public class AtomicTest {

    public static void main(String[] args) {

        add();

    }

    private static AtomicInteger i = new AtomicInteger(0);

    public static int add() {
        i.compareAndSet(3, 5);
        return i.addAndGet(1);
    }

}
