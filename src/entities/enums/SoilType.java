package entities.enums;

public enum SoilType {

    ROCKY(3, 20),
    CRATER(5, 15),
    SAND(3, 0),
    STANDARD(1, 0);

    private int energyExpenditure;
    private int damage;

    SoilType(int energyExpenditure, int damage) {

        this.energyExpenditure = energyExpenditure;
        this.damage = damage;
    }

    public int getEnergyExpenditure() {
        return energyExpenditure;
    }

    public int getDamage() {
        return damage;
    }

    
}
