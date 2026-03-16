import cn.alex.util.resource.ResourceUtil;
import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.Arrays;

/**
 * Created by WCY on 2022/6/22
 */
public class ByteTest {

    // 父目录
    private static final String parent = ResourceUtil.getClassPath("io");

    // 字节范围 [-128, 127]
    public static void main(String[] args) throws Exception {
        //System.out.println((char) 27809);
        //System.out.println(new String(new byte[]{-26, -78, -95}));

        // [-28, -67, -96, -27, -91, -67, -27, -107, -118]
        byte[] bytes = "你好啊".getBytes();

        // 测试一
        write(bytes);
        printByte("a.txt");

        // 测试二
        int read;
        char[] chars = new char[1024];
        try (FileReader fileReader = new FileReader(parent + "a.txt");
             FileWriter fileWriter = new FileWriter(parent + "b.txt")) {
            while ((read = fileReader.read(chars)) != -1) {
                //System.out.println(read + " " + (char) read);
                //fileWriter.write(read);
                System.out.println(new String(chars, 0, read));
                //fileWriter.write(chars, 0, read);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        printByte("b.txt");
    }

    @Test
    public void readImg() {
        ByteArrayOutputStream outputStream = ResourceUtil.getOutputStream("img.jpg");
        System.out.println("outputStream = " + outputStream);
    }

    private static void write(byte[] bytes) throws Exception {
        String path = ResourceUtil.getClassPath("io", "a.txt");
        FileOutputStream fos = new FileOutputStream(path);
        fos.write(bytes);
    }

    private static void printByte(Object value) {
        if (value instanceof byte[]) {
            System.out.println(Arrays.toString((byte[]) value));
        } else if (value instanceof String) {
            ByteArrayOutputStream bos = ResourceUtil.getOutputStream((String) value);
            System.out.println(Arrays.toString(bos.toByteArray()));
        }
    }
}
