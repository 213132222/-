package 二十九;

/**
 * 图形接口：定义所有图形必须实现的核心方法
 */
public interface Shape29 {
    /**
     * 计算面积
     * @return 图形面积
     */
    double calculateArea();

    /**
     * 计算周长
     * @return 图形周长
     */
    double calculatePerimeter();

    /**
     * 获取图形名称
     * @return 图形名称（如"圆形"、"矩形"）
     */
    String getShapeName();

    /**
     * 显示图形完整信息（面积+周长）
     */
    void displayInfo();
}