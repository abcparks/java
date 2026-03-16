package cn.alex.inputstream;

import cn.alex.util.resource.ResourceUtil;
import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;

/**
 * Created by WCY on 2022/6/20
 */
public class FileInputStream_ {

    // 父目录
    private static final String parent = ResourceUtil.getClassPath();

    public static void main(String[] args) {
    }

    @Test
    public void readFile() {
        //ByteArrayOutputStream bos = ResourceUtil.getOutputStream("");
        ByteArrayOutputStream bos = ResourceUtil.getOutputStream("a.txt");
        String str = bos.toString();
        System.out.println("str = " + str);

        // 创建FileInputStream对象, 用于读取文件
        // 方式一
        //try (FileInputStream fileInputStream = new FileInputStream(parent + "hello.txt")) {
        //    int read;
        //    // fileInputStream.read() 从该输入流读取一个字节, 如果到达文件末尾返回-1
        //    while ((read = fileInputStream.read()) != -1) {
        //        System.out.println((char) read + " " + read);
        //    }
        //} catch (IOException e) {
        //    e.printStackTrace();
        //}

        // 方式二
        try (FileInputStream fileInputStream = new FileInputStream(parent + "hello.txt")) {
            int read;
            byte[] bs = new byte[8];
            // fileInputStream.read(bs) 从该输入流读取字节到byte数组, 返回读取的字节数, 如果到达文件末尾返回-1
            while ((read = fileInputStream.read(bs)) != -1) {
                System.out.println(read + " " + new String(bs, 0, read));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
