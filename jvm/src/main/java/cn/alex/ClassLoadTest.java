package cn.alex;

import com.sun.net.ssl.internal.ssl.Provider;
import sun.misc.Launcher;
import sun.security.ec.CurveDB;

import java.net.URL;

/**
 * Created by WCY on 2022/6/17
 */
public class ClassLoadTest {
    public static void main(String[] args) {
        // 获取系统类加载器
        ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
        System.out.println(systemClassLoader);

        // 获取其上层, 扩展类加载器
        ClassLoader extClassLoader = systemClassLoader.getParent();
        System.out.println(extClassLoader);

        // 获取其上层, 引导类加载器
        ClassLoader bootstrapClassLoader = extClassLoader.getParent();
        System.out.println(bootstrapClassLoader); // null 获取不到

        // 对于用户自定义类来说, 默认使用系统类加载器来加载
        ClassLoader classLoader = ClassLoadTest.class.getClassLoader();
        System.out.println(classLoader);

        // String类引导类加载器进行加载 --> java核心类库都是使用引导类加载器进行加载的
        ClassLoader strClassLoader = String.class.getClassLoader();
        System.out.println(strClassLoader); // null

        // 加载器加载路径
        printClassLoaderPath();

        // 加载类方式
        try {
            // 1
            classLoader = Class.forName("java.lang.String").getClassLoader();
            System.out.println(classLoader); // null 引导类加载器

            // 2
            classLoader = Thread.currentThread().getContextClassLoader();
            System.out.println(classLoader); // sun.misc.Launcher$AppClassLoader@18b4aac2 当前类同一个加载器

            // 3
            classLoader = ClassLoader.getSystemClassLoader().getParent();
            System.out.println(classLoader); // sun.misc.Launcher$ExtClassLoader@7ea987ac 扩展类加载器
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    // 加载器加载路径
    public static void printClassLoaderPath() {
        System.out.println("--------启动类加载器--------");
        URL[] urLs = Launcher.getBootstrapClassPath().getURLs();
        for (URL urL : urLs) {
            System.out.println(urL);
        }
        // 从上面路径随意选择一个类, 来看看它的类加载器是什么
        // D:\study\jdk\jre\lib\jsse\com\sun\net\ssl\internal\ssl
        ClassLoader classLoader = Provider.class.getClassLoader();
        System.out.println(classLoader); // null 引导类加载器

        System.out.println("--------扩展类加载器--------");
        String property = System.getProperty("java.ext.dirs");
        for (String path : property.split(";")) {
            System.out.println(path);
        }

        // D:\study\jdk\jre\lib\ext\sunec\sun\security\ec
        classLoader = CurveDB.class.getClassLoader();
        System.out.println(classLoader); // 扩展类加载器 sun.misc.Launcher$ExtClassLoader@4554617c
    }
}
