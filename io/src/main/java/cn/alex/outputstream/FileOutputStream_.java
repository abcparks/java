package cn.alex.outputstream;

import cn.alex.util.resource.ResourceUtil;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/**
 * Created by WCY on 2022/6/22
 */
public class FileOutputStream_ {

    // 父目录
    private static final String parent = ResourceUtil.getClassPath("io");

    public static void main(String[] args) {
        // append true 追加 false 覆盖
        try (FileOutputStream fos = new FileOutputStream(parent + "c.txt", true)) {
            fos.write(65);
            fos.write("你好呀".getBytes());
            fos.write("你好呀".getBytes(), 0, 1);
        } catch (IOException e) {
            e.printStackTrace();
        }
        copyFile();
    }

    // 文件复制
    public static void copyFile() {
        try (FileInputStream fis = new FileInputStream(parent + "img.jpg");
             FileOutputStream fos = new FileOutputStream(parent + "copy.jpg", true)) {
            int read;
            byte[] bs = new byte[1024];
            while ((read = fis.read(bs)) != -1) {
                fos.write(bs, 0, read);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
