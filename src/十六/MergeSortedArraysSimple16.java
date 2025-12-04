package 十六;

import java.util.Arrays;

public class MergeSortedArraysSimple16 {
    public static int[] mergeSimple(int[] arr1, int[] arr2) {
        // 处理空数组
        if (arr1 == null || arr1.length == 0) {
            return arr2 == null ? new int[0] : arr2.clone();
        }
        if (arr2 == null || arr2.length == 0) {
            return arr1.clone();
        }

        // 步骤1：合并为一个数组
        int[] merged = new int[arr1.length + arr2.length];
        System.arraycopy(arr1, 0, merged, 0, arr1.length); // 复制arr1到merged
        System.arraycopy(arr2, 0, merged, arr1.length, arr2.length); // 复制arr2到merged

        // 步骤2：排序
        Arrays.sort(merged);

        return merged;
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 4, 7};
        int[] arr2 = {2, 5, 8, 10};
        int[] result = mergeSimple(arr1, arr2);
        System.out.println("暴力合并+排序结果：" + Arrays.toString(result));
    }
}