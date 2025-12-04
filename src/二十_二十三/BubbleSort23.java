package 二十_二十三;

import java.util.Arrays;

/**
 * 冒泡排序实现（升序）
 * 核心：相邻元素比较交换，优化版减少无效遍历
 */
public class BubbleSort23 {
    /**
     * 冒泡排序核心方法
     * @param arr 待排序的整数数组（原地排序，直接修改原数组）
     */
    public static void bubbleSort(int[] arr) {
        // 边界处理：空数组/单元素数组无需排序
        if (arr == null || arr.length <= 1) {
            return;
        }

        int n = arr.length;
        // 外层循环：控制排序轮数（最多n-1轮，因为每轮至少确定1个元素的位置）
        for (int i = 0; i < n - 1; i++) {
            // 优化标志：标记本轮是否发生交换，若无则数组已排序，提前退出
            boolean swapped = false;

            // 内层循环：每轮比较到 n-1-i 位置（后i个元素已排好序，无需比较）
            for (int j = 0; j < n - 1 - i; j++) {
                // 相邻元素比较，升序：前 > 后 则交换
                if (arr[j] > arr[j + 1]) {
                    // 交换元素
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true; // 标记发生了交换
                }
            }

            // 本轮无交换，说明数组已完全有序，直接退出循环
            if (!swapped) {
                break;
            }
        }
    }

    // 测试方法
    public static void main(String[] args) {
        // 测试用例1：普通无序数组
        int[] arr1 = {5, 2, 9, 3, 7, 6, 1, 8, 4};
        System.out.println("排序前：" + Arrays.toString(arr1));
        bubbleSort(arr1);
        System.out.println("排序后：" + Arrays.toString(arr1));

        // 测试用例2：已排序数组（验证优化逻辑）
        int[] arr2 = {1, 2, 3, 4, 5};
        System.out.println("\n排序前：" + Arrays.toString(arr2));
        bubbleSort(arr2);
        System.out.println("排序后：" + Arrays.toString(arr2));

        // 测试用例3：空数组/单元素数组
        int[] arr3 = {};
        int[] arr4 = {99};
        bubbleSort(arr3);
        bubbleSort(arr4);
        System.out.println("\n空数组排序后：" + Arrays.toString(arr3));
        System.out.println("单元素数组排序后：" + Arrays.toString(arr4));

        // 测试用例4：含重复元素数组
        int[] arr5 = {3, 1, 4, 1, 5, 9, 2, 6, 5};
        System.out.println("\n排序前：" + Arrays.toString(arr5));
        bubbleSort(arr5);
        System.out.println("排序后：" + Arrays.toString(arr5));
    }
}