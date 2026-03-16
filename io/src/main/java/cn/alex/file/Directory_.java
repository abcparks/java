package cn.alex.file;

import cn.alex.util.resource.ResourceUtil;
import org.junit.Test;

import java.io.File;

/**
 * Created by WCY on 2022/6/19
 */
public class Directory_ {

    // 父目录
    private static final String parent = ResourceUtil.getClassPath("");

    public static void main(String[] args) {

    }

    // 删除文件
    @Test
    public void deleteFile() {
        File file = new File(parent, "news1.txt");
        if (file.exists()) {
            boolean flag = file.delete();
            if (flag) {
                System.out.println("删除成功");
            } else {
                System.out.println("删除失败");
            }
        } else {
            System.out.println("该文件不存在");
        }
    }

    // 删除目录, 在java编程中, 目录也被当成文件
    @Test
    public void deleteDirectory() {
        String filePath = parent + "test";
        File file = new File(filePath);
        if (file.exists()) {
            boolean flag = file.delete();
            if (flag) {
                System.out.println("删除成功");
            } else {
                System.out.println("删除失败");
            }
        } else {
            System.out.println("该目录不存在");
        }
    }

    @Test
    public void createDirectory() {
        String filePath = parent + "test\\a\\b\\c";
        File file = new File(filePath);
        if (file.exists()) {
            System.out.println("目录存在");
        } else {
            // mkdir: 创建一级目录 mkdirs: 创建多级目录
            if (file.mkdirs()) {
                System.out.println("创建成功");
            } else {
                System.out.println("创建失败");
            }
        }
    }

    // 抽象类, 使用时需要创建相应子类
    //InputStream 字节输入流
    //OutputStream 字节输出流
    //Reader 字符输入流
    //Writer 字符输出流
}
