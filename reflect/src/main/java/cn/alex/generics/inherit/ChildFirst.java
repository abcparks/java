package cn.alex.generics.inherit;

/**
 * Created by WCY on 2022/6/24
 */
public class ChildFirst<T> extends Parent<T> {
    @Override
    public T getValue() {
        return super.getValue();
    }
}
