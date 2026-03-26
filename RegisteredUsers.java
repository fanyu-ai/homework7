
public class RegisteredUsers extends UserRegistration {
   
    private String[] lastThreeTrips;

  
    public RegisteredUsers() {}

    public RegisteredUsers(String fullName, String emailAddress, String phoneNumber, String password, String[] lastThreeTrips) {
        super(fullName, emailAddress, phoneNumber, password);
        this.lastThreeTrips = lastThreeTrips;
    }

    
    public String[] getLastThreeTrips() {
        return lastThreeTrips;
    }

    public void setLastThreeTrips(String[] lastThreeTrips) {
        this.lastThreeTrips = lastThreeTrips;
    }

    @Override
    public String toString() {
        StringBuilder trips = new StringBuilder();
        if (lastThreeTrips != null) {
            for (String trip : lastThreeTrips) {
                trips.append(trip).append("\n");
            }
        }

        return "===== 用户信息 =====\n" +
                "姓名: " + getFullName() + "\n" +
                "邮箱: " + getEmailAddress() + "\n" +
                "电话: " + getPhoneNumber() + "\n" +
                "密码: " + getPassword() + "\n" +
                "最近三次行程:\n" + trips +
                "==================\n";
    }
}
