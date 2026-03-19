import java.util.Scanner;

public class PlaceSearchBST {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        PlaceNameBST<PlaceNameEntry> tree = new PlaceNameBST<>();

        boolean running = true;

        while (running) {

            System.out.println("1. Load dataset");
            System.out.println("2. Search place name");
            System.out.println("3. Quit");

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {

                System.out.print("Enter number of records to load: ");
                int N = scanner.nextInt();
                scanner.nextLine();

                tree = new PlaceNameBST<>();
                try {
                    tree.loadFromFile(N);
                    System.out.println("Dataset loaded.");
                } catch (Exception e) {
                    e.printStackTrace();
                }

            } else if (choice == 2) {

                System.out.print("Enter place name: ");
                String name = scanner.nextLine();

                PlaceNameEntry result = tree.search(new PlaceNameEntry("", name, "", "", ""));

                if (result != null) {
                    System.out.println(result.getPlaceName() + ", " +
                                       result.getMunicipality() + ", " +
                                       result.getProvince() + ", " +
                                       result.getPopulation());
                    System.out.println("Comparisons: " + tree.getComparisons());
                } else {
                    System.out.println("Place not found");
                    System.out.println("Comparisons: " + tree.getComparisons());
                }

            } else if (choice == 3) {
                running = false;
            }

        }

        scanner.close();
    }
}