package Assignment6;

public class BalancedStrategy implements RaceStrategy {
    private final String description;

    public BalancedStrategy(String description) {
        this.description = description;
    }

    @Override
    public void executeStrategy() {
        System.out.println(description);
    }
}

