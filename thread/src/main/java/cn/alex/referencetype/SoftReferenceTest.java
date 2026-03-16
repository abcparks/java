package cn.alex.referencetype;

import java.lang.ref.SoftReference;

/**
 * Created by WCY on 2022/6/30
 */
public class SoftReferenceTest {
    // -Xmx20m 设置最大堆内存20m

    // 强 软 弱 虚
    public static void main(String[] args) {

        // 软引用对象, gc不会直接被回收, 当内存不够时进行回收
        SoftReference<byte[]> softReference = new SoftReference<>(new byte[10 * 1024 * 1024]);
        //byte[] bytes = softReference.get(); // 可达性分析, 有引用指向对象, gc不会回收
        System.out.println(softReference.get());
        //System.gc(); // 虚拟机内部会调用

        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println(softReference.get());
        byte[] bytes2 = new byte[10 * 1024 * 1024];
        System.out.println(softReference.get());
    }
}
