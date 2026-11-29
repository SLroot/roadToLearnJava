
import java.util.ArrayList;
import java.util.Scanner;

public class PersonalDetails {

    public static void main(String[] args) {

        // we can write this program easily with 2 arraylists.

        Scanner scanner = new Scanner(System.in);
        int longest = 0;
        int sum = 0;
        String longestName = "";
        int count = 0;

        while (true) {
            String text = scanner.nextLine();
            if (text.equals("")) {
                break;
            }

            String[] arrayText = text.split(",");
            if (arrayText[0].length() > longest) {
                longestName = arrayText[0];
                longest = arrayText[0].length();
            }

            int age = Integer.valueOf(arrayText[1]);
            count = count + 1;
            sum = sum + age;
        }

        double average = (double) sum / count;

        System.out.println("Longest name: " + longestName);
        System.out.println(average);
    }
}

