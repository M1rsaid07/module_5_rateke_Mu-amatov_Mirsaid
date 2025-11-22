package sv.service.impl;



import sv.Util.AppUtil;
import sv.service.AuthorService;

import java.util.Scanner;

public class AuthorServiceImpl implements AuthorService {

    private final String BASE_URL = "http://localhost:5050/api/authors";
    private final Scanner sc = new Scanner(System.in);

    @Override
    public void createAuthor() {
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Birth year: ");
        int by = sc.nextInt();
        sc.nextLine();
        System.out.print("Country: ");
        String country = sc.nextLine();

        String body = """
                {
                "name": "%s",
                "birthYear": %d,
                "country": "%s"
                }
                
                """.formatted(name, by, country);

        System.out.println(AppUtil.sendRequest(BASE_URL, "POST", body));
    }

    @Override
    public void getAllAuthors() {
        System.out.println(AppUtil.sendRequest(BASE_URL, "GET", null));
    }

    @Override
    public void getAuthorById() {
        System.out.print("ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.println(AppUtil.sendRequest(BASE_URL + "/" + id, "GET", null));
    }

    @Override
    public void updateAuthor() {
        System.out.print("ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("New Name: ");
        String name = sc.nextLine();
        System.out.print("New Birth Year: ");
        int by = sc.nextInt();
        sc.nextLine();
        System.out.print("New Country: ");
        String country = sc.nextLine();

        String body = """
                {
                "name": "%s",
                "birthYear": %d,
                "country": "%s"
                }
                """.formatted(name, by, country);

        System.out.println(AppUtil.sendRequest(BASE_URL + "/" + id, "PUT", body));
    }

    @Override
    public void deleteAuthor() {
        System.out.print("ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println(AppUtil.sendRequest(BASE_URL + "/" + id, "DELETE", null));
    }

    @Override
    public void getAuthorsByCountry() {
        System.out.print("Country: ");
        String country = sc.nextLine();

        String url = BASE_URL + "?country=" + country;

        System.out.println(AppUtil.sendRequest(url, "GET", null));
    }
}
