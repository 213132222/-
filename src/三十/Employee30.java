package 三十;

import java.util.Objects;

/**
 * 抽象员工类：定义员工通用属性和核心抽象方法
 */
public abstract class Employee30 {
    // 通用属性（私有化封装）
    private String empId;    // 员工ID（唯一标识）
    private String name;     // 姓名
    private double baseSalary; // 基础工资

    // 构造器
    public Employee30(String empId, String name, double baseSalary) {
        // 参数合法性校验
        if (empId == null || empId.trim().isEmpty()) {
            throw new IllegalArgumentException("员工ID不能为空！");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("员工姓名不能为空！");
        }
        if (baseSalary < 0) {
            throw new IllegalArgumentException("基础工资不能为负数！");
        }
        this.empId = empId;
        this.name = name;
        this.baseSalary = baseSalary;
    }

    /**
     * 抽象方法：计算实际工资（由子类实现具体规则）
     */
    public abstract double calculateSalary();

    /**
     * 具体方法：获取员工基础信息（代码复用）
     */
    public String getEmployeeInfo() {
        return String.format("【%s】ID：%s，姓名：%s，基础工资：%.2f元，实际工资：%.2f元",
                getEmployeeType(), empId, name, baseSalary, calculateSalary());
    }

    /**
     * 抽象方法：获取员工类型（子类实现，用于信息展示）
     */
    protected abstract String getEmployeeType();

    // 重写equals和hashCode（基于唯一标识empId）
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee30 employee30 = (Employee30) o;
        return Objects.equals(empId, employee30.empId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(empId);
    }

    // getter/setter（仅开放必要的修改权限）
    public String getEmpId() {
        return empId;
    }

    public String getName() {
        return name;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(double baseSalary) {
        if (baseSalary < 0) {
            throw new IllegalArgumentException("基础工资不能为负数！");
        }
        this.baseSalary = baseSalary;
    }
}