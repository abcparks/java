package cn.alex.standard;

import java.io.InputStream;
import java.io.PrintStream;
import java.util.Scanner;

/**
 * Created by WCY on 2022/6/29
 */
public class InputAndOut {
    public static void main(String[] args) {
        // public static final java.io.InputStream in
        InputStream in = System.in;
        // System.in 编译类型 InputStream
        // System.in 运行类型 BufferedInputStream
        System.out.println("in 运行类型 = " + in.getClass());

        // public static final java.io.PrintStream out
        PrintStream out = System.out; // 标准输出, 显示器
        // System.out 编译类型 PrintStream
        // System.out 运行类型 PrintStream
        System.out.println("out 运行类型 = " + out.getClass());

        Scanner scanner = new Scanner(System.in);
        String next = scanner.next(); // 阻塞
        System.out.println("next = " + next);
    }
}
