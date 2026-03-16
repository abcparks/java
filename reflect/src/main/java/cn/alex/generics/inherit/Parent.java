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
public class Parent<T> {

    private T value;

}
