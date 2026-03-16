package cn.alex.generics.generator;

/**
 * Created by WCY on 2022/6/24
 */
public class Banana<T> implements Generator<T> {
    // 如果指定接口泛型类(非具体类型), 必须指定实现类泛型类, 如果是具体类型可以步子不指定(如Coconut类演示)

    private T value;

    public Banana(T value) {
        this.value = value;
    }

    @Override
    public T getValue() {
        return value;
    }
}
