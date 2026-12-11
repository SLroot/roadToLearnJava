
import java.nio.file.Paths;
import java.util.Scanner;

public class RecordsFromAFile {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Name of the file: ");
        String name = scanner.nextLine();

        try (Scanner fileReader = new Scanner(Paths.get(name))) {
            
            while (fileReader.hasNextLine()) {
                String lineReader = fileReader.nextLine();
                String[] lineArray = lineReader.split(",");

                String nameOf = lineArray[0];
                int ageOf = Integer.valueOf(lineArray[1]);

                System.out.println(nameOf + ", "  + "age: " + ageOf + " years");
            }
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println("Error: " + e.getMessage());
        }
    }
}

