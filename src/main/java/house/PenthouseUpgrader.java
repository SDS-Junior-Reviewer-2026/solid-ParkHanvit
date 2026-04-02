package house;

public class PenthouseUpgrader extends UnitUpgrader{
    public void upgrade(Apartment apartment) {
        upgradeFootage(apartment);
        upgradeBedroomNumber(apartment);
    }

    private static void upgradeBedroomNumber(Apartment apartment) {
        apartment.numberOfBedrooms += 1;
    }
}
