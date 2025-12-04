import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;

/**
 * 银行账户实体类：封装账户属性，实现线程安全的存取款
 */
public class BankAccount32 implements Serializable {
    // 序列化版本号（保证序列化/反序列化兼容）
    private static final long serialVersionUID = 1L;

    // 账户属性
    private String accountId;    // 账户ID（唯一标识）
    private String username;     // 用户名
    private BigDecimal balance;  // 账户余额（使用BigDecimal避免浮点精度问题）

    // 构造器
    public BankAccount32(String accountId, String username, BigDecimal initialBalance) {
        // 参数校验
        if (accountId == null || accountId.trim().isEmpty()) {
            throw new IllegalArgumentException("账户ID不能为空！");
        }
        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("用户名不能为空！");
        }
        if (initialBalance == null || initialBalance.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("初始余额不能为负数！");
        }
        this.accountId = accountId;
        this.username = username;
        this.balance = initialBalance;
    }

    /**
     * 存款操作（线程安全）
     * @param amount 存款金额（必须>0）
     * @return 存款后的余额
     */
    public synchronized BigDecimal deposit(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("存款金额必须大于0！");
        }
        balance = balance.add(amount);
        return balance;
    }

    /**
     * 取款操作（线程安全）
     * @param amount 取款金额（必须>0且≤余额）
     * @return 取款后的余额
     * @throws IllegalArgumentException 余额不足时抛出异常
     */
    public synchronized BigDecimal withdraw(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("取款金额必须大于0！");
        }
        if (balance.compareTo(amount) < 0) {
            throw new IllegalArgumentException("账户余额不足！");
        }
        balance = balance.subtract(amount);
        return balance;
    }

    /**
     * 查询余额（线程安全）
     */
    public synchronized BigDecimal getBalance() {
        return balance;
    }

    // 重写toString：格式化展示账户信息
    @Override
    public String toString() {
        return String.format("账户ID：%s | 用户名：%s | 余额：%.2f元",
                accountId, username, balance);
    }

    // 重写equals和hashCode：基于账户ID唯一标识
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        BankAccount32 that = (BankAccount32) o;
        return Objects.equals(accountId, that.accountId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(accountId);
    }

    // getter/setter
    public String getAccountId() {
        return accountId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}