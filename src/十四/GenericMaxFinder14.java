package 十四;

import java.util.Arrays;

public class GenericMaxFinder14 {
    /**
     * 泛型方法：查找任意可比较类型数组的最大值
     * @param array 输入的任意类型数组（元素需实现 Comparable 接口）
     * @param <T> 泛型类型，限定为 Comparable 子类
     * @return 数组中的最大值，若数组为空/Null 返回 null
     */
    public static <T extends Comparable<T>> T findMax(T[] array) {
        // 边界判断：数组为 null 或空，返回 null
        if (array == null || array.length == 0) {
            System.out.println("错误：数组为空或 Null！");
            return null;
        }

        // 初始化最大值为数组第一个元素
        T max = array[0];

        // 遍历数组，逐个比较并更新最大值
        for (int i = 1; i < array.length; i++) {
            // 避免数组元素为 null（可选：根据需求处理 null 元素）
            if (array[i] == null) {
                continue; // 跳过 null 元素，也可抛出异常
            }
            // 比较当前元素与最大值，若更大则更新
            if (array[i].compareTo(max) > 0) {
                max = array[i];
            }
        }

        return max;
    }

    // 测试方法
    public static void main(String[] args) {
        // 测试1：整型数组
        Integer[] intArray = {5, 2, 9, 1, 7, 3};
        System.out.println("整型数组：" + Arrays.toString(intArray));
        System.out.println("最大值：" + findMax(intArray) + "\n");

        // 测试2：字符串数组（按字典序比较）
        String[] strArray = {"Apple", "Banana", "Cherry", "Date", "Blueberry"};
        System.out.println("字符串数组：" + Arrays.toString(strArray));
        System.out.println("最大值（字典序）：" + findMax(strArray) + "\n");

        // 测试3：双精度浮点数组
        Double[] doubleArray = {3.14, 1.59, 2.65, 9.81, 0.78};
        System.out.println("双精度数组：" + Arrays.toString(doubleArray));
        System.out.println("最大值：" + findMax(doubleArray) + "\n");

        // 测试4：空数组
        Integer[] emptyArray = {};
        System.out.println("空数组测试：");
        System.out.println("最大值：" + findMax(emptyArray) + "\n");

        // 测试5：包含 null 元素的数组
        String[] nullStrArray = {"Cat", null, "Dog", "Elephant"};
        System.out.println("含 null 元素的数组：" + Arrays.toString(nullStrArray));
        System.out.println("最大值：" + findMax(nullStrArray));
    }
}