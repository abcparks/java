package cn.alex.printwriter;

import cn.alex.util.resource.ResourceUtil;

import java.io.FileOutputStream;
import java.io.PrintWriter;

/**
 * Created by WCY on 2022/6/29
 */
public class PrintWriter_ {
    public static void main(String[] args) throws Exception {
        String path = ResourceUtil.getClassPath("io", "print.txt");

        // autoFlush 是否自动刷新, false 需要手动刷新或者关闭流, 默认为false
        //PrintWriter printWriter = new PrintWriter(new FileOutputStream(path), false);
        //printWriter.println(true);
        //printWriter.flush();

        PrintWriter printWriter = new PrintWriter(new FileOutputStream(path), true);
        printWriter.println(true);
        printWriter.flush();
    }
}
