package 十二;

// 数字线程：输出 1-10
class NumberThread extends Thread {
    @Override
    public void run() {
        // 线程核心逻辑：输出1到10
        for (int i = 1; i <= 10; i++) {
            System.out.println("数字线程：" + i);
            // 休眠500ms，让输出更易读（模拟业务耗时，体现并发）
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

// 字符线程：输出 A-J
class CharThread extends Thread {
    @Override
    public void run() {
        // A 的 ASCII 码是 65，J 是 74，循环生成 A-J
        for (char c = 'A'; c <= 'J'; c++) {
            System.out.println("字符线程：" + c);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

// 测试类
public class MultiThreadDemo12 {
    public static void main(String[] args) {
        // 创建线程实例
        Thread numberThread = new NumberThread();
        Thread charThread = new CharThread();

        // 启动线程（注意：调用 start() 而非 run()，start() 才会创建新线程）
        numberThread.start();
        charThread.start();

        System.out.println("主线程：两个子线程已启动，并发执行...");
    }
}