package cn.alex.file;

import cn.alex.util.resource.ResourceUtil;

import java.io.File;
import java.io.IOException;

/**
 * Created by WCY on 2022/6/18
 */
public class FileCreate {

    // 父目录
    private static final String parent = ResourceUtil.getClassPath("io");

    public static void main(String[] args) throws IOException {
        create01();
        create02();
        create03();
    }

    // 方式一 new File(String pathname)
    public static void create01() throws IOException {
        String filePath = parent + "news1.txt";
        File file = new File(filePath);
        file.createNewFile();
    }

    // 方式二 new File(String parent, String child)
    public static void create02() throws IOException {
        String filePath = "news2.txt";
        File file = new File(parent, filePath);
        file.createNewFile();
    }

    // 方式三 new File(File parent, String child)
    public static void create03() throws IOException {
        String filePath = "news3.txt";
        File file = new File(new File(parent), filePath);
        file.createNewFile();
    }
}
