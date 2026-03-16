package cn.alex.referencetype;

import java.lang.ref.WeakReference;

/**
 * Created by WCY on 2022/6/30
 */
public class WeakReferenceTest {
    // 弱引用, 垃圾回收期进行回收时, 直接回收
    public static void main(String[] args) {
        WeakReference<M> weakReference = new WeakReference<>(new M());
        System.out.println(weakReference.get());
        System.gc();
        System.out.println(weakReference.get());
    }
}
