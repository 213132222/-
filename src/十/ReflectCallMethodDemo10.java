package 十;

import java.lang.reflect.Method;

public class ReflectCallMethodDemo10 {
    public static void main(String[] args) {
        try {
            // 步骤1：获取 BankAccount 的 Class 对象（三种方式任选其一）
            Class<?> accountClass = Class.forName("BankAccount"); // 全类名（包名+类名，本例无包则直接写类名）
            // 或：Class<?> accountClass = BankAccount.class;
            // 或：Class<?> accountClass = new BankAccount().getClass();

            // 步骤2：创建 BankAccount 实例（调用无参构造器）
            Object accountInstance = accountClass.getDeclaredConstructor().newInstance();

            // 步骤3：获取 deposit 方法（参数：方法名 + 方法参数类型的Class数组）
            // deposit 方法参数是 double，所以传入 double.class
            Method depositMethod = accountClass.getDeclaredMethod("deposit", double.class);

            // 步骤4：调用方法（参数：实例对象 + 方法实际参数）
            // 示例1：存入 1000.5 元
            depositMethod.invoke(accountInstance, 1000.5);
            // 示例2：存入负数（验证方法逻辑）
            depositMethod.invoke(accountInstance, -200);

            // 验证结果：通过反射调用 getBalance 方法查看余额
            Method getBalanceMethod = accountClass.getDeclaredMethod("getBalance");
            double finalBalance = (double) getBalanceMethod.invoke(accountInstance);
            System.out.println("最终账户余额：" + finalBalance);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}