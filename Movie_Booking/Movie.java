package Movie_Booking;
class Movie{
    private int MovieId;
    private String MovieName;
    private int duration;

    Movie(int MovieId,String MovieName,int duration){
        this.MovieId = MovieId;
        this.MovieName = MovieName;
        this.duration = duration;
    }

    public int getMovieId(){
        return MovieId;
    }
    public String getMovieName(){
        return MovieName;
    }

    public int getDuration(){
        return duration;
    }

}