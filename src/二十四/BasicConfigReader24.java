package 二十四;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * 基础版：读取.properties配置文件
 */
public class BasicConfigReader24 {
    public static void main(String[] args) {
        // 1. 创建Properties对象
        Properties props = new Properties();

        // 2. 加载配置文件（通过类加载器读取resources下的文件）
        try (InputStream input = BasicConfigReader24.class.getClassLoader().getResourceAsStream("二十四/config.properties")) {
            if (input == null) {
                System.out.println("找不到配置文件：config.properties");
                return;
            }

            // 3. 加载输入流到Properties
            props.load(input);

            // 4. 读取配置项（getString + 类型转换）
            String dbUrl = props.getProperty("db.url");
            String dbUser = props.getProperty("db.username");
            String dbPwd = props.getProperty("db.password");
            int timeout = Integer.parseInt(props.getProperty("app.timeout", "2000")); // 带默认值

            // 5. 输出配置
            System.out.println("数据库URL：" + dbUrl);
            System.out.println("数据库用户名：" + dbUser);
            System.out.println("应用超时时间：" + timeout + "ms");

        } catch (IOException e) {
            e.printStackTrace();
        } catch (NumberFormatException e) {
            System.out.println("配置项类型转换失败：" + e.getMessage());
        }
    }
}