import java.io.*;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * 银行账户管理系统核心类：实现所有业务功能
 */
public class BankManager32 {
    // 存储账户的集合（Key：账户ID，Value：账户对象）
    private Map<String, BankAccount32> accountMap;
    // 持久化文件路径
    private static final String FILE_PATH = "bank_accounts.dat";
    // 控制台扫描器
    private Scanner scanner;

    // 构造器：初始化集合，加载文件中的账户数据
    public BankManager32() {
        accountMap = new HashMap<>();
        scanner = new Scanner(System.in);
        // 启动时加载文件中的账户数据
        loadAccountsFromFile();
    }

    /**
     * 1. 创建银行账户
     */
    public void createAccount() {
        System.out.println("\n===== 创建银行账户 =====");
        try {
            System.out.print("请输入账户ID：");
            String accountId = scanner.nextLine().trim();
            System.out.print("请输入用户名：");
            String username = scanner.nextLine().trim();
            System.out.print("请输入初始余额：");
            BigDecimal initialBalance = new BigDecimal(scanner.nextLine().trim());

            // 校验账户ID是否已存在
            if (accountMap.containsKey(accountId)) {
                System.out.println("创建失败：账户ID " + accountId + " 已存在！");
                return;
            }

            BankAccount32 newAccount = new BankAccount32(accountId, username, initialBalance);
            accountMap.put(accountId, newAccount);
            // 创建后立即保存到文件
            saveAccountsToFile();
            System.out.println("账户创建成功！" + newAccount);
        } catch (NumberFormatException e) {
            System.out.println("输入错误：初始余额必须是数字！");
        } catch (IllegalArgumentException e) {
            System.out.println("创建失败：" + e.getMessage());
        }
    }

    /**
     * 2. 存款操作
     */
    public void deposit() {
        System.out.println("\n===== 存款 =====");
        System.out.print("请输入账户ID：");
        String accountId = scanner.nextLine().trim();
        BankAccount32 account = getAccountById(accountId);
        if (account == null) {
            System.out.println("存款失败：未找到账户ID " + accountId + "！");
            return;
        }

        try {
            System.out.print("请输入存款金额：");
            BigDecimal amount = new BigDecimal(scanner.nextLine().trim());
            BigDecimal newBalance = account.deposit(amount);
            // 存款后保存到文件
            saveAccountsToFile();
            System.out.println("存款成功！当前余额：" + newBalance.setScale(2) + "元");
        } catch (NumberFormatException e) {
            System.out.println("输入错误：存款金额必须是数字！");
        } catch (IllegalArgumentException e) {
            System.out.println("存款失败：" + e.getMessage());
        }
    }

    /**
     * 3. 取款操作
     */
    public void withdraw() {
        System.out.println("\n===== 取款 =====");
        System.out.print("请输入账户ID：");
        String accountId = scanner.nextLine().trim();
        BankAccount32 account = getAccountById(accountId);
        if (account == null) {
            System.out.println("取款失败：未找到账户ID " + accountId + "！");
            return;
        }

        try {
            System.out.print("请输入取款金额：");
            BigDecimal amount = new BigDecimal(scanner.nextLine().trim());
            BigDecimal newBalance = account.withdraw(amount);
            // 取款后保存到文件
            saveAccountsToFile();
            System.out.println("取款成功！当前余额：" + newBalance.setScale(2) + "元");
        } catch (NumberFormatException e) {
            System.out.println("输入错误：取款金额必须是数字！");
        } catch (IllegalArgumentException e) {
            System.out.println("取款失败：" + e.getMessage());
        }
    }

    /**
     * 4. 查询账户余额
     */
    public void queryBalance() {
        System.out.println("\n===== 查询余额 =====");
        System.out.print("请输入账户ID：");
        String accountId = scanner.nextLine().trim();
        BankAccount32 account = getAccountById(accountId);
        if (account == null) {
            System.out.println("查询失败：未找到账户ID " + accountId + "！");
            return;
        }
        System.out.println("账户信息：" + account);
    }

    /**
     * 5. 查看所有账户
     */
    public void viewAllAccounts() {
        System.out.println("\n===== 所有账户信息 =====");
        if (accountMap.isEmpty()) {
            System.out.println("暂无账户信息！");
            return;
        }
        accountMap.values().forEach(account -> System.out.println(account));
    }

    /**
     * 6. 模拟多线程并发操作账户（测试线程安全）
     */
    public void simulateMultiThreadOperation() {
        System.out.println("\n===== 模拟多线程并发存取款 =====");
        System.out.print("请输入要测试的账户ID：");
        String accountId = scanner.nextLine().trim();
        BankAccount32 account = getAccountById(accountId);
        if (account == null) {
            System.out.println("测试失败：未找到账户ID " + accountId + "！");
            return;
        }

        System.out.println("测试账户初始余额：" + account.getBalance().setScale(2) + "元");
        System.out.println("开始模拟10个线程并发存款（每个线程存100元）...");

        // 创建10个存款线程
        for (int i = 0; i < 10; i++) {
            new Thread(() -> {
                try {
                    account.deposit(new BigDecimal("100"));
                    System.out.println(Thread.currentThread().getName() + " 存款100元成功");
                } catch (Exception e) {
                    System.out.println(Thread.currentThread().getName() + " 存款失败：" + e.getMessage());
                }
            }, "存款线程-" + (i + 1)).start();
        }

        // 等待所有线程执行完成（简单等待，实际可使用CountDownLatch）
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("多线程操作完成！账户最终余额：" + account.getBalance().setScale(2) + "元");
        // 保存最终数据
        saveAccountsToFile();
    }

    /**
     * 辅助方法：按账户ID查找账户
     */
    private BankAccount32 getAccountById(String accountId) {
        return accountMap.get(accountId);
    }

    /**
     * 将账户信息保存到文件（序列化）
     */
    public synchronized void saveAccountsToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_PATH))) {
            oos.writeObject(accountMap);
            // System.out.println("账户数据已保存到文件：" + FILE_PATH);
        } catch (IOException e) {
            System.out.println("保存文件失败：" + e.getMessage());
        }
    }

    /**
     * 从文件中读取账户信息（反序列化）
     */
    @SuppressWarnings("unchecked")
    public void loadAccountsFromFile() {
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            // 文件不存在则初始化空集合
            return;
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_PATH))) {
            accountMap = (Map<String, BankAccount32>) ois.readObject();
            System.out.println("成功加载 " + accountMap.size() + " 个账户数据！");
        } catch (FileNotFoundException e) {
            System.out.println("文件未找到：" + FILE_PATH);
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("读取文件失败：" + e.getMessage());
        }
    }

    /**
     * 显示系统菜单
     */
    public void showMenu() {
        System.out.println("\n===== 银行账户管理系统 =====");
        System.out.println("1. 创建账户");
        System.out.println("2. 存款");
        System.out.println("3. 取款");
        System.out.println("4. 查询余额");
        System.out.println("5. 查看所有账户");
        System.out.println("6. 模拟多线程并发操作");
        System.out.println("7. 退出系统");
        System.out.print("请选择操作（1-7）：");
    }

    /**
     * 系统主循环
     */
    public void run() {
        while (true) {
            showMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    createAccount();
                    break;
                case "2":
                    deposit();
                    break;
                case "3":
                    withdraw();
                    break;
                case "4":
                    queryBalance();
                    break;
                case "5":
                    viewAllAccounts();
                    break;
                case "6":
                    simulateMultiThreadOperation();
                    break;
                case "7":
                    // 退出前保存数据
                    saveAccountsToFile();
                    System.out.println("退出系统，已保存所有账户数据！");
                    scanner.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("输入错误，请选择1-7的选项！");
            }
        }
    }

    // 主方法：启动系统
    public static void main(String[] args) {
        BankManager32 manager = new BankManager32();
        manager.run();
    }
}