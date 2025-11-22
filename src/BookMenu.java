import sv.service.impl.BookServiceImpl;

import java.util.Scanner;

public class BookMenu {

    public void show() {
        Scanner sc = new Scanner(System.in);
        BookServiceImpl service = new BookServiceImpl();

        while (true) {
            System.out.println("""
                    --- BOOK MENU ---
                    1. Add book 📑
                    2. Get all books
                    3. Get book by ID 🆔
                    4. Update book
                    5. Delete book ❌
                    0. Back 🔙
                    """);

            System.out.print("Choose: ");
            int c = sc.nextInt();
            sc.nextLine();

            switch (c) {
                case 1 -> service.createBook();
                case 2 -> service.getAllBooks();
                case 3 -> service.getBookById();
                case 4 -> service.updateBook();
                case 5 -> service.deleteBook();
                case 0 -> { return; }
            }
        }
    }
}
