package Movie_Booking;

import java.util.ArrayList;

class Main{
    public static void main(String[] args){
        TicketBookingSystem ticketBookingSystem = new TicketBookingSystem();

        Movie movie1 = new Movie(1,"Sarvam Maya",180 );
        Movie movie2 = new Movie(2,"Sirai" , 200);

        ticketBookingSystem.addMovie(movie1);
        ticketBookingSystem.addMovie(movie2);


        Show show1 = new Show(001, movie1, 9, 200);
        Show show2 = new Show(002, movie2, 10, 190);

        Theatre theatre = new Theatre(01, "PSS", new ArrayList<>());

        theatre.addShows(show1);
        theatre.addShows(show2);


        ticketBookingSystem.addTheatre(theatre);

        User user = new User(1, "sanjay");
        User user2 = new User(2, "sajeena");

        ticketBookingSystem.showMovies();
        System.out.println();
        ticketBookingSystem.showShows(1);
        System.out.println();
        ticketBookingSystem.bookTicket(user, 001, 5);
        ticketBookingSystem.bookTicket(user2, 002, 10);
        ticketBookingSystem.bookTicket(user2, 001, 200);

    }
}
