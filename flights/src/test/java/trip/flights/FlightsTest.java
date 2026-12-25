package trip.flights;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FlightsTest {
    @Test
    void twoPeopleFly() throws InterruptedException {
        Thread.sleep(10_000); // Slow on purpose, like the tests in a bigger app.
        assertEquals(400, Flights.price(2));
    }
}
