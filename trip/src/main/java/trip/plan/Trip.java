package trip.plan;

import trip.cars.Cars;
import trip.flights.Flights;
import trip.hotels.Hotels;

public class Trip {
    public static int price(int people, int nights, int days) {
        return Flights.price(people) + Hotels.price(nights) + Cars.price(days);
    }
}
