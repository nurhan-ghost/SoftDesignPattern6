package Assignment6;

public class F1Car {
    private RaceStrategy raceStrategy;
    private final String driverName;

    public F1Car(String driverName) {
        this.driverName = driverName;
    }

    public void setRaceStrategy(RaceStrategy raceStrategy) {
        this.raceStrategy = raceStrategy;
    }

    public void performRace() {
        System.out.println("\nDriver: " + driverName);
        raceStrategy.executeStrategy();
    }
}
