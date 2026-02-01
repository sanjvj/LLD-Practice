package Movie_Booking;

public class Booking {
    private int bookingId;
    private User user;
    private Show show;
    private int seatsBooked;

    public Booking(int bookingId,User user, Show show, int seatsBooked) {
        this.bookingId = bookingId;
        this.user = user;
        this.show = show;
        this.seatsBooked = seatsBooked;
    }

    public int getBookingId() {
        return bookingId;
    }
    public User getUser(){
        return user;
    }
    public Show getShow(){
        return show;
    }
    public int getSeatsBooked(){
        return seatsBooked;
    }
}

