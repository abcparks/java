package cn.alex.generics.generator;

/**
 * Created by WCY on 2022/6/24
 */
public class Coconut implements Generator<Integer> {

    @Override
    public Integer getValue() {
        return 110;
    }
}
