package cn.alex.generics.inherit;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Created by WCY on 2022/6/24
 */
@Getter
@Setter
@ToString
public class ChildSecond<T, E> extends Parent {
    // 如果没有指定父类泛型类, 重写父类方法对应泛型类型为Object
    // 如果指定父类泛型类(非具体泛型类), 必须指定子类泛型类, 且泛型标识符保持一致(或子类多个泛型类其中之一)
    // 如果没有指定父类的泛型类, 子类可以指定也可以不指定, 另外子类可以进行类型扩展

    private E element;

    @Override
    public Object getValue() {
        return super.getValue();
    }
}
