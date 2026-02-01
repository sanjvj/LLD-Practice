package Movie_Booking;

public class Show {
    private int showId;
    private Movie movie;
    private int showTime;
    private int totalSeats;
    private int availableSeats;

    Show(int showId,Movie movie,int showTime,int totalSeats){
        this.showId = showId;
        this.movie = movie;
        this.showTime = showTime;
        this.totalSeats = totalSeats;
        this.availableSeats = totalSeats;
    }

    public int getShowId(){
        return showId;
    }
    public Movie getMovie(){
        return movie;
    }
    public int getShowTime(){
        return showTime;
    }
    public int getTotalSeats(){
        return totalSeats;
    }
    public int getAvailableSeats(){
        return availableSeats;
    }
    public boolean bookSeats(int count){
        
        if(count<=availableSeats){
            availableSeats -= count;
            return true;
        }
        return false;
    }
}
