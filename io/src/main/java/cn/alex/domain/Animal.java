package cn.alex.domain;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.io.Serializable;

/**
 * Created by WCY on 2022/6/24
 */
@Getter
@Setter
@ToString
public abstract class Animal implements Serializable {

    // 注意: 序列化对象时, 默认将里面所有对象都序列化, 除了static或transient修饰的成员
    // 序列化对象时, 要求里面属性的类型也需要实现序列化接口

    // 序列号版本 UID
    private static final long serialVersionUID = 1L;

    protected static String name;

    protected transient int age = 3;

    protected String kind;

}
