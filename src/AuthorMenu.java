import sv.service.impl.AuthorServiceImpl;

import java.util.Scanner;

public class AuthorMenu {

    public void show() {
        Scanner sc = new Scanner(System.in);
        AuthorServiceImpl service = new AuthorServiceImpl();

        while (true) {
            System.out.println("""
                    --- AUTHOR MENU ---
                    1. Add author 🙍‍♂️
                    2. Get all
                    3. Get by ID🆔
                    4. Update
                    5. Delete ❌
                    6. Get by country 🌏
                    0. Back 🔙
                    """);
            System.out.print("Choose: ");
            int c = sc.nextInt();
            sc.nextLine();

            switch (c) {
                case 1 -> service.createAuthor();
                case 2 -> service.getAllAuthors();
                case 3 -> service.getAuthorById();
                case 4 -> service.updateAuthor();
                case 5 -> service.deleteAuthor();
                case 6 -> service.getAuthorsByCountry();
                case 0 -> { return; }
            }
        }
    }
}
