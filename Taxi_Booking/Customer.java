public class Customer {
    private int CustomerId;
    private char pickupLocation;
    private char dropLocation;
    private int pickupTime;

    public Customer(int CustomerId,char pickupLocation,char dropLocation,int pickupTime){
        this.CustomerId = CustomerId;
        this.pickupLocation = pickupLocation;
        this.dropLocation = dropLocation;
        this.pickupTime = pickupTime;
    }

    public int getCustomerId(){
        return CustomerId;
    }
    public char getPickupLocation(){
        return pickupLocation;
    }
    public char getDropLocation(){
        return dropLocation;
    }
    public int getPickupTime(){
        return pickupTime;
    }

}
