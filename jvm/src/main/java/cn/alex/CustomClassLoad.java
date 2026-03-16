package cn.alex;

import lombok.extern.slf4j.Slf4j;

import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;

/**
 * Created by WCY on 2022/6/17
 */
@Slf4j
public class CustomClassLoad extends ClassLoader {
    // URLClassLoader
    @Override
    protected Class<?> findClass(String name) throws ClassNotFoundException {
        try {
            byte[] result = getClassFromCustomPath(name);
            if (result == null) {
                throw new FileNotFoundException();
            } else {
                return defineClass(name, result, 0, result.length);
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        return super.findClass(name);
    }

    @Override
    protected Class<?> loadClass(String name, boolean resolve) throws ClassNotFoundException {
        Class<?> clazz = super.loadClass(name, resolve);
        return clazz;
    }

    // 获取字节流
    public byte[] getClassFromCustomPath(String name) {
        System.out.println("全限定类名: " + name);
        String[] split = name.split("\\.");
        String path = split[split.length - 1] + ".class";
        // 自定义路径, 加载指定类
        InputStream inputStream = getClass().getClassLoader().getResourceAsStream(path);
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        byte[] bs = new byte[1024];
        int len;
        try {
            while ((len = inputStream.read(bs)) != -1) {
                outputStream.write(bs, 0, len);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return outputStream.toByteArray();
    }

    public static void main(String[] args) {
        CustomClassLoad customClassLoad = new CustomClassLoad();
        try {
            // name: fully qualified name of the desired class 全限定类名
            Class<?> clazz = Class.forName("cn.alex.User", true, customClassLoad);
            //Class<?> clazz = Class.forName("cn.yoyo.Person", true, customClassLoad);
            Object obj = clazz.newInstance();
            System.out.println(obj.getClass().getClassLoader()); // cn.alex.CustomClassLoad@45ee12a7
            System.out.println(customClassLoad.getParent());
            Field name = clazz.getDeclaredField("name");
            Field age = clazz.getDeclaredField("age");
            Field num = clazz.getDeclaredField("num");
            // 禁止Java语言访问检查
            name.setAccessible(true);
            age.setAccessible(true);
            num.setAccessible(true);

            log.info("name: {}, age: {}, num: {}", name.get(obj), age.get(obj), num.get(obj));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
