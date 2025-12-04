package 二十九;

/**
 * 矩形类：实现 Shape 接口
 */
public class Rectangle29 implements Shape29 {
    // 成员变量：长、宽
    private double length;
    private double width;

    // 构造器
    public Rectangle29(double length, double width) {
        // 合法性校验
        if (length <= 0 || width <= 0) {
            throw new IllegalArgumentException("长和宽必须大于0！");
        }
        this.length = length;
        this.width = width;
    }

    // 计算面积：长 * 宽
    @Override
    public double calculateArea() {
        return length * width;
    }

    // 计算周长：2*(长+宽)
    @Override
    public double calculatePerimeter() {
        return 2 * (length + width);
    }

    // 获取图形名称
    @Override
    public String getShapeName() {
        return "矩形";
    }

    // 显示图形信息
    @Override
    public void displayInfo() {
        System.out.println("===== " + getShapeName() + "信息 =====");
        System.out.println("长：" + length + "，宽：" + width);
        System.out.printf("面积：%.2f%n", calculateArea());
        System.out.printf("周长：%.2f%n", calculatePerimeter());
    }

    // getter/setter
    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        if (length <= 0) {
            throw new IllegalArgumentException("长必须大于0！");
        }
        this.length = length;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        if (width <= 0) {
            throw new IllegalArgumentException("宽必须大于0！");
        }
        this.width = width;
    }
}