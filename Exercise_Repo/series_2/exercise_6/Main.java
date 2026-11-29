
import java.util.Scanner;

public class AgeOfTheOldest {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int max = 0;
        while (true) {
            String text = scanner.nextLine();
            if (text.equals("")) {
                break;
            }
            String[] arrayText = text.split(",");
            int age = Integer.valueOf(arrayText[1]);
            if (age > max) {
                max = age;
            }
        }

        System.out.println("Age of oldest: " + max);
    }
}
