import java.util.ArrayList;
import java.util.List;

public class Taxi {
    private int TaxiId;
    private char currentLocation;
    private int earnings;
    private int free_time;
    private ArrayList<Booking> bookings;

    public Taxi(int TaxiId){
        this.TaxiId = TaxiId;
        this.currentLocation = 'A';
        this.earnings = 0;
        this.free_time = 0;
        bookings = new ArrayList<>();
    }

    public boolean isFree(int pickupTime,char pickupLocation){
        int travelTime = Math.abs(pickupLocation-currentLocation);
        if(free_time+travelTime<=pickupTime) return true;
        return false;
    }

    public void assignBooking(Booking b){
        bookings.add(b);
    }

    public int getTaxiId(){
      return TaxiId;
    }

    public char getCurrentSpot(){
      return currentLocation;
    }

    public int getFreeTime(){
      return free_time;
    }

    public int getEarnings(){
      return earnings;
    }
    public List<Booking> getBookings(){
      return bookings;
    }

    public void setCurrentLocation(char currentLocation){
        this.currentLocation = currentLocation;
    }

    public void setEarnings(int earnings){
        this.earnings+=earnings;
    }

    public void setfree_time(int free_time){
        this.free_time = free_time;
    }

  
}
