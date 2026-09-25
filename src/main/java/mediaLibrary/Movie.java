package mediaLibrary;

public class Movie {
    private String title;
    private String year;
    private String length;

    public Movie(String title, String year, String length){
        this.title = title;
        this.year = year;
        this.length = length;
    }

    @Override
    public String toString(){
        return title + " (" + year + "-" + length + ")";
    }

}