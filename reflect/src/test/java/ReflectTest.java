import cn.alex.domain.Person;
import org.junit.Test;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;

/**
 * Created by WCY on 2022/6/24
 */
public class ReflectTest {
    Class<?> clazz = Person.class;
    Person person = new Person("王守仁", 40);

    @Test
    public void reflectMethod() throws Exception {
        // 使用反射的前提, 必须该类被加载到了java虚拟机中, 存在对应Class, Field, Method, Constructor对象

        // 1 Filed
        // getField getFields 获取public修饰的属性
        //Field nameField = clazz.getField("name"); // NoSuchFieldException
        Field nationField = clazz.getField("nation");
        System.out.println("nationField = " + nationField);
        Field[] fields = clazz.getFields();
        System.out.println("fields length = " + fields.length);

        // getDeclaredField getDeclaredFields 获取所有的属性
        Field genderField = clazz.getDeclaredField("gender");
        System.out.println("genderField = " + genderField);
        Field[] declaredFields = clazz.getDeclaredFields();
        System.out.println("declaredFields length = " + declaredFields.length);

        genderField.setAccessible(true); // 禁止代码检查
        Object obj = genderField.get(person); // Class ReflectTest can not access, 需要禁止代码检查
        System.out.println("obj = " + obj);

        // 2 method
        // getMethod getMethods 获取public修饰的方法
        Method setNameMethod = clazz.getMethod("setName", String.class);
        System.out.println("setNameMethod = " + setNameMethod);
        Method[] methods = clazz.getMethods();
        System.out.println("methods length = " + methods.length);

        Method sayHelloMethod = clazz.getDeclaredMethod("sayHello");
        System.out.println("sayHelloMethod = " + sayHelloMethod);
        Method[] declaredMethods = clazz.getDeclaredMethods();
        System.out.println("declaredMethods length = " + declaredMethods.length);

        sayHelloMethod.setAccessible(true); // 禁止代码检查
        Object result = sayHelloMethod.invoke(person); // Class ReflectTest can not access, 需要禁止代码检查
        System.out.println("result = " + result);

        // 3 constructor
        //Constructor<?> constructor = clazz.getConstructor(String.class); // NoSuchMethodException

        Constructor<?> declaredConstructor = clazz.getDeclaredConstructor(String.class);
        declaredConstructor.setAccessible(true); // 禁止代码检查
        Object saint = declaredConstructor.newInstance("孟轲"); // Class ReflectTest can not access, 需要禁止代码检查
        System.out.println("saint = " + saint);
    }

    @Test
    public void methodParameterName() throws Exception {
        Method method = clazz.getMethod("setName", String.class);
        for (Parameter parameter : method.getParameters()) {
            System.out.println(parameter.getName());
        }
    }

}
