package cn.alex.writer;

import cn.alex.util.resource.ResourceUtil;

import java.io.FileWriter;
import java.io.IOException;

/**
 * Created by WCY on 2022/6/23
 */
public class FileWriter_ {

    // 父目录
    private static final String parent = ResourceUtil.getClassPath("io");

    public static void main(String[] args) {
        // append true 追加 false 覆盖
        try (FileWriter fileWriter = new FileWriter(parent + "hello.txt", true)) {
            char[] chars = new char[]{'我', '的', '过'};
            fileWriter.write(65);
            fileWriter.write(chars);
            fileWriter.write(chars, 0, 1);
            fileWriter.write("你好");
            fileWriter.write("你好", 0, 1);

            // FileWriter一定要关闭流, 或者flush才能真正的把数据写入到文件中
            fileWriter.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
