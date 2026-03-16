public class PlaceNameEntry{
    private String id;
    private String placeName;
    private String municipality;
    private String province;
    private String population;
    

    public PlaceNameEntry(String id, String placeName, String municipality, String province, String population){
        this.id = id;
        this.placeName= placeName;
        this.municipality= municipality;
        this.province= province;
        this.population= population;
    }

    public String getID(){
        return id;
    }

    public String getPlaceName(){
        return placeName;
    }

    public String getMunicipality(){
        return municipality;
    }

    public String getProvince(){
        return province;
    }

    public String getPopulation(){
        return population;
    }
}
