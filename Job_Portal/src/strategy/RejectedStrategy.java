package strategy;

public class RejectedStrategy implements ApplicationStatusStrategy {
    @Override
    public String getStatus() {
        return "Rejected";
    }
}
