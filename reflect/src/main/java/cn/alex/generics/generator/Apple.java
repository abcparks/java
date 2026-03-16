package cn.alex.generics.generator;

/**
 * Created by WCY on 2022/6/24
 */
public class Apple implements Generator {

    // 如果不指定接口泛型类, 接口实现类对应泛型类型为Object
    @Override
    public Object getValue() {
        return "Apple";
    }
}
