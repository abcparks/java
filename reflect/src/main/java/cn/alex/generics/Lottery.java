package cn.alex.generics;

import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

/**
 * Created by WCY on 2022/6/24
 */
@Slf4j
public class Lottery<T> {
    // 随机数
    private static Random random = new Random();

    // 奖品
    private T award;

    // 奖品池
    ArrayList<T> awardList = new ArrayList<>();

    // 添加奖品
    public void addAward(T award) {
        awardList.add(award);
    }

    // 抽奖
    public T getAward() {
        int index = random.nextInt(awardList.size());
        award = awardList.get(index);
        return award;
    }

    /**
     * 定义泛型方法
     * @param list 参数
     * @param <E>  泛型标识, 具体类型由调用方法的时候指定
     * @return 奖品
     */
    public <E> E getAward(List<E> list) {
        return list.get(random.nextInt(list.size()));
    }

    public <T, E> T getTestAward(List<T> list) {
        return list.get(random.nextInt(list.size()));
    }

    public static <T, E, K, V> T getStaticAward(List<T> list, E value) {
        log.info("class: {}, value: {}", value.getClass(), value);
        return list.get(random.nextInt(list.size()));
    }

    public <E> void printValue(E... valueList) {
        Arrays.stream(valueList).forEach(System.out::println);
    }
}
