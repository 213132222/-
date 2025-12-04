package 十一;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Scanner;

public class FileReadWriteNIO11 {
    // 定义文件路径（可自定义，如 "D:/test.txt" 或 "./test.txt"（当前目录））
    private static final String FILE_PATH = "./user_input.txt";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 步骤1：读取用户输入
        System.out.println("请输入要写入文件的内容（输入完成后按回车）：");
        String userInput = scanner.nextLine();

        try {
            // 步骤2：将内容写入文件（覆盖写入，若文件不存在则自动创建）
            // StandardCharsets.UTF_8 确保中文等字符编码正确
            Files.write(Paths.get(FILE_PATH), userInput.getBytes(StandardCharsets.UTF_8));
            System.out.println("内容已成功写入文件：" + FILE_PATH);

            // 步骤3：从文件读取内容
            // 方式1：读取全部内容为字符串（适合小文件）
            String fileContent = Files.readString(Paths.get(FILE_PATH), StandardCharsets.UTF_8);
            // 方式2：读取全部内容为行列表（适合大文件，按行处理）
            // List<String> lines = Files.readAllLines(Paths.get(FILE_PATH), StandardCharsets.UTF_8);

            // 步骤4：输出读取的内容到控制台
            System.out.println("===== 从文件中读取的内容 =====");
            System.out.println(fileContent);

        } catch (IOException e) {
            System.err.println("文件操作异常：" + e.getMessage());
            e.printStackTrace();
        } finally {
            scanner.close(); // 关闭扫描器
        }
    }
}