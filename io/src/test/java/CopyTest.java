import cn.alex.util.resource.ResourceUtil;

import java.io.*;

/**
 * Created by WCY on 2022/6/24
 */
public class CopyTest {

    // 父目录
    public static final String parent = ResourceUtil.getClassPath("io");

    public static void main(String[] args) {
        try (BufferedInputStream bis = new BufferedInputStream(new FileInputStream(parent + "img.jpg"));
             BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(parent + "out.jpg"))) {
            int read;
            byte[] bs = new byte[1024];
            while ((read = bis.read(bs)) != -1) {
                bos.write(bs, 0, read);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
