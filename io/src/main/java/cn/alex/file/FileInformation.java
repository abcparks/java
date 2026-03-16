package cn.alex.file;

import cn.alex.util.resource.ResourceUtil;

import java.io.File;

/**
 * Created by WCY on 2022/6/19
 */
public class FileInformation {

    // 父目录
    private static final String parent = ResourceUtil.getClassPath("io");

    public static void main(String[] args) {
        info();
    }

    // 获取文件信息
    public static void info() {
        File file = new File(parent, "news1.txt");
        System.out.println("文件名称: " + file.getName());
        System.out.println("文件绝对路径: " + file.getAbsolutePath());
        System.out.println("文件父级目录: " + file.getParent());
        // uft8编码 每个汉字3个字节, 英文字符一个字节
        System.out.println("文件大小(字节): " + file.length());
        System.out.println("文件是否存在: " + file.exists());
        System.out.println("是不是一个文件: " + file.isFile());
        System.out.println("是不是一个目录: " + file.isDirectory());
    }
}
