import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        
        // implement here the program that allows the user to enter 
        // book information and to examine them
        Scanner scanner = new Scanner(System.in);
        ArrayList<Books> bookList = new ArrayList<>();

        while (true) {
            System.out.print("Title: ");
            String title = scanner.nextLine();
            if (title.equals("")) {
                break;
            }

            System.out.print("Pages: ");
            int pages = Integer.valueOf(scanner.nextLine());

            System.out.print("Publication year: ");
            int pYear = Integer.valueOf(scanner.nextLine());

            bookList.add(new Books(title, pages, pYear));
        }

        System.out.print("What information will be printed? ");
        String information = scanner.nextLine();

        if (information.equals("everything")) {
            for (Books book : bookList) {
                System.out.println(book);
            }
        } else if (information.equals("name")) {
            for (Books book : bookList) {
                System.out.println(book.getName());
            }
        }

    }
}

