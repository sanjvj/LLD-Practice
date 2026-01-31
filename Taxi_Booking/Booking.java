public class Booking {
    private int Bookingid=0;
    private Customer customer;
    private int dropTime;
    private int charges;

    public Booking(Customer customer,int Bookingid,int dropTime,int charges){
        this.customer = customer;
        this.Bookingid = Bookingid;
        this.dropTime = dropTime;
        this.charges = charges;
    }

    public Customer getCustomer(){
        return customer;
    }

    public int getBookingId(){
        return Bookingid;
    }

    public int getDropTime(){
        return dropTime;
    }

    public int getcharges(){
        return charges;
    }
    
    public int getCustomerId(){
        return this.customer.getCustomerId();
    }

    public char getPickupLocation(){
        return this.customer.getPickupLocation();
    }
    public char getDropLocation(){
        return this.customer.getDropLocation();
    }
    public int getPickupTime(){ 
        return this.customer.getPickupTime();
    }   
   
    public int setDropTime(int dropTime){
        this.dropTime = dropTime;
        return dropTime;
    }

}
