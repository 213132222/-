package 二十_二十三;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.regex.Pattern;

/**
 * 文件单词统计工具（无路径坑、带详细提示）
 */
public class WordCount20 {
    // 规则：匹配字母/中文/数字组成的单词（可按需修改）
    private static final Pattern WORD_PATTERN = Pattern.compile("[a-zA-Z0-9\u4e00-\u9fa5]+");

    /**
     * 统计文件中的单词数量
     * @param filePath 文件路径
     * @return 有效单词数（-1=文件不存在/读取失败，0=无有效单词）
     */
    public static int countFileWords(String filePath) {
        // 1. 校验文件是否存在
        File file = new File(filePath);
        if (!file.exists()) {
            System.err.println("❌ 错误：文件不存在！");
            System.err.println("   期望路径：" + file.getAbsolutePath());
            return -1;
        }
        if (!file.isFile()) {
            System.err.println("❌ 错误：不是有效文件（是文件夹）！");
            return -1;
        }

        // 2. 读取文件并统计单词
        int wordCount = 0;
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8)
        )) {
            String line;
            while ((line = reader.readLine()) != null) {
                // 提取当前行的所有有效单词
                var matcher = WORD_PATTERN.matcher(line);
                while (matcher.find()) {
                    String word = matcher.group().trim();
                    if (!word.isEmpty()) {
                        wordCount++;
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("❌ 错误：文件读取失败！原因：" + e.getMessage());
            return -1;
        }

        return wordCount;
    }

    public static void main(String[] args) {
        // ========== 核心：路径配置（按你的实际情况改） ==========
        // 方式1：相对路径（推荐，基于项目根目录）
        // 如果你按上面的结构创建，项目根目录是WordCountProject，路径写"words.txt"即可
        String filePath = "words.txt";

        // 方式2：绝对路径（备用，替换成你自己的）
        // Windows示例：String filePath = "C:/Users/你的用户名/Desktop/WordCountProject/words.txt";
        // Mac/Linux示例：String filePath = "/Users/你的用户名/Desktop/WordCountProject/words.txt";

        // ========== 执行统计 ==========
        int total = countFileWords(filePath);
        if (total == -1) {
            System.out.println("🔴 统计失败，请检查文件路径！");
        } else if (total == 0) {
            System.out.println("🟡 统计完成：文件中无有效单词（空文件/全是符号）");
        } else {
            System.out.println("🟢 统计成功！");
            System.out.println("📄 文件路径：" + new File(filePath).getAbsolutePath());
            System.out.println("🔢 有效单词总数：" + total);
        }
    }
}