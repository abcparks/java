package cn.alex.referencetype;

import java.io.IOException;

/**
 * Created by WCY on 2022/6/30
 */
public class ReferenceTest {
    public static void main(String[] args) throws IOException {
        // 强引用
        M obj = new M();
        obj = null;
        System.gc();
        System.out.println(obj);
        System.out.println(System.in.read());
    }
}
