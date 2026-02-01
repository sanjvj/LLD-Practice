package Movie_Booking;

public class User {
    private int userId;
    private String userName;
    
    User(int userId,String userName){
        this.userId = userId;
        this.userName = userName;
    }

    public int getUserId(){
        return userId;
    }
    public String getUserName(){
        return userName;
    }

}
