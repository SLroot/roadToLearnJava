
import java.util.Scanner;

public class AVClub {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            String text = scanner.nextLine();
            if (text.equals("")) {
                break;
            }

            String[] arrayText = text.split(" ");
            for (String s : arrayText) {
                if (s.contains("av")) {
                    System.out.println(s);
                }
            }
        }

    }
}
