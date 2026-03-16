package cn.alex;

import cn.alex.domain.Person;

/**
 * Created by WCY on 2022/6/30
 */
public class ThreadLocalTest {
    public static ThreadLocal<Person> threadLocal = new ThreadLocal<>();

    /*
        Thread内部维护ThreadLocal.ThreadLocalMap, key为ThreadLocal实例, value为存入的值
        同个ThreadLocal实例可以多个Thread使用
     */

    /*
        ThreadLocal内存泄漏的原因
        ThreadLocalMap使用ThreadLocal的弱引用作为key, 如果一个ThreadLocal不存在外部强引用时, Key(ThreadLocal)势必会被GC回收,
        这样就会导致ThreadLocalMap中key为null,  而value还存在着强引用, 只有thead线程退出以后,value的强引用链条才会断掉
        但如果当前线程再迟迟不结束的话, 这些key为null的Entry的value就会一直存在一条强引用链:
        Thread Ref -> Thread -> ThreadLocalMap -> Entry -> value
        永远无法回收, 造成内存泄漏
     */
    public static void main(String[] args) {
        new Thread(() -> {
            threadLocal.set(new Person("一五", 3));

            Person person = threadLocal.get();
            System.out.println("person = " + person);
            //threadLocal.remove();
        }).start();

        new Thread(() -> {
            threadLocal.set(new Person("二五", 5));

            Person person = threadLocal.get();
            System.out.println("person = " + person);
        }).start();
    }
}
