package Assignment6;

public class FerrariStrategy implements RaceStrategy {
    private final String description;

    public FerrariStrategy(String description) {
        this.description = description;
    }

    @Override
    public void executeStrategy() {
        System.out.println(description);
    }
}

