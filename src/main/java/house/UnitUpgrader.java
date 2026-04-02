package house;

public abstract class UnitUpgrader {
    public void upgrade(Apartment apartment){};

    public void upgradeFootage(Apartment apartment) {
        apartment.squareFootage += 40;
    }
}