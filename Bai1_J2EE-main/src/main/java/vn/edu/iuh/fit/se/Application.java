package vn.edu.iuh.fit.se;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.stream.Collectors;

public class Application {
    private static final List<Book> books = new ArrayList<>();
    // Use default charset for Scanner to better match system console input encoding
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Enable UTF-8 for System.out
        try {
            System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        } catch (Exception e) {
            e.printStackTrace();
        }

        initData();
        int choice;
        do {
            System.out.println("""

                    ========= MENU =========
                    1. Them 1 cuon sach
                    2. Xoa 1 cuon sach
                    3. Thay doi cuon sach
                    4. Xuat thong tin tat ca cac cuon sach
                    5. Tim cuon sach co tua de chua chu "Lap trinh"
                    6. Lay sach theo gia va so luong k
                    7. Tim sach theo danh sach tac gia
                    0. Thoat
                    ========================
                    """);
            System.out.print("Chon chuc nang: ");
            try {
                String input = scanner.nextLine();
                if (input.trim().isEmpty()) {
                    choice = -1;
                } else {
                    choice = Integer.parseInt(input);
                }
            } catch (NumberFormatException e) {
                choice = -1;
            }

            switch (choice) {
                case 1 -> addBook();
                case 2 -> deleteBook();
                case 3 -> updateBook();
                case 4 -> showAllBooks();
                case 5 -> searchByTitle();
                case 6 -> searchByPrice();
                case 7 -> searchByAuthors();
                case 0 -> System.out.println("Ket thuc chuong trinh.");
                default -> System.out.println("Lua chon khong hop le!");
            }
        } while (choice != 0);
    }

    private static void initData() {
        books.add(new Book(1, "Lap trinh Java", "Author A", 50000));
        books.add(new Book(2, "Lap trinh Python", "Author B", 60000));
        books.add(new Book(3, "Cau truc du lieu", "Author A", 45000));
        books.add(new Book(4, "Mang may tinh", "Author C", 70000));
        books.add(new Book(5, "Lap trinh web", "Author B", 55000));
    }

    private static void addBook() {
        System.out.println("--- Them sach moi ---");
        Book book = input();
        books.add(book);
        System.out.println("Da them sach thanh cong.");
    }

    private static Book input() {
        try {
            System.out.print("Nhap ID: ");
            int id = Integer.parseInt(scanner.nextLine());
            System.out.print("Nhap Ten sach: ");
            String title = scanner.nextLine();
            System.out.print("Nhap Tac gia: ");
            String author = scanner.nextLine();
            System.out.print("Nhap Gia: ");
            double price = Double.parseDouble(scanner.nextLine());
            return new Book(id, title, author, price);
        } catch (NumberFormatException e) {
            System.out.println("Du lieu nhap khong hop le.");
            return new Book(); // Return empty or handle better logic
        }
    }

    private static void deleteBook() {
        System.out.print("Nhap ID sach can xoa: ");
        try {
            int id = Integer.parseInt(scanner.nextLine());
            boolean removed = books.removeIf(b -> b.getId() == id);
            if (removed) {
                System.out.println("Da xoa sach co ID " + id);
            } else {
                System.out.println("Khong tim thay sach co ID " + id);
            }
        } catch (NumberFormatException e) {
            System.out.println("ID khong hop le.");
        }
    }

    private static void updateBook() {
        System.out.print("Nhap ID sach can sua: ");
        try {
            int id = Integer.parseInt(scanner.nextLine());
            Book book = books.stream().filter(b -> b.getId() == id).findFirst().orElse(null);
            if (book != null) {
                System.out.println("Thong tin hien tai: " + book);
                System.out.print("Nhap Ten sach moi (Enter de giu nguyen): ");
                String title = scanner.nextLine();
                if (!title.isEmpty())
                    book.setTitle(title);

                System.out.print("Nhap Tac gia moi (Enter de giu nguyen): ");
                String author = scanner.nextLine();
                if (!author.isEmpty())
                    book.setAuthor(author);

                System.out.print("Nhap Gia moi (-1 de giu nguyen): ");
                String priceStr = scanner.nextLine();
                if (!priceStr.isEmpty()) {
                    double price = Double.parseDouble(priceStr);
                    if (price != -1)
                        book.setPrice(price);
                }
                System.out.println("CCap nhat thanh cong.");
            } else {
                System.out.println("Khong tim thay sach co ID " + id + ".");
            }
        } catch (NumberFormatException e) {
            System.out.println("Loi nhap lieu.");
        }
    }

    private static void showAllBooks() {
        System.out.println("--- Danh sach tat ca cac cuon sach---");
        books.forEach(Application::output);
    }

    private static void output(Book b) {
        System.out.printf("""
                ID: %d
                Title: %s
                Author: %s
                Price: %.2f
                --------------------
                """, b.getId(), b.getTitle(), b.getAuthor(), b.getPrice());
    }

    private static void searchByTitle() {
        System.out.println("--- Sach co tua de chua 'Lap trinh' ---");
        books.stream()
                .filter(b -> b.getTitle().toLowerCase().contains("lap trinh"))
                .forEach(Application::output);
    }

    private static void searchByPrice() {
        try {
            System.out.print("Nhap so luong sach K: ");
            int k = Integer.parseInt(scanner.nextLine());
            System.out.print("Nhap muc gia P: ");
            double p = Double.parseDouble(scanner.nextLine());

            System.out.println("--- Top " + k + " sach co gia <= " + p + " ---");
            books.stream()
                    .filter(b -> b.getPrice() <= p)
                    .limit(k)
                    .forEach(Application::output);
        } catch (NumberFormatException e) {
            System.out.println("Du lieu nhap khong hop le.");
        }
    }

    private static void searchByAuthors() {
        System.out.println("Nhap danh sach tac gia (cach nhau boi dau phay): ");
        String line = scanner.nextLine();
        Set<String> authorSet = Arrays.stream(line.split(","))
                .map(String::trim)
                .collect(Collectors.toSet());

        System.out.println("--- Sach cua cac tac gia: " + authorSet + " ---");
        books.stream()
                .filter(b -> authorSet.contains(b.getAuthor()))
                .forEach(Application::output);
    }
}
