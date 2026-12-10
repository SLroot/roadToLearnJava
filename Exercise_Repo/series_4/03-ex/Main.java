
import java.nio.file.Paths;
import java.util.Scanner;

public class IsItInTheFile {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Name of the file:");
        String file = scanner.nextLine();

        System.out.println("Search for:");
        String searchedFor = scanner.nextLine();

        try (Scanner fileReader = new Scanner(Paths.get(file))) {
            boolean flag = false;
            while (fileReader.hasNextLine()) {
                String row = fileReader.nextLine();
                if (row.equals(searchedFor)) {
                    flag = false;
                    break;
                } else {
                    flag = true;
                }
            }
            if (flag) {
                System.out.println("Not found.");
            } else {
                System.out.println("Found!");
            }
            
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println("Reading the file " + file + " failed.");
        }

    }
}

