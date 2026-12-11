
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class SportStatistics {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        ArrayList<String> mainArray = new ArrayList<>();

        System.out.println("File:");
        String filename = scan.nextLine();

        System.out.println("Team:");
        String teamName = scan.nextLine();

        try (Scanner fileReader = new Scanner(Paths.get(filename))){

            int games = 0;
            int wins = 0;
            int loses = 0;
            while (fileReader.hasNextLine()) {
                String row = fileReader.nextLine();
                String[] array = row.split(",");

                for (String s : array) {
                    if (s.equals(teamName)) {
                        games = games + 1;
                        int number1 = Integer.valueOf(array[2]);
                        int number2 = Integer.valueOf(array[3]);
                        if(s == array[0]) {
                            if (number1 > number2) {
                                wins = wins + 1;
                                break;
                            } else {
                                loses = loses + 1;
                                break;
                            }
                        } else if (s == array[1]){
                            if (number1 > number2) {
                                loses = loses + 1;
                                break;
                            } else {
                                wins = wins + 1;
                                break;
                            }
                        }   
                    }
                }
            }
            System.out.println("Games: " + games);
            System.out.println("Wins: " + wins);
            System.out.println("Losses: " + + loses);
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println("Error: " + e.getMessage());
        }
    }

}

