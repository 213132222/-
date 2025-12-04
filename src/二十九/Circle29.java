package 二十九;

/**
 * 圆形类：实现 Shape 接口
 */
public class Circle29 implements Shape29 {
    // 常量：圆周率
    private static final double PI = Math.PI;
    // 成员变量：半径
    private double radius;

    // 构造器
    public Circle29(double radius) {
        // 合法性校验
        if (radius <= 0) {
            throw new IllegalArgumentException("半径必须大于0！");
        }
        this.radius = radius;
    }

    // 计算面积：π * r²
    @Override
    public double calculateArea() {
        return PI * radius * radius;
    }

    // 计算周长：2 * π * r
    @Override
    public double calculatePerimeter() {
        return 2 * PI * radius;
    }

    // 获取图形名称
    @Override
    public String getShapeName() {
        return "圆形";
    }

    // 显示图形信息（复用接口方法，统一格式）
    @Override
    public void displayInfo() {
        System.out.println("===== " + getShapeName() + "信息 =====");
        System.out.println("半径：" + radius);
        System.out.printf("面积：%.2f%n", calculateArea());
        System.out.printf("周长：%.2f%n", calculatePerimeter());
    }

    // getter/setter（可选，便于修改属性）
    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        if (radius <= 0) {
            throw new IllegalArgumentException("半径必须大于0！");
        }
        this.radius = radius;
    }
}