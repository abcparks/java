package cn.alex.writer;

import cn.alex.util.resource.ResourceUtil;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Created by WCY on 2022/6/23
 */
public class BufferedWriter_ {

    // 父目录
    private static final String parent = ResourceUtil.getClassPath("io");

    public static void main(String[] args) {
        try (BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(parent + "hello.txt"))) {
            char[] chars = new char[]{'我', '的', '过'};
            bufferedWriter.newLine();
            bufferedWriter.write(97);
            bufferedWriter.write(chars);
            bufferedWriter.write(chars, 0, 1);
            bufferedWriter.write("你好");
            bufferedWriter.write("你好", 0, 1);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}