import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class PlaceNameBST<dataType extends Comparable<dataType>> {

    private dataType data;
    private PlaceNameBST<dataType> left;
    private PlaceNameBST<dataType> right;

    private int comparisons;

    public PlaceNameBST() {
        this.data = null;
        this.left = null;
        this.right = null;
    }

    public PlaceNameBST(dataType d) {
        this.data = d;
        this.left = null;
        this.right = null;
    }

    public void insert(dataType d) {
        if (data == null) {
            data = d;
            return;
        }

        if (d.compareTo(data) <= 0) {
            if (left == null)
                left = new PlaceNameBST<dataType>(d);
            else
                left.insert(d);
        } else {
            if (right == null)
                right = new PlaceNameBST<dataType>(d);
            else
                right.insert(d);
        }
    }

    public dataType search(dataType target) {
        comparisons = 0;
        return searchHelper(this, target);
    }

    private dataType searchHelper(PlaceNameBST<dataType> node, dataType target) {
        if (node == null || node.data == null)
            return null;

        comparisons++;

        if (target.compareTo(node.data) == 0)
            return node.data;

        else if (target.compareTo(node.data) < 0)
            return searchHelper(node.left, target);

        else
            return searchHelper(node.right, target);
    }

    public int getComparisons() {
        return comparisons;
    }

    public void loadFromFile(int N) throws IOException {

        BufferedReader reader = new BufferedReader(new FileReader("../data/SAPlaceNames.csv"));

        reader.readLine();
        String line;
        int count = 0;

        while ((line = reader.readLine()) != null && count < N) {

            String[] parts = line.split(",");

            PlaceNameEntry entry = new PlaceNameEntry(parts[0], parts[1], parts[2], parts[3], parts[4]);

            insert((dataType) entry);
            count++;
        }

        reader.close();
    }
    public void loadSorted(int N) throws IOException {

        BufferedReader reader = new BufferedReader(new FileReader("../data/SAPlaceNames.csv"));

        reader.readLine();

        String line;
        int count = 0;

        ArrayList<PlaceNameEntry> list = new ArrayList<>();

        while ((line = reader.readLine()) != null && count < N) {

            String[] parts = line.split(",");

            list.add(new PlaceNameEntry(
                parts[0], parts[1], parts[2], parts[3], parts[4]
            ));

            count++;
        }

        reader.close();

        list.sort((a, b) -> a.getPlaceName().compareToIgnoreCase(b.getPlaceName()));

        for (PlaceNameEntry e : list) {
            insert((dataType) e);
        }
    }
    public void loadOptimal(int N) throws IOException {

        BufferedReader reader = new BufferedReader(new FileReader("../data/SAPlaceNames.csv"));

        reader.readLine();

        String line;
        int count = 0;

        ArrayList<PlaceNameEntry> list = new ArrayList<>();

        while ((line = reader.readLine()) != null && count < N) {

            String[] parts = line.split(",");

            list.add(new PlaceNameEntry(
                parts[0], parts[1], parts[2], parts[3], parts[4]
            ));

            count++;
        }

        reader.close();

        list.sort((a, b) -> a.getPlaceName().compareToIgnoreCase(b.getPlaceName()));

        buildBalanced(list, 0, list.size() - 1);
    }

    private void buildBalanced(ArrayList<PlaceNameEntry> list, int start, int end) {

        if (start > end)
            return;

        int mid = (start + end) / 2;

        insert((dataType) list.get(mid));

        buildBalanced(list, start, mid - 1);
        buildBalanced(list, mid + 1, end);
    }
}