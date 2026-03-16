import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class PlaceNameBST {

    private PlaceNameEntry data;
    private PlaceNameBST left;
    private PlaceNameBST right;

    private int comparisons;

    public PlaceNameBST(){}

    public PlaceNameBST(PlaceNameEntry d){
        data = d;
    }

    public void insert(PlaceNameEntry d){

        if(data == null){
            data = d;
            return;
        }

        comparisons++;

        if(d.getPlaceName().compareToIgnoreCase(data.getPlaceName()) <= 0){

            if(left == null){
                left = new PlaceNameBST(d);
            }
            else{
                left.insert(d);
            }

        }else{

            if(right == null){
                right = new PlaceNameBST(d);
            }
            else{
                right.insert(d);
            }
        }
    }

    public PlaceNameEntry search(String name){

        comparisons = 0;

        PlaceNameBST current = this;

        while(current != null){

            comparisons++;

            int cmp = name.compareToIgnoreCase(current.data.getPlaceName());

            if(cmp == 0){
                return current.data;
            }

            else if(cmp < 0){
                current = current.left;
            }

            else{
                current = current.right;
            }
        }

        return null;
    }

    public int getComparisons(){
        return comparisons;
    }

    public void loadFromFile() throws IOException{

        BufferedReader reader = new BufferedReader(new FileReader("data/SAPlaceNames.csv"));

        reader.readLine();

        String line;

        while((line = reader.readLine()) != null){

            String[] parts = line.split(",");

            PlaceNameEntry entry = new PlaceNameEntry(
                    parts[0],
                    parts[1],
                    parts[2],
                    parts[3],
                    parts[4]);

            insert(entry);
        }

        reader.close();
    }
}