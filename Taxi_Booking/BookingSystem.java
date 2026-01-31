import java.util.ArrayList;
import java.util.List;


public class BookingSystem {
    private List<Taxi> taxis = new ArrayList<>();
    int bookingID = 1;

    public BookingSystem(int taxiCount){
    
        for(int t=1;t<=taxiCount;t++){
            taxis.add(new Taxi(t));
        }
    }

    private int calculateCharges(char pickupLocation,char dropLocation){
        int distance = Math.abs(pickupLocation-dropLocation);
        int charges = 100;
        distance -= 5;
        charges += distance*15*10;
        return charges;
    }

    public Taxi findTaxi(char pickupLocation,int pickupTime){
        List<Taxi> freeTaxis = new ArrayList<>();
        for(Taxi t:taxis){
            if(t.isFree(pickupTime,pickupLocation)){
                freeTaxis.add(t);
            }
        }

        int minDistance = Integer.MAX_VALUE;
        for(Taxi t:freeTaxis){
            int distance = Math.abs(t.getCurrentSpot()-pickupLocation);
            if(distance<minDistance){
                minDistance = distance;
            }
        }

        List<Taxi> closest = new ArrayList<>(); 
        for(Taxi t:freeTaxis){
            int distance = Math.abs(t.getCurrentSpot()-pickupLocation);
            if(distance == minDistance){
                closest.add(t);
            }
        }

        Taxi selected = closest.get(0);
        for(Taxi t:freeTaxis){
            if(t.getEarnings()<selected.getEarnings()){
                selected = t;
            }
        }

        return selected;

    }

    public void bookTaxi(Customer c){
        Taxi selected = findTaxi(c.getPickupLocation(),c.getPickupTime());

        if(selected == null){
            System.out.println("All taxis are busy! Please try with different Time");
        }

        int dropTime = c.getPickupTime()+Math.abs(c.getPickupLocation() - c.getDropLocation());
        int charges = calculateCharges(c.getPickupLocation(),c.getDropLocation());
        Booking booking = new Booking(c, bookingID, dropTime, charges);
        bookingID++;

        selected.assignBooking(booking);
        selected.setfree_time(dropTime);
        selected.setCurrentLocation(c.getDropLocation());
        selected.setEarnings(selected.getEarnings()+charges);
        booking.setDropTime(dropTime);

        System.out.println("Taxi -> "+selected.getTaxiId()+ " is assigned");
    }
     
    void displayTaxi(){
           System.out.println();
           System.out.println();
           for(Taxi t: taxis){
               System.out.println("Taxi-"+t.getTaxiId()+ " Earnings: "+t.getEarnings());
               System.out.println("Booking Id	Customer Id	From	To	Pickup Time	Drop Time	Charges");
               for(Booking b: t.getBookings()){
                   System.out.println(b.getBookingId()+"		"+b.getCustomerId()
                           +"		"+b.getPickupLocation()+"		"+b.getDropLocation()
                           +"		"+b.getPickupTime()+"		"+b.getDropTime()+"		"
                           +b.getcharges());
               }
               System.out.println();
           }
       }
}
