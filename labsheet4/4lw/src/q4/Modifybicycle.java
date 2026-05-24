package q4;

public class Modifybicycle {

    // Data member (Owner object)
    private Owner owner;

    // No-arg constructor
    public Modifybicycle() {
        owner = new Owner();
    }

    // Parameterized constructor
    public Modifybicycle(Owner owner) {
        this.owner = owner;
    }

    // Getter
    public Owner getOwner() {
        return owner;
    }

    // Setter
    public void setOwner(Owner owner) {
        this.owner = owner;
    }
}