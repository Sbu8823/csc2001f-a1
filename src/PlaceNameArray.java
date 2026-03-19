import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

public class PlaceNameArray{
    private PlaceNameEntry[] places = new PlaceNameEntry[15000];
    private String line;
    private int comparisons;
    private int size;

    public void loadFromFile(int N) throws IOException{
        BufferedReader reader = new BufferedReader(new FileReader("../data/SAPlaceNames.csv"));
        //int count = 0;// count tells us the number of objects stored in the array
        int index=0; //index is the index to be filled in the array
        reader.readLine();
        while((line = reader.readLine()) !=null && index<N){
            String[] parts = line.split(",");

            /*boolean duplicate = false;
            for (int i = 0; i< index;i++){
                if( (parts[1]).equals((places[i]).getPlaceName()) ){
                    //places[index] = new PlaceNameEntry(parts[0],parts[1],parts[2],parts[3],parts[4]);
                    //index++;
                    duplicate = true;
                    break;
                }
            }*/
            
            places[index] = new PlaceNameEntry(parts[0],parts[1],parts[2],parts[3],parts[4]);
            

            /*if (!duplicate){
                places[index] = new PlaceNameEntry(parts[0], parts[1], parts[2], parts[3], parts[4]);
                index++;
            }*/
            
            index++;
        }
        
        size = index;
        reader.close();
        System.out.println("Loading file...");
    }
    
    
    public PlaceNameEntry search(String name){
      comparisons = 0;
      
      for(int i =0;i<size;i++){
         comparisons++;
         
         if(places[i].getPlaceName().equalsIgnoreCase(name)){
            return places[i];
         }
      }
      return null;
    }
    
    public int getComparisons(){
      return comparisons;
    }
    
    public void loadFromList(List<PlaceNameEntry> list){
      places = new PlaceNameEntry[list.size()];
      int index = 0;
      for (PlaceNameEntry p: list){
         places[index++] = p;
      }
      size = index;
    }
}