package 二十_二十三;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * 使用HashMap统计字符串中每个字符的出现次数
 * 支持任意字符（字母、数字、符号、空格），处理空字符串等边界场景
 */
public class CharCountWithHashMap22 {
    public static void main(String[] args) {
        // 1. 获取用户输入的字符串
        Scanner scanner = new Scanner(System.in);
        System.out.print("请输入要统计的字符串：");
        String input = scanner.nextLine();
        scanner.close();

        // 2. 调用统计方法
        Map<Character, Integer> charCountMap = countCharOccurrences(input);

        // 3. 打印统计结果
        printCharCount(charCountMap);
    }

    /**
     * 核心方法：统计字符串中每个字符的出现次数
     * @param input 输入字符串
     * @return 键=字符，值=出现次数的HashMap
     */
    public static Map<Character, Integer> countCharOccurrences(String input) {
        // 初始化HashMap，键为Character类型（字符），值为Integer类型（次数）
        Map<Character, Integer> charCountMap = new HashMap<>();

        // 处理空字符串：直接返回空Map
        if (input == null || input.isEmpty()) {
            return charCountMap;
        }

        // 遍历字符串的每个字符
        for (int i = 0; i < input.length(); i++) {
            char currentChar = input.charAt(i);

            // 方式1：基础判断（新手易理解）
            if (charCountMap.containsKey(currentChar)) {
                // 字符已存在，次数+1
                int count = charCountMap.get(currentChar);
                charCountMap.put(currentChar, count + 1);
            } else {
                // 字符首次出现，次数初始化为1
                charCountMap.put(currentChar, 1);
            }

            // 方式2：简化写法（Java 8+，一行搞定）
            // charCountMap.put(currentChar, charCountMap.getOrDefault(currentChar, 0) + 1);
        }

        return charCountMap;
    }

    /**
     * 格式化打印统计结果
     * @param charCountMap 字符统计Map
     */
    public static void printCharCount(Map<Character, Integer> charCountMap) {
        System.out.println("\n===== 字符出现次数统计结果 =====");
        if (charCountMap.isEmpty()) {
            System.out.println("输入字符串为空，无字符可统计！");
            return;
        }

        // 遍历Map，打印每个字符的次数
        for (Map.Entry<Character, Integer> entry : charCountMap.entrySet()) {
            char ch = entry.getKey();
            int count = entry.getValue();
            // 特殊字符（如空格）单独标注，提升可读性
            String charDesc = (ch == ' ') ? "空格" : String.valueOf(ch);
            System.out.printf("字符「%s」：出现 %d 次\n", charDesc, count);
        }
    }
}