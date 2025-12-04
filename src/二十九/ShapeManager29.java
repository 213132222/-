package 二十九;

import java.util.ArrayList;
import java.util.List;

/**
 * 图形管理器：统一管理所有图形，测试接口多态特性
 */
public class ShapeManager29 {
    // 存储所有图形（接口类型列表，体现多态）
    private List<Shape29> shapeList;

    // 构造器
    public ShapeManager29() {
        shapeList = new ArrayList<>();
    }

    /**
     * 添加图形到管理器
     * @param shape 任意实现 Shape 接口的图形对象
     */
    public void addShape(Shape29 shape) {
        shapeList.add(shape);
    }

    /**
     * 批量显示所有图形的信息（核心：多态调用）
     */
    public void displayAllShapes() {
        System.out.println("\n========== 所有图形信息汇总 ==========");
        for (Shape29 shape : shapeList) {
            // 多态：运行时调用具体子类的 displayInfo 方法
            shape.displayInfo();
            System.out.println("----------------------------------");
        }
    }

    /**
     * 计算所有图形的总面积
     * @return 总面积
     */
    public double calculateTotalArea() {
        double totalArea = 0;
        for (Shape29 shape : shapeList) {
            totalArea += shape.calculateArea();
        }
        return totalArea;
    }

    /**
     * 计算所有图形的总周长
     * @return 总周长
     */
    public double calculateTotalPerimeter() {
        double totalPerimeter = 0;
        for (Shape29 shape : shapeList) {
            totalPerimeter += shape.calculatePerimeter();
        }
        return totalPerimeter;
    }

    // 主方法：测试入口
    public static void main(String[] args) {
        // 1. 创建图形管理器
        ShapeManager29 manager = new ShapeManager29();

        // 2. 添加不同图形（多态：子类对象赋值给接口类型）
        Shape29 circle = new Circle29(5); // 半径5的圆形
        Shape29 rectangle = new Rectangle29(4, 6); // 长4宽6的矩形
        Shape29 triangle = new Triangle29(3, 4, 5); // 直角三角形

        manager.addShape(circle);
        manager.addShape(rectangle);
        manager.addShape(triangle);

        // 3. 显示所有图形信息（多态调用）
        manager.displayAllShapes();

        // 4. 计算汇总信息
        System.out.printf("所有图形总面积：%.2f%n", manager.calculateTotalArea());
        System.out.printf("所有图形总周长：%.2f%n", manager.calculateTotalPerimeter());

        // 5. 单独测试图形修改（可选）
        System.out.println("\n===== 修改圆形半径后 =====");
        Circle29 c = (Circle29) circle; // 向下转型修改属性
        c.setRadius(6);
        c.displayInfo();
    }
}