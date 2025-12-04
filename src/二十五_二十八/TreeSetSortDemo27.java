package 二十五_二十八;

import java.util.Scanner;
import java.util.TreeSet;

/**
 * 基础版：TreeSet 实现整数自动升序排列（控制台输入）
 */
public class TreeSetSortDemo27 {
    public static void main(String[] args) {
        // 1. 创建 TreeSet（默认升序排列）
        TreeSet<Integer> numberSet = new TreeSet<>();

        // 2. 控制台输入一组整数
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入一组整数（以空格分隔，输入完成后按回车）：");
        String input = scanner.nextLine();

        // 3. 拆分输入字符串为整数数组
        String[] numStrs = input.split("\\s+"); // 按任意空格拆分
        for (String numStr : numStrs) {
            try {
                int num = Integer.parseInt(numStr);
                numberSet.add(num); // 自动排序 + 去重
            } catch (NumberFormatException e) {
                System.out.println("忽略非整数输入：" + numStr);
            }
        }

        // 4. 输出排序后的结果
        System.out.println("\n去重并升序排列后的整数：");
        // 方式1：直接遍历输出
        for (int num : numberSet) {
            System.out.print(num + " ");
        }

        // 方式2：转换为数组输出（可选）
        /*
        Integer[] sortedArray = numberSet.toArray(new Integer[0]);
        System.out.println("\n数组形式：" + Arrays.toString(sortedArray));
        */

        scanner.close();
    }
}