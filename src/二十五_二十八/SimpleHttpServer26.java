package 二十五_二十八;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * 基础版：单线程 HTTP 服务器（处理 GET 请求）
 */
public class SimpleHttpServer26 {
    // 监听端口
    private static final int PORT = 8080;

    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("HTTP 服务器已启动，监听端口：" + PORT);
            System.out.println("访问地址：http://localhost:" + PORT);

            // 循环监听客户端连接（单线程，一次处理一个请求）
            while (true) {
                // 阻塞等待客户端连接
                Socket clientSocket = serverSocket.accept();
                System.out.println("\n新客户端连接：" + clientSocket.getInetAddress());

                // 处理客户端请求
                handleRequest(clientSocket);
            }
        } catch (IOException e) {
            System.err.println("服务器启动失败：" + e.getMessage());
        }
    }

    /**
     * 处理单个客户端的 HTTP 请求
     */
    private static void handleRequest(Socket clientSocket) {
        try (
                // 读取客户端请求
                BufferedReader in = new BufferedReader(
                        new InputStreamReader(clientSocket.getInputStream()));
                // 向客户端写入响应
                OutputStream out = clientSocket.getOutputStream()
        ) {
            // 1. 解析 HTTP 请求行（第一行）
            String requestLine = in.readLine();
            if (requestLine == null || requestLine.isEmpty()) {
                return;
            }
            System.out.println("请求行：" + requestLine);

            // 拆分请求行：GET /index.html HTTP/1.1
            String[] requestParts = requestLine.split(" ");
            String method = requestParts[0]; // 请求方法（GET/POST）
            String path = requestParts[1];   // 请求路径（/ 或 /index.html）

            // 2. 跳过剩余请求头（简化处理，仅解析请求行）
            while (in.ready() && !in.readLine().isEmpty()) {
                // 空循环，跳过所有请求头
            }

            // 3. 构造 HTTP 响应
            String responseContent;
            String statusLine;

            // 根据请求路径返回不同内容
            if (method.equals("GET")) {
                if (path.equals("/") || path.equals("/index.html")) {
                    // 200 成功响应
                    statusLine = "HTTP/1.1 200 OK\r\n";
                    responseContent = "<html><body>" +
                            "<h1>Hello, HTTP Server!</h1>" +
                            "<p>请求路径：" + path + "</p>" +
                            "<p>当前时间：" + System.currentTimeMillis() + "</p>" +
                            "</body></html>";
                } else {
                    // 404 未找到
                    statusLine = "HTTP/1.1 404 Not Found\r\n";
                    responseContent = "<html><body><h1>404 - 页面不存在</h1></body></html>";
                }
            } else {
                // 405 方法不允许
                statusLine = "HTTP/1.1 405 Method Not Allowed\r\n";
                responseContent = "<html><body><h1>405 - 仅支持 GET 请求</h1></body></html>";
            }

            // 4. 构造响应头
            String responseHeaders = "Content-Type: text/html; charset=UTF-8\r\n" +
                    "Content-Length: " + responseContent.getBytes().length + "\r\n" +
                    "Connection: close\r\n" + // 关闭连接
                    "\r\n"; // 空行分隔响应头和响应体

            // 5. 拼接完整响应并发送
            String response = statusLine + responseHeaders + responseContent;
            out.write(response.getBytes());
            out.flush();

            System.out.println("响应已发送，状态码：" + statusLine.split(" ")[1]);

        } catch (IOException e) {
            System.err.println("处理请求失败：" + e.getMessage());
        } finally {
            try {
                clientSocket.close(); // 关闭客户端连接
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}