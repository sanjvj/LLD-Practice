package Movie_Booking;
import java.util.ArrayList;
import java.util.List;
class TicketBookingSystem {

    List<Movie> movies;
    List<Theatre> theatres;
    List<Booking> bookings;
    private int bookingId = 1;

    TicketBookingSystem(){
        this.movies = new ArrayList<>();
        this.theatres = new ArrayList<>();
        this.bookings = new ArrayList<>();
    }

    void showMovies() {
        System.out.println("Movies List:");
        for(Movie m:movies){
            
            System.out.println(m.getMovieId()+"." + m.getMovieName());
        }
    }
    void showShows(int movieId) {
        for(Theatre theatre:theatres){
            for(Show show:theatre.getShows()){
                if(show.getMovie().getMovieId() == movieId){
                    System.out.println(
    "Show ID: " + show.getShowId() +
    " | Time: " + show.getShowTime() +
    " | Available Seats: " + show.getAvailableSeats()
);

                }
            }
        }
    }
    
    void bookTicket(User user, int showId, int seats) {
        Show selected = findShowId(showId);
        if(selected == null){
            System.out.println("Show not found");
            return;
        }
        if(selected.bookSeats(seats)){
            Booking booking = new Booking(bookingId++,user, selected, seats);
            bookings.add(booking);
            System.out.println("Booking Successful");
        }else{
            System.out.println("Not available seats");
        }
    }

    private Show findShowId(int showId) {

    for (Theatre theatre : theatres) {
        for (Show show : theatre.getShows()) {
            if (show.getShowId() == showId) {
                return show;
            }
        }
    }
    return null;

    
    }

    void addMovie(Movie movie) {
    movies.add(movie);
}

void addTheatre(Theatre theatre) {
    theatres.add(theatre);
}


    
}

