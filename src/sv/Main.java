import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

       while (true) {
            System.out.println("""
                   1. Author Menu
                    2. Book Menu
                    0. Exit
                    """);

            System.out.print("Choose: ");
            int c = sc.nextInt();
            sc.nextLine();

            switch (c) {
                case 1 -> new AuthorMenu().show();
                case 2 -> new BookMenu().show();
                case 0 -> { return; }
            }
        }
    }
}