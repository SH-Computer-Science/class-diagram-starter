public class VideoGame {
    private String title;
    private String rating;
    private double price;
    private static int gamesMade;

    public VideoGame(String title, String rating, double price) {
        this.title = title;
        this.rating = rating;
        this.price = price;
        gamesMade++;
    }

    // return the title
    public String getTitle() {
        return title;
    }

    // return the rating
    public String getRating() {
        return rating;
    }

    // return the price
    public double getPrice() {
        return price;
    }

    // lower the price by the given percent
    public void discount(double percent) {
        price = price - price * percent / 100;
    }

    // return how many VideoGame objects have been created
    public static int getGamesMade() {
        return gamesMade;
    }

    // return a String that describes this game
    public String toString() {
        return title + ", rating " + rating + ", price " + price;
    }
}
