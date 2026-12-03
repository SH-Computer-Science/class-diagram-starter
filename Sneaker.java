public class Sneaker {
    private String brand;
    private double size;
    private double price;
    private static int totalPairs;

    public Sneaker(String brand, double size, double price) {
        this.brand = brand;
        this.size = size;
        this.price = price;
        totalPairs++;
    }

    // TODO: return the brand
    public String getBrand() {
        return brand;
    }

    // TODO: return the size
    public double getSize() {
        return size;
    }

    // TODO: return the price
    public double getPrice() {
        return price;
    }

    // TODO: lower the price by the given percent
    public void discount(double percent) {
    }

    // TODO: return how many Sneaker objects have been created
    public static int getTotalPairs() {
        return totalPairs;
    }

    // TODO: return a String that describes this sneaker
    public String toString() {
        return null;
    }
}
