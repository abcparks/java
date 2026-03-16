package cn.alex.printstream;

import cn.alex.util.resource.ResourceUtil;

import java.io.PrintStream;

/**
 * Created by WCY on 2022/6/29
 */
public class PrintSteam_ {
    public static void main(String[] args) throws Exception {
        // PrintStream write()内部会 flushBuffer 刷新缓存
        String path = ResourceUtil.getClassPath("io", "print.txt");
        PrintStream out = System.out;
        out.println("Hello World!");
        out.write("Hello World!!!".getBytes());

        System.setOut(new PrintStream(path));
        System.out.println("Hello World~");
    }
}
