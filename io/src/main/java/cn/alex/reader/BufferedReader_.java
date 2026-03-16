package cn.alex.reader;

import cn.alex.util.resource.ResourceUtil;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 * Created by WCY on 2022/6/23
 */
public class BufferedReader_ {

    // 父目录
    private static final String parent = ResourceUtil.getClassPath("io");

    public static void main(String[] args) {
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(parent + "story.txt"))) {
            // 方式一
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                //System.out.print(line);
                System.out.println(line);
            }

            // 方式二
            //char[] chars = new char[1024];
            //int read;
            //while ((read = bufferedReader.read(chars)) != -1) {
            //    System.out.println(new String(chars, 0, read));
            //}

            // 方式三
            //int read;
            //while ((read = bufferedReader.read()) != -1) {
            //    System.out.print((char) read);
            //}
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}
