import java.io.Serializable;
import java.util.Objects;

/**
 * 图书实体类：封装图书属性，实现序列化支持文件存储
 */
public class Book31 implements Serializable {
    // 序列化版本号（保证序列化/反序列化兼容）
    private static final long serialVersionUID = 1L;

    // 图书属性
    private String isbn;       // ISBN编号（唯一标识）
    private String bookName;   // 书名
    private String author;     // 作者
    private int stock;         // 库存数量

    // 构造器
    public Book31(String isbn, String bookName, String author, int stock) {
        // 参数校验
        if (isbn == null || isbn.trim().isEmpty()) {
            throw new IllegalArgumentException("ISBN编号不能为空！");
        }
        if (bookName == null || bookName.trim().isEmpty()) {
            throw new IllegalArgumentException("书名不能为空！");
        }
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("作者不能为空！");
        }
        if (stock < 0) {
            throw new IllegalArgumentException("库存数量不能为负数！");
        }
        this.isbn = isbn;
        this.bookName = bookName;
        this.author = author;
        this.stock = stock;
    }

    // 借书方法：库存>0时减少1
    public boolean borrowBook() {
        if (stock > 0) {
            stock--;
            return true;
        }
        return false;
    }

    // 还书方法：库存+1
    public void returnBook() {
        stock++;
    }

    // 重写toString：格式化展示图书信息
    @Override
    public String toString() {
        return String.format("ISBN：%s | 书名：%s | 作者：%s | 库存：%d",
                isbn, bookName, author, stock);
    }

    // 重写equals和hashCode：基于ISBN唯一标识
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Book31 book31 = (Book31) o;
        return Objects.equals(isbn, book31.isbn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isbn);
    }

    // getter/setter
    public String getIsbn() {
        return isbn;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        if (stock < 0) {
            throw new IllegalArgumentException("库存数量不能为负数！");
        }
        this.stock = stock;
    }
}