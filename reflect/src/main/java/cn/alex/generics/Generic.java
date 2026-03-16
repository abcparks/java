package cn.alex.generics;

/**
 * Created by WCY on 2022/6/24
 */
public class Generic<T> {
    // T是由外部使用类的时候指定
    private T value;

    public Generic(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }

    public void setValue(T value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return "Generic{" +
                "value=" + value +
                '}';
    }
}
