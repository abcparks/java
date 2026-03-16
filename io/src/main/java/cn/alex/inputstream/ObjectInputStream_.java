package cn.alex.inputstream;

import cn.alex.util.resource.ResourceUtil;

import java.io.FileInputStream;
import java.io.ObjectInputStream;

/**
 * Created by WCY on 2022/6/24
 */
public class ObjectInputStream_ {

    // 父目录
    private static final String parent = ResourceUtil.getClassPath("io");

    public static void main(String[] args) {
        try (ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream(parent + "object"))) {
            System.out.println(objectInputStream.readInt());
            System.out.println(objectInputStream.readLong());
            System.out.println(objectInputStream.readDouble());
            System.out.println(objectInputStream.readObject());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
