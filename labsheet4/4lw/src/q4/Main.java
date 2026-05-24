package q4;

public class Main {
    public static void main(String[] args) {

        // Create Owner object
        Owner o1 = new Owner("Kasun", "0771234567");

        // Assign owner to Bicycle
        Modifybicycle b1 = new Modifybicycle(o1);

        // Access data
        System.out.println("Owner Name: " + b1.getOwner().getOwnerName());
        System.out.println("Phone No: " + b1.getOwner().getPhoneNo());
    }
}