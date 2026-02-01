package Movie_Booking;
import java.util.List;
public class Theatre {
    private int theatreId;
    private String theatreName;
    private List<Show> shows;

    Theatre(int theatreId,String theatreName,List<Show> shows){
        this.theatreId = theatreId;
        this.theatreName = theatreName;
        this.shows = shows;
    }

    public int getTheatreId(){
        return theatreId;
    }
    public String getTheatreName(){
        return theatreName;
    }
    public List<Show> getShows(){
        return shows;
    }

    public void addShows(Show show){
        shows.add(show);
    }

}
