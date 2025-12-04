package 十七;

import java.util.LinkedList;
import java.util.Queue;

// 共享缓冲区类：封装生产/消费逻辑和线程通信
class Buffer {
    // 缓冲区容量
    private static final int CAPACITY = 5;
    // 存储数据的队列
    private Queue<Integer> queue = new LinkedList<>();

    // 生产者生产数据
    public synchronized void produce(int data) throws InterruptedException {
        // 缓冲区满时，生产者等待（while循环防止虚假唤醒）
        while (queue.size() == CAPACITY) {
            System.out.println("【缓冲区已满】生产者 " + Thread.currentThread().getName() + " 等待...");
            wait(); // 释放锁，进入等待状态
        }

        // 生产数据
        queue.offer(data);
        System.out.println("【生产】生产者 " + Thread.currentThread().getName() + " 生产了：" + data + "，当前缓冲区大小：" + queue.size());

        // 唤醒所有等待的线程（消费者）
        notifyAll();
    }

    // 消费者消费数据
    public synchronized int consume() throws InterruptedException {
        // 缓冲区空时，消费者等待（while循环防止虚假唤醒）
        while (queue.isEmpty()) {
            System.out.println("【缓冲区为空】消费者 " + Thread.currentThread().getName() + " 等待...");
            wait(); // 释放锁，进入等待状态
        }

        // 消费数据
        int data = queue.poll();
        System.out.println("【消费】消费者 " + Thread.currentThread().getName() + " 消费了：" + data + "，当前缓冲区大小：" + queue.size());

        // 唤醒所有等待的线程（生产者）
        notifyAll();
        return data;
    }
}

// 生产者线程
class Producer extends Thread {
    private Buffer buffer;
    private int produceCount; // 生产次数限制

    public Producer(String name, Buffer buffer, int produceCount) {
        super(name);
        this.buffer = buffer;
        this.produceCount = produceCount;
    }

    @Override
    public void run() {
        for (int i = 1; i <= produceCount; i++) {
            try {
                buffer.produce(i); // 生产数据i
                Thread.sleep(500); // 模拟生产耗时，便于观察效果
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("生产者 " + getName() + " 被中断：" + e.getMessage());
            }
        }
        System.out.println("生产者 " + getName() + " 完成所有生产任务！");
    }
}

// 消费者线程
class Consumer extends Thread {
    private Buffer buffer;
    private int consumeCount; // 消费次数限制

    public Consumer(String name, Buffer buffer, int consumeCount) {
        super(name);
        this.buffer = buffer;
        this.consumeCount = consumeCount;
    }

    @Override
    public void run() {
        for (int i = 1; i <= consumeCount; i++) {
            try {
                buffer.consume(); // 消费数据
                Thread.sleep(800); // 模拟消费耗时，便于观察效果
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("消费者 " + getName() + " 被中断：" + e.getMessage());
            }
        }
        System.out.println("消费者 " + getName() + " 完成所有消费任务！");
    }
}

// 测试类
public class ProducerConsumerDemo17 {
    public static void main(String[] args) {
        // 创建共享缓冲区
        Buffer buffer = new Buffer();

        // 创建生产者线程（2个生产者，各生产5个数据）
        Producer p1 = new Producer("P1", buffer, 5);
        Producer p2 = new Producer("P2", buffer, 5);

        // 创建消费者线程（2个消费者，各消费5个数据）
        Consumer c1 = new Consumer("C1", buffer, 5);
        Consumer c2 = new Consumer("C2", buffer, 5);

        // 启动所有线程
        p1.start();
        p2.start();
        c1.start();
        c2.start();

        // 等待所有线程执行完毕
        try {
            p1.join();
            p2.join();
            c1.join();
            c2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("所有生产/消费任务完成！");
    }
}