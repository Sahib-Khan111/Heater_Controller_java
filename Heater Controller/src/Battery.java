// Aggregation
public class Battery {
    private int chargeLevel; // in percentage (0–100)

    public Battery(int chargeLevel) {
        this.chargeLevel = chargeLevel;
    }

    public int getChargeLevel() {
        return chargeLevel;
    }

    public void drain(int amount) {
        chargeLevel -= amount;
        if (chargeLevel < 0) chargeLevel = 0;
    }

    public void charge(int amount) {
        chargeLevel += amount;
        if (chargeLevel > 100) chargeLevel = 100;
    }

    public boolean isLow() {
        return chargeLevel <= 10;
    }
}