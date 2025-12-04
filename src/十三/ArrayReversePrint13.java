package 十三;

public class ArrayReversePrint13 {
    public static void main(String[] args) {
        // 1. 定义原始整型数组
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        // 2. 输出原始数组
        System.out.println("原始数组：");
        printArray(arr);

        // 3. 反向遍历输出（逆序）
        System.out.println("\n逆序输出数组元素：");
        // 从最后一个索引（arr.length - 1）遍历到第一个索引（0）
        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }
    }

    // 辅助方法：正序打印数组（可选）
    private static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}