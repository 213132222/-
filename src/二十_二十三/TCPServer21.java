package 二十_二十三;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * TCP服务器端：监听端口，接收客户端连接，处理消息交互
 */
public class TCPServer21 {
    // 监听端口（建议选1024以上的端口，避免占用系统端口）
    private static final int PORT = 8888;

    public static void main(String[] args) {
        // ServerSocket用于监听客户端连接
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("=== TCP服务器已启动，监听端口：" + PORT + " ===");
            System.out.println("等待客户端连接...");

            // 阻塞等待客户端连接（accept()方法会一直等待，直到有客户端连接）
            Socket clientSocket = serverSocket.accept();
            System.out.println("✅ 客户端已连接：" + clientSocket.getInetAddress() + ":" + clientSocket.getPort());

            // 处理与客户端的通信（封装为方法，代码更清晰）
            handleClient(clientSocket);

        } catch (IOException e) {
            System.err.println("服务器异常：" + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * 处理单个客户端的消息交互
     * @param clientSocket 客户端套接字
     */
    private static void handleClient(Socket clientSocket) {
        // 使用try-with-resources自动关闭流和套接字
        try (
                // 读取客户端发送的消息
                BufferedReader in = new BufferedReader(
                        new InputStreamReader(clientSocket.getInputStream(), "UTF-8")
                );
                // 向客户端发送消息
                Writer out = new OutputStreamWriter(
                        clientSocket.getOutputStream(), "UTF-8"
                )
        ) {
            // 1. 读取客户端消息
            String clientMsg = in.readLine();
            if (clientMsg == null || clientMsg.isEmpty()) {
                System.out.println("客户端未发送有效消息，关闭连接");
                return;
            }
            System.out.println("📥 收到客户端消息：" + clientMsg);

            // 2. 向客户端发送回复
            String serverReply = "服务器已收到消息：「" + clientMsg + "」，消息长度：" + clientMsg.length() + " 个字符";
            out.write(serverReply + "\n"); // 换行符作为消息结束标记，客户端按行读取
            out.flush(); // 强制刷新缓冲区，确保消息发送出去
            System.out.println("📤 已向客户端发送回复：" + serverReply);

        } catch (IOException e) {
            System.err.println("与客户端通信异常：" + e.getMessage());
            e.printStackTrace();
        } finally {
            try {
                clientSocket.close();
                System.out.println("❌ 与客户端的连接已关闭");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}