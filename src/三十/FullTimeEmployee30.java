package 三十;

/**
 * 全职员工：基础工资 + 绩效奖金
 */
public class FullTimeEmployee30 extends Employee30 {
    private double performanceBonus; // 绩效奖金

    // 构造器
    public FullTimeEmployee30(String empId, String name, double baseSalary, double performanceBonus) {
        super(empId, name, baseSalary);
        if (performanceBonus < 0) {
            throw new IllegalArgumentException("绩效奖金不能为负数！");
        }
        this.performanceBonus = performanceBonus;
    }

    /**
     * 重写：计算全职员工工资
     */
    @Override
    public double calculateSalary() {
        return getBaseSalary() + performanceBonus;
    }

    /**
     * 重写：获取员工类型
     */
    @Override
    protected String getEmployeeType() {
        return "全职员工";
    }

    // 重写equals/hashCode（复用父类逻辑，仅基于empId）
    @Override
    public boolean equals(Object o) {
        return super.equals(o);
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    // getter/setter
    public double getPerformanceBonus() {
        return performanceBonus;
    }

    public void setPerformanceBonus(double performanceBonus) {
        if (performanceBonus < 0) {
            throw new IllegalArgumentException("绩效奖金不能为负数！");
        }
        this.performanceBonus = performanceBonus;
    }
}