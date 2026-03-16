package cn.alex;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Created by WCY on 2022/6/17
 */
public class StackErrorTest {
    // Java SE Tools and Commands Reference
    // https://docs.oracle.com/en/java/javase/11/tools/tools-and-command-reference.html

    public static int count = 1;

    public static void main(String[] args) {
        //  默认情况 count = 9889
        // 设置栈内存大小 -Xss256k count = 2278
        System.out.println(count++);
        main(args); // StackOverflowError

        final int capacity = 2;

        // 整个map加锁, 并发低
        LinkedHashMap<String, String> map = new LinkedHashMap<String, String>(capacity, 0.75f, true) {
            private static final long serialVersionUID = -8717133622842402241L;

            @Override
            protected boolean removeEldestEntry(Map.Entry eldest) {
                return this.size() > capacity;
            }
        };

        ConcurrentHashMap<String, Object> concurrentHashMap = new ConcurrentHashMap<>();
        concurrentHashMap.put("", "");

        Map<String, String> synchronizedMap = Collections.synchronizedMap(map);

        //ConcurrentLinkedDeque


    }
}
