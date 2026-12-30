public class ColdWarehouse extends Warehouse {
    private static final float LOWEST_TEMPERATURE = -30;
    private static final float HIGHEST_TEMPERATURE = 8;
    private float temperature;

    public ColdWarehouse(int capacity, float temperature) {
        super(capacity);
        checkTemperature(temperature);
        this.temperature = temperature;
    }

    private void checkTemperature(float temperature) {
        if (temperature > HIGHEST_TEMPERATURE || temperature < LOWEST_TEMPERATURE) {
            throw new IllegalArgumentException("Temperature must be between "
                    + LOWEST_TEMPERATURE + "\u00B0C and " + HIGHEST_TEMPERATURE + "\u00B0C");
        }
    }

    public void setTemperature(float temperature) {
        checkTemperature(temperature);
        this.temperature = temperature;
    }

    public float getTemperature() {
        return temperature;
    }

    @Override
    public void printProducts() {
        super.printProducts();
        System.out.printf("Temperature: %.1f%n", this.temperature);
    }
}
