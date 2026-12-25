package trip.flights;

public class Flights {
    static final int PRICE_PER_PERSON = 200;

    public static int price(int people) {
        return people * PRICE_PER_PERSON;
    }
}
