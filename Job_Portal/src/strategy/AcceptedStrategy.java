package strategy;

public class AcceptedStrategy implements ApplicationStatusStrategy {
    @Override
    public String getStatus() {
        return "Accepted";
    }
}
