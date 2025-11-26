package actions;

public class AddAction implements Action {
    @Override
    public double execute(double x, double y) {
        return x + y;
    }
}
