package 二十五_二十八;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * 基础版：固定线程池 + 提交多个任务
 */
public class BasicThreadPoolDemo25 {
    public static void main(String[] args) {
        // 1. 创建固定线程池（核心线程数=3）
        ExecutorService executor = Executors.newFixedThreadPool(3);

        // 2. 提交10个任务到线程池
        for (int i = 0; i < 10; i++) {
            int taskId = i; // 闭包陷阱：需用局部变量接收循环变量
            // 提交Runnable任务
            executor.submit(() -> {
                // 任务逻辑：模拟耗时操作（如业务处理）
                try {
                    Thread.sleep(500); // 模拟任务执行时间
                    System.out.printf("线程[%s] 执行任务%d 完成%n",
                            Thread.currentThread().getName(), taskId);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt(); // 恢复中断状态
                    System.out.println("任务" + taskId + "被中断：" + e.getMessage());
                }
            });
        }

        // 3. 关闭线程池（核心步骤）
        executor.shutdown(); // 拒绝新任务，等待已提交任务执行完成
        // 可选：等待线程池关闭（超时控制）
        /*
        try {
            if (!executor.awaitTermination(5, TimeUnit.SECONDS)) {
                executor.shutdownNow(); // 超时则强制关闭
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
        }
        */
        System.out.println("所有任务已提交，线程池等待执行完成...");
    }
}