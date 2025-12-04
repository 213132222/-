import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

/**
 * 图书管理系统核心类：实现所有业务功能
 */
public class BookManager31 {
    // 存储图书的集合
    private List<Book31> bookList;
    // 持久化文件路径
    private static final String FILE_PATH = "books.dat";
    // 控制台扫描器
    private Scanner scanner;

    // 构造器：初始化集合，加载文件中的图书数据
    public BookManager31() {
        bookList = new ArrayList<>();
        scanner = new Scanner(System.in);
        // 启动时加载文件中的图书数据
        loadBooksFromFile();
    }

    /**
     * 1. 添加图书
     */
    public void addBook() {
        System.out.println("\n===== 添加图书 =====");
        try {
            System.out.print("请输入ISBN编号：");
            String isbn = scanner.nextLine().trim();
            System.out.print("请输入书名：");
            String bookName = scanner.nextLine().trim();
            System.out.print("请输入作者：");
            String author = scanner.nextLine().trim();
            System.out.print("请输入库存数量：");
            int stock = Integer.parseInt(scanner.nextLine().trim());

            Book31 newBook = new Book31(isbn, bookName, author, stock);
            // 避免重复添加（基于ISBN）
            if (bookList.contains(newBook)) {
                System.out.println("添加失败：ISBN " + isbn + " 已存在！");
                return;
            }
            bookList.add(newBook);
            // 添加后立即保存到文件
            saveBooksToFile();
            System.out.println("添加成功！");
        } catch (NumberFormatException e) {
            System.out.println("输入错误：库存数量必须是整数！");
        } catch (IllegalArgumentException e) {
            System.out.println("添加失败：" + e.getMessage());
        }
    }

    /**
     * 2. 查看所有图书（按ISBN升序）
     */
    public void viewAllBooks() {
        System.out.println("\n===== 所有图书信息（按ISBN升序） =====");
        if (bookList.isEmpty()) {
            System.out.println("暂无图书信息！");
            return;
        }
        // 按ISBN升序排序
        Collections.sort(bookList, Comparator.comparing(Book31::getIsbn));
        // 遍历展示
        for (int i = 0; i < bookList.size(); i++) {
            System.out.println((i + 1) + ". " + bookList.get(i));
        }
    }

    /**
     * 3. 借书功能
     */
    public void borrowBook() {
        System.out.println("\n===== 借书 =====");
        System.out.print("请输入要借的图书ISBN编号：");
        String isbn = scanner.nextLine().trim();

        // 查找对应图书
        Book31 targetBook = findBookByIsbn(isbn);
        if (targetBook == null) {
            System.out.println("借书失败：未找到ISBN " + isbn + " 的图书！");
            return;
        }

        // 尝试借书
        if (targetBook.borrowBook()) {
            System.out.println("借书成功！《" + targetBook.getBookName() + "》剩余库存：" + targetBook.getStock());
            // 借书后保存到文件
            saveBooksToFile();
        } else {
            System.out.println("借书失败：《" + targetBook.getBookName() + "》库存不足！");
        }
    }

    /**
     * 4. 还书功能
     */
    public void returnBook() {
        System.out.println("\n===== 还书 =====");
        System.out.print("请输入要还的图书ISBN编号：");
        String isbn = scanner.nextLine().trim();

        // 查找对应图书
        Book31 targetBook = findBookByIsbn(isbn);
        if (targetBook == null) {
            System.out.println("还书失败：未找到ISBN " + isbn + " 的图书！");
            return;
        }

        // 还书
        targetBook.returnBook();
        System.out.println("还书成功！《" + targetBook.getBookName() + "》当前库存：" + targetBook.getStock());
        // 还书后保存到文件
        saveBooksToFile();
    }

    /**
     * 5. 将图书信息保存到文件（序列化）
     */
    public void saveBooksToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_PATH))) {
            oos.writeObject(bookList);
            // System.out.println("图书数据已保存到文件：" + FILE_PATH);
        } catch (IOException e) {
            System.out.println("保存文件失败：" + e.getMessage());
        }
    }

    /**
     * 从文件中读取图书信息（反序列化）
     */
    @SuppressWarnings("unchecked")
    public void loadBooksFromFile() {
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            // 文件不存在则初始化空集合
            return;
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_PATH))) {
            bookList = (List<Book31>) ois.readObject();
            System.out.println("成功加载 " + bookList.size() + " 本图书数据！");
        } catch (FileNotFoundException e) {
            System.out.println("文件未找到：" + FILE_PATH);
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("读取文件失败：" + e.getMessage());
        }
    }

    /**
     * 辅助方法：按ISBN查找图书
     */
    private Book31 findBookByIsbn(String isbn) {
        for (Book31 book : bookList) {
            if (book.getIsbn().equals(isbn)) {
                return book;
            }
        }
        return null;
    }

    /**
     * 显示系统菜单
     */
    public void showMenu() {
        System.out.println("\n===== 图书管理系统 =====");
        System.out.println("1. 添加图书");
        System.out.println("2. 查看所有图书");
        System.out.println("3. 借书");
        System.out.println("4. 还书");
        System.out.println("5. 退出系统");
        System.out.print("请选择操作（1-5）：");
    }

    /**
     * 系统主循环
     */
    public void run() {
        while (true) {
            showMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    addBook();
                    break;
                case "2":
                    viewAllBooks();
                    break;
                case "3":
                    borrowBook();
                    break;
                case "4":
                    returnBook();
                    break;
                case "5":
                    // 退出前保存数据
                    saveBooksToFile();
                    System.out.println("退出系统，已保存所有图书数据！");
                    scanner.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("输入错误，请选择1-5的选项！");
            }
        }
    }

    // 主方法：启动系统
    public static void main(String[] args) {
        BookManager31 manager = new BookManager31();
        manager.run();
    }
}