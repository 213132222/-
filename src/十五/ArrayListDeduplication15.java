package 十五;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class ArrayListDeduplication15 {
    public static void main(String[] args) {
        // 1. 创建 Scanner 读取用户输入
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入一组数字（以空格分隔，如：1 2 3 2 4）：");
        String input = scanner.nextLine();

        // 2. 分割输入字符串，转换为 Integer 类型并存入 ArrayList
        String[] numStrs = input.split("\\s+"); // 按任意空格分割
        List<Integer> numList = new ArrayList<>();
        for (String str : numStrs) {
            try {
                int num = Integer.parseInt(str);
                numList.add(num);
            } catch (NumberFormatException e) {
                System.out.println("忽略非数字输入：" + str);
            }
        }

        // 3. 输出去重前的集合
        System.out.println("\n去重前的 ArrayList：" + numList);

        // 4. 利用 HashSet 去重（核心逻辑）
        // 方式4.1：直接转换为 HashSet，再转回 ArrayList（顺序可能变化）
        Set<Integer> numSet = new HashSet<>(numList);
        List<Integer> deduplicatedList1 = new ArrayList<>(numSet);
        System.out.println("去重后（HashSet，顺序可能变化）：" + deduplicatedList1);

        // 方式4.2：保留原顺序的 HashSet 去重（Java 8+）
        List<Integer> deduplicatedList2 = new ArrayList<>();
        Set<Integer> tempSet = new HashSet<>();
        for (Integer num : numList) {
            if (tempSet.add(num)) { // add 返回 false 表示元素已存在
                deduplicatedList2.add(num);
            }
        }
        System.out.println("去重后（保留原顺序）：" + deduplicatedList2);

        scanner.close();
    }
}