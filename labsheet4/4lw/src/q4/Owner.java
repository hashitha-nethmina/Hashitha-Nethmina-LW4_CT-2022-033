package q4;

public class Owner {
    private String ownerName;
    private String phoneNo;

    // No-arg constructor
    public Owner() {
        ownerName = "Unknown";
        phoneNo = "";
    }

    // Parameterized constructor
    public Owner(String ownerName, String phoneNo) {
        this.ownerName = ownerName;
        this.phoneNo = phoneNo;
    }

    // Getters
    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    // Setters
    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }
}