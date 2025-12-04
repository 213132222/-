package 三十;

/**
 * 销售员：基础工资 + 销售提成（销售额 × 5%）
 */
public class SalesEmployee30 extends Employee30 {
    private double salesAmount; // 本月销售额
    private static final double COMMISSION_RATE = 0.05; // 固定提成比例5%

    // 构造器
    public SalesEmployee30(String empId, String name, double baseSalary, double salesAmount) {
        super(empId, name, baseSalary);
        if (salesAmount < 0) {
            throw new IllegalArgumentException("销售额不能为负数！");
        }
        this.salesAmount = salesAmount;
    }

    /**
     * 重写：计算销售员工工资
     */
    @Override
    public double calculateSalary() {
        return getBaseSalary() + salesAmount * COMMISSION_RATE;
    }

    /**
     * 重写：获取员工类型
     */
    @Override
    protected String getEmployeeType() {
        return "销售员";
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
    public double getSalesAmount() {
        return salesAmount;
    }

    public void setSalesAmount(double salesAmount) {
        if (salesAmount < 0) {
            throw new IllegalArgumentException("销售额不能为负数！");
        }
        this.salesAmount = salesAmount;
    }
}