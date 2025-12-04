package 十九;

import java.lang.reflect.*;
import java.util.Arrays;

/**
 * 反射工具类：获取任意类的完整信息（属性、方法、类基本信息）
 */
public class ReflectClassInfo19 {

    /**
     * 核心方法：打印任意类的完整信息
     * @param clazz 目标类的Class对象
     */
    public static void printClassInfo(Class<?> clazz) {
        // 1. 打印类的基本信息
        System.out.println("======= 类基本信息 =======");
        // 类名（全限定名）
        System.out.println("类名：" + clazz.getName());
        // 简单类名
        System.out.println("简单类名：" + clazz.getSimpleName());
        // 父类（若有）
        Class<?> superClass = clazz.getSuperclass();
        if (superClass != null) {
            System.out.println("父类：" + superClass.getName());
        }
        // 实现的接口
        Class<?>[] interfaces = clazz.getInterfaces();
        if (interfaces.length > 0) {
            System.out.println("实现的接口：" + Arrays.toString(interfaces));
        }

        // 2. 打印所有属性（包括私有、受保护、默认、公有）
        System.out.println("\n======= 所有属性信息 =======");
        Field[] fields = clazz.getDeclaredFields();
        for (Field field : fields) {
            // 获取修饰符（如private、public、static等）
            String modifier = Modifier.toString(field.getModifiers());
            // 获取属性类型
            Class<?> type = field.getType();
            // 获取属性名
            String name = field.getName();
            System.out.printf("修饰符：%s，类型：%s，属性名：%s\n", modifier, type.getSimpleName(), name);
        }

        // 3. 打印所有方法（包括私有、受保护、默认、公有）
        System.out.println("\n======= 所有方法信息 =======");
        Method[] methods = clazz.getDeclaredMethods();
        for (Method method : methods) {
            // 获取方法修饰符
            String modifier = Modifier.toString(method.getModifiers());
            // 获取返回值类型
            Class<?> returnType = method.getReturnType();
            // 获取方法名
            String methodName = method.getName();
            // 获取方法参数类型
            Class<?>[] paramTypes = method.getParameterTypes();
            // 拼接参数类型字符串
            StringBuilder params = new StringBuilder();
            for (int i = 0; i < paramTypes.length; i++) {
                params.append(paramTypes[i].getSimpleName());
                if (i < paramTypes.length - 1) {
                    params.append(", ");
                }
            }
            System.out.printf("修饰符：%s，返回值：%s，方法名：%s，参数：(%s)\n",
                    modifier, returnType.getSimpleName(), methodName, params);
        }
    }

    // 测试示例：使用自定义的Student类和JDK内置类（如String）验证
    public static void main(String[] args) {
        // 示例1：获取自定义Student类的信息
        System.out.println("========== 解析Student类 ==========");
        printClassInfo(Student.class);

        // 示例2：获取JDK内置String类的信息（可注释掉对比）
        // System.out.println("\n\n========== 解析String类 ==========");
        // printClassInfo(String.class);
    }

    /**
     * 自定义Student类（用于测试反射）
     */
    static class Student {
        // 私有属性
        private String id;
        private String name;
        // 受保护属性
        protected int age;
        // 默认修饰符属性
        String major;
        // 公有静态属性
        public static String school = "清华大学";

        // 无参构造器
        public Student() {}

        // 有参构造器
        public Student(String id, String name) {
            this.id = id;
            this.name = name;
        }

        // 公有方法
        public String getName() {
            return name;
        }

        // 私有方法
        private void study(String course) {
            System.out.println(name + "学习" + course);
        }

        // 受保护方法
        protected void setAge(int age) {
            this.age = age;
        }

        // 静态方法
        public static void showSchool() {
            System.out.println(school);
        }
    }
}