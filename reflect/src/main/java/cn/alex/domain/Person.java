package cn.alex.domain;

import lombok.ToString;

/**
 * Created by WCY on 2022/6/24
 */
@ToString
public class Person {
    private String name;

    private int age;

    // 测试四种类型
    public String nation;
    protected String address;
    String phone;
    private String gender;

    private void sayHello() {
        System.out.println("Hello World!");
    }

    public Person() {
    }

    private Person(String name) {
        this.name = name;
    }

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
