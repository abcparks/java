package cn.alex.transformation;

import cn.alex.util.resource.ResourceUtil;

import java.io.*;
import java.nio.charset.StandardCharsets;

/**
 * Created by WCY on 2022/6/29
 */
public class CodeQuestion {
    public static void main(String[] args) {
        String gbkPath = ResourceUtil.getClassPath("io", "gbk.txt");
        String utf8Path = ResourceUtil.getClassPath("io", "utf8.txt");

        // 转换流, 将字节流转为字符类, 并可以设置编码
        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(gbkPath), "gbk"));
             BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(utf8Path), StandardCharsets.UTF_8))) {
            String line = br.readLine();
            System.out.println("line = " + line);
            bw.write(line);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
