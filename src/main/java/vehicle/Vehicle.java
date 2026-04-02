package vehicle;

import static java.lang.Math.min;

public class Vehicle {

    private final int maxFuel;
    private int remainingFuel;

    public Vehicle(final int maxFuel) {
        this.maxFuel = maxFuel;
        remainingFuel = maxFuel;
    }


    public int getMaxFuel() {
        return maxFuel;
    }

    public int getRemainingFuel() {
        return remainingFuel;
    }

    public void setRemainingFuel(final int remainingFuel) {
        this.remainingFuel = remainingFuel;
    }

    public void addFuel(final int fuel) {
        remainingFuel = min(remainingFuel+fuel, maxFuel);
    }

    public void accelerate() {
        remainingFuel--;
    }
}
