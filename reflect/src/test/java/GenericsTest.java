import cn.alex.domain.Person;
import cn.alex.generics.Fruit;
import cn.alex.generics.Generic;
import cn.alex.generics.Lottery;
import cn.alex.generics.generator.Apple;
import cn.alex.generics.generator.Banana;
import cn.alex.generics.generator.Coconut;
import cn.alex.generics.inherit.ChildFirst;
import cn.alex.generics.inherit.ChildSecond;
import cn.alex.generics.inherit.ChildThird;
import cn.alex.generics.symbol.Animal;
import cn.alex.generics.symbol.Box;
import cn.alex.generics.symbol.Cat;
import cn.alex.generics.symbol.MiniCat;
import org.junit.Test;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Created by WCY on 2022/6/24
 */
public class GenericsTest {

    // 泛型
    // 编译前检查类型
    // 减少数据类型转换

    /*
       泛型定义
       泛型类
       class 类名 <泛型标识, 泛型标识, ...> {
          private 泛型标识 变量名;
          ...
       }
       常用泛型标识: T, E, K, V

       泛型方法
       修饰符 <T, E, K, V> 返回值类型 方法名(参数列表) {
          ...
       }
       注意: 即使泛型方法指定的类型和泛型类指定的类型相同, 也不影响泛型方法使用,
            泛型方法中泛型类是独立存在的, 和泛型类的泛型没有关联关系

       注意: 如果静态方法(static修饰)要使用泛型能力, 就必须要定义成泛型方法

       类型通配符
       ? 代表传递类型的实参的类型(任意类型)
       类型通配符上限, 如 ? extends Number    Number类型以及Number的子类
       类型通配符下限, 如 ? super FileReader  FileReader类型以及FileReader的父类
     */

    @Test
    public void preface() {
        // 未指定类型
        ArrayList arrayList = new ArrayList();
        arrayList.add(100);
        arrayList.add(true);
        arrayList.add("Hello");

        ArrayList<String> stringList = new ArrayList<>();
        stringList.add("a");
        stringList.add("b");
        stringList.add("c");
    }

    @Test
    public void generic() {
        // 泛型对象在创建对象的时候, 来指定操作的具体数据类型
        Generic<String> generic = new Generic<>("春去春又来");
        System.out.println(generic.getValue());
        generic.setValue("桃花依旧笑春风");
        System.out.println(generic.getValue());

        Generic<Integer> integerGeneric = new Generic<>(100);
        System.out.println(integerGeneric.getValue());

        // 泛型类在创建对象的时候, 没有指定类型, 将按照Object类型来操作
        Generic defaultGeneric = new Generic("no zuo no die");
        System.out.println(defaultGeneric.getValue());

        // 注意: 泛型类不支持基本数据类型

        // 同一泛型类, 根据不同的数据类型创建的对象, 本质是同一类型
        System.out.println(generic.getClass()); // class cn.alex.generics.Generic
        System.out.println(integerGeneric.getClass()); // class cn.alex.generics.Generic
    }

    @Test
    public void award() {
        Lottery<String> lottery = new Lottery<>();
        // 奖品池初始化奖品
        Arrays.asList("Iphone", "PS 5", "Ipad", "暑假作业").forEach(lottery::addAward);

        // 10连抽
        for (int i = 0; i < 10; i++) {
            System.out.println(lottery.getAward());
        }

        System.out.println("----------------");

        Lottery<Integer> awardLottery = new Lottery<>();
        Arrays.asList(500, 1000, 5000, 10000).forEach(awardLottery::addAward);

        // 10连抽
        for (int i = 0; i < 10; i++) {
            System.out.println(awardLottery.getAward());
        }
    }

    @Test
    public void parent() {
        ChildFirst<String> first = new ChildFirst<>();
        first.setValue("abc");
        System.out.println(first.getValue());

        ChildSecond<String, Integer> second = new ChildSecond<>();
        second.setValue(true); // 由于ChildSecond没有指定父类泛型类, value范围为object
        second.setElement(1024);
        System.out.println(second.getValue());

        ChildThird childThird = new ChildThird();
        childThird.setValue(2048);
        System.out.println(childThird.getValue());
    }

    @Test
    public void generator() {
        Apple apple = new Apple();
        System.out.println(apple.getValue());

        Banana<String> banana = new Banana<>("山河同悲");
        System.out.println(banana.getValue());

        Coconut coconut = new Coconut();
        System.out.println(coconut.getValue());
    }

    @Test
    public void method() {
        Lottery<Integer> lottery = new Lottery<>();

        // 5连抽
        for (int i = 0; i < 5; i++) {
            // 泛型方法的调用, 类型通过调用方法的时候来指定
            System.out.println(lottery.getAward(Arrays.asList("Iphone", "PS 5", "Ipad", "要你命三千")));
        }

        System.out.println("----------------");

        // 5连抽
        for (int i = 0; i < 5; i++) {
            // 泛型方法的调用, 类型通过调用方法的时候来指定
            System.out.println(lottery.getTestAward(Arrays.asList("Iphone", "PS 5", "Ipad", "要你命三千")));
        }

        System.out.println("----------------");

        // 5连抽
        for (int i = 0; i < 5; i++) {
            // 泛型方法的调用, 类型通过调用方法的时候来指定
            System.out.println(Lottery.getStaticAward(Arrays.asList("Iphone", "PS 5", "Ipad", "要你命三千"), i));
        }

        System.out.println("----------------");

        lottery.printValue(110, 250.940, true, "Iphone", "PS 5", "Ipad", "要你命三千");
    }

    public static void showBox(Box<Number> box) {
        Number first = box.getFirst();
        System.out.println("first = " + first);
    }

    public static void showBox2(Box<?> box) {
        Object first = box.getFirst();
        System.out.println("first = " + first);
    }

    public static void showBox3(Box<? extends Number> box) {
        Number first = box.getFirst();
        System.out.println("first = " + first);
    }

    // 泛型通配符上限, 传递的集合类型, 只能是Animal或Animal的子类
    public static void showAnimal(List<? extends Animal> list) {
        // 注意: list不能填充元素, 由于这里无法确定?类型, 这里可能是Cat, 也可能是MiniCat
        //list.add(new Cat()); // Required type: capture of ? extends Animal
        list.forEach(System.out::println);
    }

    // 泛型通配符上限, 传递的集合类型, 只能是Animal或Animal的父类
    public static void showAnimal2(List<? super Cat> list) {
        // 注意: list不能填充元素, 由于这里无法确定?类型, 这里可能是Cat, 也可能是Animal
        //list.add(new Animal()); // Required type: capture of ? super Cat
        //list.add(new Cat()); // UnsupportedOperationException
        list.forEach(System.out::println);
    }

    @Test
    public void symbol() {
        Box<Number> box = new Box<>();
        box.setFirst(1);
        showBox(box);

        Box<Integer> integerBox = new Box<>();
        integerBox.setFirst(2);
        showBox2(integerBox);
        showBox3(integerBox);

        List<Cat> catList = Arrays.asList(new Cat(), new Cat(), new Cat());
        List<MiniCat> miniCatList = Arrays.asList(new MiniCat(), new MiniCat(), new MiniCat());
        List<Animal> AnimalList = Arrays.asList(new Animal(), new Animal(), new Animal());

        showAnimal(miniCatList);
        System.out.println("----------------");
        showAnimal2(AnimalList);
    }

    @Test
    public void array() {
        Fruit<String> fruit = new Fruit<>(String.class, 3);
        fruit.put(0, "苹果");
        fruit.put(1, "香蕉");
        fruit.put(2, "椰子");
        System.out.println(fruit.get(2));
        System.out.println(Arrays.toString(fruit.getArray()));
    }

    @Test
    public void reflect() throws Exception {
        Class<Person> clazz = Person.class;
        Constructor<Person> constructor = clazz.getConstructor();
        Person person = constructor.newInstance();
        person.setName("甘罗");
        person.setAge(12);
        System.out.println(person);

        System.out.println("----------------");

        Generic<Integer> generic = new Generic<>(1);
        System.out.println(generic.getValue());

        Class<?> genericClass = generic.getClass();
        // T Object
        Method setValue = genericClass.getMethod("setValue", Object.class);
        setValue.setAccessible(true);

        setValue.invoke(generic, true);
        System.out.println(generic.getValue());
    }
}
