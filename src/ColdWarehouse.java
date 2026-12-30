public class ColdWarehouse extends Warehouse {
    private static final double LOWEST_TEMPERATURE = -30;
    private static final double HIGHEST_TEMPERATURE = 8;
    private double temperature;

    public ColdWarehouse(int capacity, double temperature) {
        super(capacity);
        checkTemperature(temperature);
        this.temperature = temperature;
    }

    private void checkTemperature(double temperature) {
        if (temperature > HIGHEST_TEMPERATURE || temperature < LOWEST_TEMPERATURE) {
            throw new IllegalArgumentException("Temperature must be between "
                    + LOWEST_TEMPERATURE + "\u00B0C and " + HIGHEST_TEMPERATURE + "\u00B0C");
        }
    }

    public void setTemperature(double temperature) {
        checkTemperature(temperature);
        this.temperature = temperature;
    }

    public double getTemperature() {
        return temperature;
    }

    @Override
    public void printProducts() {
        super.printProducts();
        System.out.printf("Temperature: %.1f\u00B0C%n", this.temperature);
    }
}
