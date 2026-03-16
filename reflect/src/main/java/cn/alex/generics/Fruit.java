package cn.alex.generics;

import java.lang.reflect.Array;

/**
 * Created by WCY on 2022/6/24
 */
public class Fruit<T> {

    // 可以创建带泛型的数组引用, 但是不能直接创建带泛型的数组对象
    // 可以通过java.lang.reflect.Array.newInstance(class, int)创建T[]数组
    private T[] array;

    public Fruit(Class<T> clazz, int length) {
        array = (T[]) Array.newInstance(clazz, length);
    }

    public void put(int index, T item) {
        array[index] = item;
    }

    public T get(int index) {
        return array[index];
    }

    public T[] getArray() {
        return array;
    }
}
