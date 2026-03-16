package cn.alex.outputstream;

import cn.alex.domain.Dog;
import cn.alex.util.resource.ResourceUtil;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

/**
 * Created by WCY on 2022/6/24
 */
public class ObjectOutputStream_ {

    // 父目录
    private static final String parent = ResourceUtil.getClassPath("io");

    public static void main(String[] args) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(parent + "object"))) {
            oos.writeInt(12);
            oos.writeLong(123456L);
            oos.writeDouble(250.940D);
            oos.writeObject(new Dog());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
