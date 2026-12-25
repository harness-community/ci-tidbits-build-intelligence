package trip.cars;

public class Cars {
    static final int PRICE_PER_DAY = 40;

    public static int price(int days) {
        return days * PRICE_PER_DAY;
    }
}
