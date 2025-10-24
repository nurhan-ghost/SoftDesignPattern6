package Assignment6;

public class AggressiveStrategy implements RaceStrategy {
    private final String description;

    public AggressiveStrategy(String description) {
        this.description = description;
    }

    @Override
    public void executeStrategy() {
        System.out.println(description);
    }
}

