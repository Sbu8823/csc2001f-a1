import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

public class PlaceExperiment {

    public static void main(String[] args) throws Exception {

        int[] sizes = {1000,2000,3000,4000,5000,6000,7000,8000,9000,10000};

        ArrayList<String> queries = new ArrayList<>();

        BufferedReader reader = new BufferedReader(
            new FileReader("../data/SearchQueries.txt")
        );

        String line;

        while ((line = reader.readLine()) != null) {
            queries.add(line);
        }

        reader.close();

        System.out.println("N Array BST(as-is) BST(sorted) BST(optimal)");

        for (int n : sizes) {

            PlaceNameArray array = new PlaceNameArray();
            array.loadFromFile(n);

            int totalArray = 0;

            for (String q : queries) {
                array.search(q);
                totalArray += array.getComparisons();
            }

            double avgArray = totalArray / (double) queries.size();
            
            PlaceNameBST<PlaceNameEntry> bst = new PlaceNameBST<>();
            bst.loadFromFile(n);

            int totalBST = 0;

            for (String q : queries) {
                bst.search(new PlaceNameEntry("", q, "", "", ""));
                totalBST += bst.getComparisons();
            }

            double avgBST = totalBST / (double) queries.size();

            PlaceNameBST<PlaceNameEntry> bstSorted = new PlaceNameBST<>();
            bstSorted.loadSorted(n);

            int totalSorted = 0;

            for (String q : queries) {
                bstSorted.search(new PlaceNameEntry("", q, "", "", ""));
                totalSorted += bstSorted.getComparisons();
            }

            double avgSorted = totalSorted / (double) queries.size();

            PlaceNameBST<PlaceNameEntry> bstOptimal = new PlaceNameBST<>();
            bstOptimal.loadOptimal(n);

            int totalOptimal = 0;

            for (String q : queries) {
                bstOptimal.search(new PlaceNameEntry("", q, "", "", ""));
                totalOptimal += bstOptimal.getComparisons();
            }

            double avgOptimal = totalOptimal / (double) queries.size();


            System.out.printf("%d %.2f %.2f %.2f %.2f\n",n, avgArray, avgBST, avgSorted, avgOptimal);
        }
    }
}