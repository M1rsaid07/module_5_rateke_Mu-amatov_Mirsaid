package sv.service.impl;



import sv.Util.AppUtil;
import sv.service.BookService;

import java.util.Scanner;

public class BookServiceImpl implements BookService {

    private final String BASE_URL = "http://localhost:5050/api/books";
    private final Scanner sc = new Scanner(System.in);

    @Override
    public void createBook() {
        System.out.print("Title: ");
        String title = sc.nextLine();

        System.out.print("Publish year: ");
        int year = sc.nextInt();

        System.out.print("Price: ");
        double price = sc.nextDouble();

        System.out.print("Author ID: ");
        int authorId = sc.nextInt();
        sc.nextLine();

        String body = """
                {
                    "title": "%s",
                    "publishYear": %d,
                    "price": %.2f,
                    "authorId": %d
                }
                """.formatted(title, year, price, authorId);

        System.out.println(AppUtil.sendRequest(BASE_URL, "POST", body));
    }

    @Override
    public void getAllBooks() {
        System.out.println(AppUtil.sendRequest(BASE_URL, "GET", null));
    }

    @Override
    public void getBookById() {
        System.out.print("Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println(AppUtil.sendRequest(BASE_URL + "/" + id, "GET", null));
    }

    @Override
    public void updateBook() {
        System.out.print("Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("New title: ");
        String title = sc.nextLine();

        System.out.print("New publish year: ");
        int year = sc.nextInt();

        System.out.print("New price: ");
        double price = sc.nextDouble();

        System.out.print("New author ID: ");
        int authorId = sc.nextInt();
        sc.nextLine();

        String body = """
                {
                    "title": "%s",
                    "publishYear": %d,
                    "price": %.2f,
                    "authorId": %d
                }
                """.formatted(title, year, price, authorId);

        System.out.println(AppUtil.sendRequest(BASE_URL + "/" + id, "PUT", body));
    }

    @Override
    public void deleteBook() {
        System.out.print("Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println(AppUtil.sendRequest(BASE_URL + "/" + id, "DELETE", null));
    }
}
