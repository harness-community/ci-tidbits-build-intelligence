package trip.hotels;

public class Hotels {
    static final int PRICE_PER_NIGHT = 90;

    public static int price(int nights) {
        return nights * PRICE_PER_NIGHT;
    }
}
