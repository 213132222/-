package 二十五_二十八;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * 单个文件实现：使用 Comparator 对 Person 对象按年龄升序排序
 * 包含：Person 实体类 + 基础版排序 + JDK8 简化版排序
 */
public class PersonComparatorSort28 {

    // ************************** 1. Person 实体类（内部类）**************************
    static class Person {
        private String name;
        private int age;

        // 构造器
        public Person(String name, int age) {
            this.name = name;
            this.age = age;
        }

        // getter
        public String getName() {
            return name;
        }

        public int getAge() {
            return age;
        }

        // 重写 toString，便于打印对象信息
        @Override
        public String toString() {
            return "Person{name='" + name + "', age=" + age + "}";
        }
    }

    // ************************** 2. 主方法（测试入口）**************************
    public static void main(String[] args) {
        // 初始化测试数据
        List<Person> personList = initPersonList();

        // ********** 方式1：基础版（匿名内部类实现 Comparator）**********
        System.out.println("===== 基础版：年龄升序（同年龄按姓名升序） =====");
        // 定义排序规则
        Comparator<Person> ageAscComparator = new Comparator<Person>() {
            @Override
            public int compare(Person p1, Person p2) {
                // 先按年龄升序，年龄相同则按姓名升序
                int ageCompare = p1.getAge() - p2.getAge();
                return ageCompare != 0 ? ageCompare : p1.getName().compareTo(p2.getName());
            }
        };
        // 执行排序
        List<Person> basicSortList = new ArrayList<>(personList); // 复制列表避免影响原数据
        Collections.sort(basicSortList, ageAscComparator);
        // 输出结果
        printList(basicSortList);

        // ********** 方式2：JDK8+ 简化版（Lambda + 方法引用）**********
        System.out.println("\n===== JDK8 简化版：年龄升序（同年龄按姓名降序） =====");
        List<Person> jdk8SortList = new ArrayList<>(personList);
        // 链式调用：主规则（年龄升序）+ 次规则（姓名降序）
        jdk8SortList.sort(Comparator.comparing(Person::getAge)
                .thenComparing(Comparator.comparing(Person::getName).reversed()));
        // 输出结果
        printList(jdk8SortList);

        // ********** 扩展：年龄降序排序 **********
        System.out.println("\n===== 扩展：年龄降序排序 =====");
        List<Person> ageDescList = new ArrayList<>(personList);
        ageDescList.sort((p1, p2) -> p2.getAge() - p1.getAge()); // Lambda 降序
        printList(ageDescList);
    }

    // ************************** 辅助方法：初始化测试数据 **************************
    private static List<Person> initPersonList() {
        List<Person> personList = new ArrayList<>();
        personList.add(new Person("张三", 25));
        personList.add(new Person("李四", 20));
        personList.add(new Person("王五", 30));
        personList.add(new Person("赵六", 25)); // 同年龄测试
        personList.add(new Person("钱七", 22));
        return personList;
    }

    // ************************** 辅助方法：打印列表 **************************
    private static void printList(List<Person> personList) {
        for (Person p : personList) {
            System.out.println(p);
        }
    }
}