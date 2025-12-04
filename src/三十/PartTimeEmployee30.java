package 三十;

/**
 * 兼职员工：时薪 × 工作小时数（基础工资存储时薪）
 */
public class PartTimeEmployee30 extends Employee30 {
    private double workHours; // 本月工作小时数

    // 构造器（baseSalary为“时薪”）
    public PartTimeEmployee30(String empId, String name, double hourlyWage, double workHours) {
        super(empId, name, hourlyWage);
        if (workHours < 0) {
            throw new IllegalArgumentException("工作小时数不能为负数！");
        }
        this.workHours = workHours;
    }

    /**
     * 重写：计算兼职工资
     */
    @Override
    public double calculateSalary() {
        return getBaseSalary() * workHours;
    }

    /**
     * 重写：获取员工类型
     */
    @Override
    protected String getEmployeeType() {
        return "兼职员工";
    }

    // 重写equals/hashCode
    @Override
    public boolean equals(Object o) {
        return super.equals(o);
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    // getter/setter
    public double getWorkHours() {
        return workHours;
    }

    public void setWorkHours(double workHours) {
        if (workHours < 0) {
            throw new IllegalArgumentException("工作小时数不能为负数！");
        }
        this.workHours = workHours;
    }
}