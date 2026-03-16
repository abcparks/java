package cn.alex.domain;

import lombok.Getter;
import lombok.Setter;

/**
 * Created by WCY on 2022/6/24
 */
@Getter
@Setter
public class Dog extends Animal {

    // 序列号版本 UID
    private static final long serialVersionUID = 1L;

    private double weight = 2.2;

    @Override
    public String toString() {
        return "Dog{" +
                "age=" + age +
                ", kind='" + kind + '\'' +
                ", weight=" + weight +
                '}';
    }
}
