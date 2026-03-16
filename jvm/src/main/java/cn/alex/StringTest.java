package cn.alex;

/**
 * Created by WCY on 2022/6/17
 */
public class StringTest {
    public static void main(String[] args) throws ClassNotFoundException {
        // ClassLoader loadClass 双亲委派机制
        ClassLoader classLoader = ClassLoader.getSystemClassLoader();
        classLoader.loadClass("java.lang.String");

        // 沙箱安全机制, 保护java核心源代码

        // java中表示两个类对象是否为同一个类两个必要条件
        // 1 类的全限定类名必须一致
        // 2 加载这个类的ClassLoader必须相同
    }
}
