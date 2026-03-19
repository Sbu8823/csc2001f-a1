import java.util.Scanner;

public class PlaceSearchArray{

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        PlaceNameArray array = new PlaceNameArray();

        boolean running = true;
        System.out.println("Working dir: " + System.getProperty("user.dir"));

        while (running) {

            System.out.println("1. Load dataset");
            System.out.println("2. Search place name");
            System.out.println("3. Quit");

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                /*System.out.println("Enter File name: ");
                String filename = scanner.nextLine();*/
               
                System.out.println("Enter number of records: ");
                int records = scanner.nextInt();

                array = new PlaceNameArray();
                try{
                    array.loadFromFile(records);
                    System.out.println("Dataset loaded.");
                }catch(Exception e){
                    //System.out.println("Error loading file");
                    e.printStackTrace();
                }

            }

            else if (choice == 2) {

                System.out.print("Enter place name: ");
                String name = scanner.nextLine();

                PlaceNameEntry result = array.search(name);
                

                if (result != null) {

                    System.out.println(
                        result.getPlaceName() + ", " +
                        result.getMunicipality() + ", " +
                        result.getProvince() + ", " +
                        result.getPopulation()
                    );

                    System.out.println("Comparisons: " + array.getComparisons());
                }

                else {

                    System.out.println("Place not found");
                    System.out.println("Comparisons: " + array.getComparisons());
                }

            }

            else if (choice == 3) {

                running = false;

            }

        }

        scanner.close();
    }
}