
import java.nio.file.Paths;
import java.util.Scanner;

public class PrintingASpecifiedFile {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Which file should have its contents printed?");
        String input = scanner.nextLine();

        try (Scanner scannerFile = new Scanner(Paths.get(input))){
            while (scannerFile.hasNextLine()) {
                String row = scannerFile.nextLine();
                System.out.println(row);
            }
            
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println("Error: " + e.getMessage());
        }
    }
}

