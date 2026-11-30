import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    static String input = "";
    public static void main(String[] args) {

        while (true) {
            menu();
            System.out.print("enter your choose: ");
            int choose = Integer.valueOf(scanner.nextLine());
            System.out.println("-------");   // 7 times


            if (choose == 1) {
                input = enterString();
            } else if (choose == 2) {
                count(input);
            }
        }

    }

    public static void menu() {
        System.out.println("1) Enter new text ");
        System.out.println("2) Basic counts ");
        System.out.println("3) Reverse & palindrome check ");
        System.out.println("4) Capitalize each word ");
        System.out.println("5) Word frequency ");
        System.out.println("6) Find & replace ");
        System.out.println("0) Exit");
    }

    public static String enterString() {
        System.out.print("enter string: ");
        String text = scanner.nextLine();
        return text;
    }

    public static void count(String text) {
        System.out.println("with spaces: ");
        int count_1 = text.length();
        System.out.println(count_1);

        System.out.println("Without spaces: ");
        int count_2 = text.replace(" ", "").length();
        System.out.println(count_2);

        System.out.println("Count of words: ");
        String[] array = text.split(" ");
        System.out.println(array.length);

        
    }
}