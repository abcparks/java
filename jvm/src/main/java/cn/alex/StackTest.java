package cn.alex;

/**
 * Created by WCY on 2022/6/16
 */
public class StackTest {
    private static int a = 1;

    private double b = 2;

    private static int num = 1;

    public static void main(String[] args) {
        //int i = 2 + 3;
        int i = 2;
        int j = 3;
        int k = i + j;

        // 查看作用域的长度 Start PC 和 Length
        {
            int m = 20;
            m += 1;
        }

        try {
            Thread.sleep(6000 * 1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("hello");
    }

    public int fibonacci(int n) {
        if (n == 1 || n == 2) {
            return 1;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }
}
