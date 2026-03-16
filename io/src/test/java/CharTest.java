import cn.alex.util.resource.ResourceUtil;

import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;

/**
 * Created by WCY on 2022/6/22
 */
public class CharTest {
    // 父目录
    private static final String parent = ResourceUtil.getClassPath("io");

    // 关于字符流读取二进制文件问题
    /*
        当写入的整数无法在字符集编码中找到对应的字符时, 字符流读取会将其转换成Unicode Character ‘REPLACEMENT CHARACTER’ (U+FFFD): 65533
        java中字符流一次到底读几个字节? 由于输入的整数找不到对应的字符, 故只读1个字节

        Java使用Unicode编码, 读取的是从 0-65535 之间的数字
     */
    public static void main(String[] args) {
        //write();
        read();

        ByteArrayOutputStream outputStream = ResourceUtil.getOutputStream("reader.test");
        System.out.println("byte[] = " + Arrays.toString(outputStream.toByteArray()));
    }

    public static void write() {
        try (FileOutputStream fos = new FileOutputStream(parent + "reader.test")) {
            fos.write(129);
            fos.write(65);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void read() {
        try (FileReader reader = new FileReader(parent + "reader.test")) {
            char[] chars = new char[10];
            int read;
            while ((read = reader.read(chars)) != -1) {
                System.out.println("read = " + read);
                for (int i = 0; i < read; i++) {
                    System.out.println(chars[i] + " " + (long) chars[i]);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
