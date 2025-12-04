package 二十九;

/**
 * 三角形类：实现 Shape 接口
 * 注：需满足三角形三边关系（任意两边之和大于第三边）
 */
public class Triangle29 implements Shape29 {
    // 成员变量：三边长度
    private double sideA;
    private double sideB;
    private double sideC;

    // 构造器
    public Triangle29(double sideA, double sideB, double sideC) {
        // 合法性校验（三角形三边关系）
        if (!isValidTriangle(sideA, sideB, sideC)) {
            throw new IllegalArgumentException("三边不满足三角形条件！");
        }
        this.sideA = sideA;
        this.sideB = sideB;
        this.sideC = sideC;
    }

    // 校验是否为有效三角形
    private boolean isValidTriangle(double a, double b, double c) {
        return a > 0 && b > 0 && c > 0
                && (a + b > c)
                && (a + c > b)
                && (b + c > a);
    }

    // 计算面积：海伦公式 S = √[p(p-a)(p-b)(p-c)]，其中 p=(a+b+c)/2
    @Override
    public double calculateArea() {
        double p = (sideA + sideB + sideC) / 2;
        return Math.sqrt(p * (p - sideA) * (p - sideB) * (p - sideC));
    }

    // 计算周长：三边之和
    @Override
    public double calculatePerimeter() {
        return sideA + sideB + sideC;
    }

    // 获取图形名称
    @Override
    public String getShapeName() {
        return "三角形";
    }

    // 显示图形信息
    @Override
    public void displayInfo() {
        System.out.println("===== " + getShapeName() + "信息 =====");
        System.out.println("三边：" + sideA + "、" + sideB + "、" + sideC);
        System.out.printf("面积：%.2f%n", calculateArea());
        System.out.printf("周长：%.2f%n", calculatePerimeter());
    }

    // getter/setter（修改边时需重新校验）
    public double getSideA() {
        return sideA;
    }

    public void setSideA(double sideA) {
        if (!isValidTriangle(sideA, sideB, sideC)) {
            throw new IllegalArgumentException("修改后三边不满足三角形条件！");
        }
        this.sideA = sideA;
    }

    public double getSideB() {
        return sideB;
    }

    public void setSideB(double sideB) {
        if (!isValidTriangle(sideA, sideB, sideC)) {
            throw new IllegalArgumentException("修改后三边不满足三角形条件！");
        }
        this.sideB = sideB;
    }

    public double getSideC() {
        return sideC;
    }

    public void setSideC(double sideC) {
        if (!isValidTriangle(sideA, sideB, sideC)) {
            throw new IllegalArgumentException("修改后三边不满足三角形条件！");
        }
        this.sideC = sideC;
    }
}