public class ColdWarehouse extends Warehouse {
    private final static float LOWEST_TEMPERATURE = -30;
    private final static float HIGHEST_TEMPERATURE = 8;
    private float temperature;

    public ColdWarehouse(int capacity, float temperature) {
        super(capacity);
        checkTemperature(temperature);
        this.temperature = temperature;
    }

    private void checkTemperature(float temperature) {
        if (temperature > HIGHEST_TEMPERATURE || temperature < LOWEST_TEMPERATURE) {
            throw new IllegalArgumentException("The temperature should be between: "
                    + LOWEST_TEMPERATURE + " and, " + HIGHEST_TEMPERATURE);
        }
    }
}
