package cn.alex;

import java.util.Date;

/**
 * Created by WCY on 2022/6/18
 */
public class LocalVariablesTest {

    private int count;

    // 构造方法
    public LocalVariablesTest() {
        this.count = 1;
    }

    // main方法
    public static void main(String[] args) {
        // 静态方法, 没有this
    }

    // static 方法
    public static void testStatic() {
        LocalVariablesTest test = new LocalVariablesTest();
        Date date = new Date();
        int count = 10;
        System.out.println(count);
        // this变量不存在当前方法的局部变量表中
    }

    // test方法
    public void test() {
        Date date = new Date();
        String name = "alex.com";
        String info = test2(date, name);
        System.out.println(date + name);
    }

    public String test2(Date date, String name) {
        date = null;
        name = null;
        double weight = 130.5;
        char gender = '男';
        return date + name;
    }

    // 局部变量表空间重复利用
    public void test3() {
        int a = 1;
        {
            int b = 2;
            b = a + 1;
        }
        int c = 3;
    }

    /*
        变量分类
        按照类型: 基本数据类型, 引用数据类型
        按照类中位置: 成员变量(类变量, 示例变量), 局部变量
     */

}
