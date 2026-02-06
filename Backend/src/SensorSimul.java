import java.util.Random;

public class SensorSimulator {
    private Random random = new Random();

    public double[] readSensors() {
        return new double[]{
                25 + random.nextDouble() * 15,    // temperature
                40 + random.nextDouble() * 40,    // humidity
                1000 + random.nextDouble() * 50,  // pressure
                random.nextDouble() * 20,         // windSpeed
                random.nextDouble() * 100,        // rainfall
                random.nextDouble() * 50          // waterLevel
        };
    }

    public double getRainfall() {
        return 50 + random.nextDouble() * 100;
    }

    public double getWaterLevel() {
        return 20 + random.nextDouble() * 80;
    }
}