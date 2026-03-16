import cn.alex.domain.Person;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Created by WCY on 2022/6/30
 */
public class T {
    public static void main(String[] args) {
        Map<Object, Object> map = new HashMap<>();
        Person person = new Person("wc", 10);
        map.put(person, "11");
        person.setName("dd");

        Set<Object> objects = map.keySet();
        objects.forEach(s -> {
            System.out.println("s = " + s);
        });

        test();
    }


    private static final Integer data = 2;

     static void test() {
         HashSet<Object> objects = new HashSet<>();
         objects.add(null);


         List<String> list1 = Arrays.asList("a");
         List<String> list2 = list1;
         list2 = new ArrayList<>();
         System.out.println(list1);


         Set<Map<String, Object>> set = new HashSet<>();

         Map<String, Object> map1 = new HashMap<>();
         Map<String, Object> map2 = new HashMap<>();

         map1.put("a", data);
         map1.put("b", 11L);
         map2.put("a", data);
         map2.put("b", 11L);
         set.add(map1);
         set.add(map2);

         System.out.println(set);

         List<String> hello = Arrays.asList("a", "b", "c");
         List<String> hello2 = new ArrayList<>();
         System.out.println(hello2);

         List<Map<String, Object>> dataList = new ArrayList<>();
         Map<String, Object> data = new HashMap<>();
         Map<String, Object> data2 = new HashMap<>();
         Map<String, Object> data3 = new HashMap<>();
         Map<String, Object> data4 = new HashMap<>();
         Map<String, Object> data5 = new HashMap<>();

         data5.put("time", 2020);
         data5.put("data", "2020年数据-original");

         data.put("time", 2019);
         data.put("data", "2019年数据");
         data2.put("time", 2020);
         data.put("data", "2020年数据");
         data3.put("time", 2022);
         data.put("data", "2022年数据");
         data4.put("time", 2019);
         data4.put("data", "2019年数据2");

         dataList.add(data);
         dataList.add(data2);
         dataList.add(data3);
         dataList.add(data4);
         dataList.add(data5);
         Map<Object, List<Map<String, Object>>> collect = dataList.stream().collect(Collectors.groupingBy(map -> map.get("time")));
         System.out.println(collect);

     }
}
