package cn.alex.memorymodel;

/**
 * Created by WCY on 2022/6/30
 */
public class VolatileVisibilityTest {

    private static boolean flag = true;
    // 使用volatile关键字修饰的共享变量, 每次线程使用之前都会重新从主内存中重新读取最新的值
    //private static volatile boolean flag = true;
    // 工作内存(缓存) 主存

    public static void main(String[] args) {
        new Thread(() -> {
            while (flag) {

            }
            System.out.println("线程结束了");
        }).start();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        new Thread(() -> {
            flag = false;
        }).start();

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println(flag);
    }
}
