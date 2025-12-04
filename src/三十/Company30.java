package 三十;

import java.util.*;

/**
 * 公司类：管理所有员工，实现增删、计算、排序、统计功能
 */
public class Company30 {
    // 存储员工（基于Set去重，List方便排序）
    private final List<Employee30> employeeList = new ArrayList<>();

    /**
     * 添加员工（多态：接收任意Employee30子类）
     */
    public void addEmployee(Employee30 employee) {
        if (employee == null) {
            throw new IllegalArgumentException("员工对象不能为空！");
        }
        // 避免重复添加（基于equals判断）
        if (!employeeList.contains(employee)) {
            employeeList.add(employee);
            System.out.println("添加成功：" + employee.getEmployeeInfo());
        } else {
            System.out.println("添加失败：员工ID " + employee.getEmpId() + " 已存在！");
        }
    }

    /**
     * 删除员工（按ID）
     */
    public boolean removeEmployee(String empId) {
        Iterator<Employee30> iterator = employeeList.iterator();
        while (iterator.hasNext()) {
            Employee30 emp = iterator.next();
            if (emp.getEmpId().equals(empId)) {
                iterator.remove();
                System.out.println("删除成功：员工ID " + empId);
                return true;
            }
        }
        System.out.println("删除失败：未找到员工ID " + empId);
        return false;
    }

    /**
     * 计算所有员工总工资（Stream API）
     */
    public double calculateTotalSalary() {
        return employeeList.stream()
                .mapToDouble(Employee30::calculateSalary)
                .sum();
    }

    /**
     * 按工资从低到高排序员工（Collections.sort + Comparator）
     */
    public List<Employee30> sortEmployeesBySalary() {
        // 复制列表避免修改原数据
        List<Employee30> sortedList = new ArrayList<>(employeeList);
        // 按实际工资升序排序
        Collections.sort(sortedList, Comparator.comparingDouble(Employee30::calculateSalary));
        return sortedList;
    }

    /**
     * 找出工资最高的员工（Stream API）
     */
    public Optional<Employee30> findHighestSalaryEmployee() {
        return employeeList.stream()
                .max(Comparator.comparingDouble(Employee30::calculateSalary));
    }

    /**
     * 找出工资最低的员工（Stream API）
     */
    public Optional<Employee30> findLowestSalaryEmployee() {
        return employeeList.stream()
                .min(Comparator.comparingDouble(Employee30::calculateSalary));
    }

    /**
     * 展示所有员工信息（按工资排序）
     */
    public void showAllEmployees() {
        if (employeeList.isEmpty()) {
            System.out.println("暂无员工信息！");
            return;
        }
        System.out.println("\n========== 员工信息（按工资升序）==========");
        List<Employee30> sortedList = sortEmployeesBySalary();
        sortedList.forEach(emp -> System.out.println(emp.getEmployeeInfo()));
    }

    // 主方法：测试入口
    public static void main(String[] args) {
        // 1. 创建公司对象
        Company30 company = new Company30();

        // 2. 添加不同类型员工（多态）
        Employee30 ftEmp = new FullTimeEmployee30("FT001", "张三", 8000, 3000); // 全职：8000+3000=11000
        Employee30 ptEmp = new PartTimeEmployee30("PT001", "李四", 60, 100);    // 兼职：60×100=6000
        Employee30 slEmp = new SalesEmployee30("SL001", "王五", 4000, 200000);  // 销售：4000+20万×5%=14000
        Employee30 slEmp2 = new SalesEmployee30("SL002", "赵六", 3500, 150000); // 销售：3500+15万×5%=11000

        company.addEmployee(ftEmp);
        company.addEmployee(ptEmp);
        company.addEmployee(slEmp);
        company.addEmployee(slEmp2);
        company.addEmployee(ftEmp); // 重复添加测试

        // 3. 展示排序后的员工信息
        company.showAllEmployees();

        // 4. 统计总工资
        System.out.printf("\n公司本月总工资支出：%.2f元%n", company.calculateTotalSalary());

        // 5. 查找最高/最低工资员工
        company.findHighestSalaryEmployee().ifPresent(emp ->
                System.out.println("\n工资最高员工：" + emp.getEmployeeInfo()));
        company.findLowestSalaryEmployee().ifPresent(emp ->
                System.out.println("工资最低员工：" + emp.getEmployeeInfo()));

        // 6. 删除员工测试
        company.removeEmployee("PT001");
        System.out.println("\n删除兼职员工后，剩余员工信息：");
        company.showAllEmployees();

        // 7. 重新计算总工资
        System.out.printf("\n删除后总工资支出：%.2f元%n", company.calculateTotalSalary());
    }
}