import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    static String input = "";
    public static void main(String[] args) {

        while (true) {
            menu();
            System.out.println("-------");
            System.out.print("enter your choose: ");
            int choose = Integer.valueOf(scanner.nextLine());
            System.out.println("-------");   // 7 times


            if (choose == 1) {
                input = enterString();
            } else if (choose == 2) {
                count(input);
            } else if (choose == 3) {
                toReverseAndPalindrome(input);
            } else if (choose == 4) {
                StringToCapitalize(input);
            } else if (choose == 0) {
                System.out.println("Good bye");
                break;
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

    // 1
    public static String enterString() {
        System.out.print("enter string: ");
        String text = scanner.nextLine();
        return text;
    }

    // 2
    public static void count(String text) {
        System.out.println(text);
        System.out.println("-------");
        System.out.println("with spaces: ");
        int count_1 = text.length();
        System.out.println(count_1);

        System.out.println("Without spaces: ");
        int count_2 = text.replace(" ", "").length();
        System.out.println(count_2);

        System.out.println("Count of words: ");
        String[] array = text.split(" ");
        System.out.println(array.length);

        char[] ch = text.toCharArray();
        int countOfVowels = 0;
        int upperCases = 0;
        for (char c : ch) {
            if (Character.isUpperCase(c)) {
                upperCases += 1;
            } 
            c = Character.toLowerCase(c);
            if (c == 'a' || c == 'e' || c == 'i' || c == 'e' || c == 'o') {
                countOfVowels += 1;
            }

        }
        System.out.println("number of vowels are: " + countOfVowels);
        System.out.println("number of uppercases are: " + upperCases);
        System.out.println("-------"); // 7 times

    }

    // reverse and palindrome
    public static void toReverseAndPalindrome(String text) {
        char[] charArray = text.toCharArray();
        char[] charArray_2 = new char[charArray.length];

        for (int i = charArray.length - 1; i >= 0; i--) {
            charArray_2[charArray.length - (i + 1)] = charArray[i];
        }

        String reverseOne = String.valueOf(charArray_2);
        System.out.println("Reverse is: " + reverseOne);

        if (text.toLowerCase().equals(reverseOne.toLowerCase())) System.out.println("Palindrome");
        else System.out.println("Not palindrome");
    }

    // Capitalize
    public static void StringToCapitalize(String text) {
        String[] arrayText = text.split(" ");
        for (int i = 0; i < arrayText.length; i++) {
            // it will change in every step.
            char[] characterOfArray = arrayText[i].toCharArray();   
            characterOfArray[0] = Character.toUpperCase(characterOfArray[0]);
            String text1 = String.valueOf(characterOfArray);
            arrayText[i] = text1;
        }

        for (String str : arrayText) System.out.println(str);
    }
}