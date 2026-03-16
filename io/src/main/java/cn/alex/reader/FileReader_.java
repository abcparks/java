package cn.alex.reader;

import cn.alex.util.resource.ResourceUtil;

import java.io.FileReader;
import java.io.IOException;

/**
 * Created by WCY on 2022/6/23
 */
public class FileReader_ {

    // 父目录
    private static final String parent = ResourceUtil.getClassPath("io");

    public static void main(String[] args) {
        // 方式一
        //int read;
        //// fileReader.read() 从该输入流读取一个字符, 如果到达文件末尾返回-1
        //try (FileReader fileReader = new FileReader(parent + "story.txt")) {
        //    while ((read = fileReader.read()) != -1) {
        //        System.out.print((char) read);
        //    }
        //} catch (IOException e) {
        //    e.printStackTrace();
        //}

        // 方式二
        int read;
        char[] chars = new char[256];
        // fileReader.read(chars) 从该输入流读取字符到char数组, 返回读取的字符数, 如果到达文件末尾返回-1
        try (FileReader fileReader = new FileReader(parent + "story.txt")) {
            while ((read = fileReader.read(chars)) != -1) {
                System.out.print(new String(chars, 0, read));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
