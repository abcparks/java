import cn.alex.decorator.DecoratorBufferedReader;
import cn.alex.decorator.DecoratorFileReader;
import cn.alex.util.resource.ResourceUtil;
import org.junit.Test;

import java.io.*;

/**
 * Created by WCY on 2022/6/23
 */
public class DecoratorTest {

    // 父目录
    private static final String parent = ResourceUtil.getClassPath("io");

    public static void main(String[] args) throws IOException {
        try (DecoratorFileReader fileReader = new DecoratorFileReader(parent + "story.txt");
             DecoratorBufferedReader bufferedReader = new DecoratorBufferedReader(fileReader) ) {

            bufferedReader.setName("王成阳");
            bufferedReader.setName("李杰");
            bufferedReader.setName("倪晓威");
            bufferedReader.setName("张总");
            //bufferedReader.setName(null);

            String line;
            while ((line = bufferedReader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        //char[] chars = new char[]{'a', 'b', 'C', 'A', 'c', 'H'};
        //try (DecoratorCharArrayReader charArrayReader = new DecoratorCharArrayReader(chars);
        //     DecoratorBufferedReader bufferedReader = new DecoratorBufferedReader(charArrayReader)) {
        //    int line;
        //    while ((line = bufferedReader.read()) != -1) {
        //        System.out.println((char) line);
        //    }
        //} catch (IOException e) {
        //    e.printStackTrace();
        //}
    }

    @Test
    public void arrayTest() throws IOException {
        // 字节数组输入流, 输出流
        byte[] bytes = "你好啊".getBytes();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        // ByteArrayInputStream read() 方式一
        //int read;
        //while ((read = byteArrayInputStream.read()) != -1) {
        //    System.out.println(read);
        //}

        // ByteArrayInputStream read(bs) 方式二
        //int read;
        //byte[] bs = new byte[1024];
        //while ((read = byteArrayInputStream.read(bs)) != -1) {
        //    System.out.println(new String(bs, 0, read));
        //}

        // ByteArrayOutputStream
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write("Hello World".getBytes());
        ResourceUtil.printByte(byteArrayOutputStream.toByteArray());

        // 字符数组输入流, 输出流
        char[] chars = "如何啊".toCharArray();
        CharArrayReader charArrayReader = new CharArrayReader(chars);
        // CharArrayReader read() 方式一
        //int read;
        //while ((read = charArrayReader.read()) != -1) {
        //    System.out.print((char) read);
        //}

        // CharArrayReader read(chs) 方式二
        //int read;
        //char[] chs = new char[1024];
        //while ((read = charArrayReader.read(chs)) != -1) {
        //    System.out.print(new String(chs, 0, read));
        //}

        // CharArrayWriter
        CharArrayWriter charArrayWriter = new CharArrayWriter();
        charArrayWriter.write("怎么会呢?");
        System.out.println(charArrayWriter.toCharArray());
    }
}
