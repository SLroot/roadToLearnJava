
import java.util.Scanner;

public class NameOfTheOldest {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int max = -1;
        String name = "";
        while (true) {
            String text = scanner.nextLine();
            if (text.equals("")) {
                break;
            }

            String[] arrayText = text.split(",");
            int age = Integer.valueOf(arrayText[1]);

            if (age > max) {
                max = age;
                name = arrayText[0];
            }
        }

        System.out.println("Name of the oldest: " + name);
    }
}

