package 九;

import java.util.Scanner;

// 1. 自定义异常类：继承 Exception（编译时异常）
class NegativeNumberException extends Exception {
    // 无参构造
    public NegativeNumberException() {
        super();
    }

    // 带错误信息的构造方法（核心）
    public NegativeNumberException(String message) {
        super(message);
    }
}

// 2. 主类（程序入口）
public class CustomExceptionDemo9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 循环输入，直到输入合法正数
        while (true) {
            try {
                System.out.print("请输入一个正数：");
                // 读取用户输入的数字
                double number = scanner.nextDouble();

                // 检测是否为负数，负数则抛出自定义异常
                checkPositive(number);

                // 若未抛异常，说明输入合法，退出循环
                System.out.println("输入成功！你输入的正数是：" + number);
                break;

            } catch (NegativeNumberException e) {
                // 捕获自定义异常，打印错误提示
                System.out.println("错误：" + e.getMessage());
            } catch (java.util.InputMismatchException e) {
                // 处理非数字输入（如字母、符号）
                System.out.println("错误：请输入有效的数字（如 10、25.5）！");
                scanner.nextLine(); // 清空无效输入，避免死循环
            }
        }

        scanner.close(); // 关闭Scanner，释放资源
    }

    /**
     * 检测数字是否为正数，负数则抛出自定义异常
     * @param num 待检测的数字
     * @throws NegativeNumberException 数字为负数时抛出
     */
    public static void checkPositive(double num) throws NegativeNumberException {
        if (num < 0) {
            // 抛出自定义异常，传递具体错误信息
            throw new NegativeNumberException("输入的数字 " + num + " 是负数，不符合要求！");
        }
    }
}