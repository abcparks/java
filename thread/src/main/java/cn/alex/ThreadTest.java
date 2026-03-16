package cn.alex;

/**
 * Created by WCY on 2022/6/30
 */
public class ThreadTest {
    public static void main(String[] args) {
        System.out.println(Thread.currentThread().getName());
        Dog dog = new Dog();
        dog.start();

        //Thread cat = new Thread(new Cat());
        //cat.start();

        // 子类继承Thread, 重写了run()方法, start0() 调用的子类重写的run()
        // new Thread(new Runnable()), start0()调用的Thread自带的run(), Thread run()再调用target中的run()
    }
}

class Dog extends Thread {
    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName() + " 小狗汪汪叫");
    }
}

class Cat implements Runnable {

    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName() + " 小猫喵喵叫");
    }
}
