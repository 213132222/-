package 十八;

import java.util.Arrays;
import java.util.List;

/**
 * 枚举类型：用户角色，管理不同角色的权限
 */
enum UserRole {
    // 定义枚举常量，每个常量绑定「权限描述」和「具体权限列表」
    ADMIN(
            "系统管理员",
            Arrays.asList("创建用户", "删除用户", "修改用户权限", "查看所有数据", "操作系统配置")
    ),
    USER(
            "普通用户",
            Arrays.asList("查看个人数据", "修改个人信息", "提交订单")
    ),
    GUEST(
            "访客",
            Arrays.asList("浏览公开内容", "查看商品信息")
    );

    // 枚举成员变量（权限描述、权限列表）
    private final String roleDesc; // 角色描述
    private final List<String> permissions; // 该角色的权限列表

    // 枚举构造方法（必须私有，仅内部调用）
    UserRole(String roleDesc, List<String> permissions) {
        this.roleDesc = roleDesc;
        this.permissions = permissions;
    }

    // 公共方法：获取角色描述
    public String getRoleDesc() {
        return roleDesc;
    }

    // 公共方法：获取权限列表
    public List<String> getPermissions() {
        return permissions;
    }

    // 自定义方法：打印角色完整权限信息
    public void printPermissionInfo() {
        System.out.println("===== 角色权限信息 =====");
        System.out.println("角色标识：" + this.name()); // 枚举常量名（ADMIN/USER/GUEST）
        System.out.println("角色名称：" + this.roleDesc);
        System.out.println("拥有权限：");
        for (int i = 0; i < permissions.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + permissions.get(i));
        }
        System.out.println("=======================\n");
    }

    // 静态方法：根据角色标识（字符串）获取枚举对象（便捷方法）
    public static UserRole getRoleByCode(String roleCode) {
        try {
            return UserRole.valueOf(roleCode.toUpperCase()); // 忽略大小写
        } catch (IllegalArgumentException e) {
            System.out.println("无效的角色标识：" + roleCode);
            return null;
        }
    }
}

// 测试类
public class EnumPermissionDemo18 {
    public static void main(String[] args) {
        // 1. 直接使用枚举常量，打印权限信息
        UserRole admin = UserRole.ADMIN;
        admin.printPermissionInfo();

        UserRole user = UserRole.USER;
        user.printPermissionInfo();

        UserRole guest = UserRole.GUEST;
        guest.printPermissionInfo();

        // 2. 遍历所有枚举常量（枚举的values()方法）
        System.out.println("===== 所有角色列表 =====");
        for (UserRole role : UserRole.values()) {
            System.out.println("角色：" + role.name() + " → " + role.getRoleDesc());
        }

        // 3. 根据字符串标识获取角色（实战常用）
        String inputRole = "user"; // 模拟用户输入/数据库查询结果
        UserRole inputUserRole = UserRole.getRoleByCode(inputRole);
        if (inputUserRole != null) {
            System.out.println("\n查询角色 [" + inputRole + "] 的权限：" + inputUserRole.getPermissions());
        }

        // 4. 权限判断（实战场景：校验用户是否有某权限）
        UserRole testRole = UserRole.GUEST;
        if (testRole.getPermissions().contains("修改个人信息")) {
            System.out.println(testRole.getRoleDesc() + " 可修改个人信息");
        } else {
            System.out.println(testRole.getRoleDesc() + " 无修改个人信息权限");
        }
    }
}