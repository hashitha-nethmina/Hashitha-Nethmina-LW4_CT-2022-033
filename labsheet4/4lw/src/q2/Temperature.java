package q2;

public class Temperature {
    private double celsius;

    // No-arg constructor
    public Temperature() {
        celsius = 0.0;
    }

    // Parameterized constructor
    public Temperature(double celsius) {
        this.celsius = celsius;
    }

    // Getter methods
    public double toCelsius() {
        return celsius;
    }

    public double toFahrenheit() {
        return (celsius * 9 / 5) + 32;
    }

    // Setter methods
    public void setCelsius(double celsius) {
        this.celsius = celsius;
    }

    public void setFahrenheit(double fahrenheit) {
        this.celsius = (fahrenheit - 32) * 5 / 9;
    }
}