package house;

public class PenthouseSuite extends Apartment {
    PenthouseUpgrader upgrader = new PenthouseUpgrader();

    public PenthouseSuite() {
        this.numberOfBedrooms = 4;
    }
    public void setSquareFootage(int sqft) {
        this.squareFootage = sqft;
    }
}