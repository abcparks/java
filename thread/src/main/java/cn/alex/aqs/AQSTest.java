package cn.alex.aqs;

import sun.misc.Unsafe;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Created by WCY on 2022/7/4
 */
class Father {
    public Integer age;

    protected void say() {
        System.out.println(this); // cn.alex.aqs.son@29453f44
    }
}

class Son extends Father {

    public void tell() {
        System.out.println("tell");
    }
}

public class AQSTest {

    public static void main(String[] args) throws Exception {
        List<String> list = new ArrayList<>();
        list.addAll(new ArrayList<>());

        Son son = new Son();
        son.say();

        Unsafe unsafe = createUnsafe();

        AtomicInteger atomicInteger = new AtomicInteger(10);
        Father father = new Father();
        int age = father.age = 18;
        long offset = unsafe.objectFieldOffset(Father.class.getDeclaredField("age"));
        //unsafe.compareAndSwapInt(father, offset, 19, 1);
        unsafe.compareAndSwapObject(father, offset, 18, new Son());
        System.out.println(father.age);

        Class<?> clazz = father.age.getClass();
        Method method = clazz.getDeclaredMethod("tell");
        method.invoke(father.age);

        System.out.println(unsafe.compareAndSwapInt(new AQSTest(), 16, 0, -1));

        ReentrantLock lock = new ReentrantLock();
        lock.lock();
        try {

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            lock.unlock();
        }
    }

    public static Unsafe createUnsafe() {
        try {
            Class<?> unsafeClass = Class.forName("sun.misc.Unsafe");
            Field field = unsafeClass.getDeclaredField("theUnsafe");
            field.setAccessible(true);
            return (Unsafe) field.get(null);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

}
