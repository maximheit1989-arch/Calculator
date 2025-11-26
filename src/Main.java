import actions.Action;
import actions.AddAction;
import actions.MultiplyAction;
import actions.SubtractAction;

import java.util.HashMap;
import java.util.Map;

public class Main {
    private static final Map<String, Action> actions = new HashMap<>();

    static {
        actions.put("+", new AddAction());
        actions.put("-", new SubtractAction());
        actions.put("*", new MultiplyAction());
    }

    public static void main(String[] args) {
        try {
            if (args.length != 3){
                throw new IllegalArgumentException("Only three Arguments expected");
            }

            double x = Double.parseDouble(args[0]);
            double y = Double.parseDouble(args[1]);
            String actionName = args[2];

            Action action = actions.get(actionName);
            if (action == null) {
                throw new IllegalArgumentException("Action '" + actionName + "' not supported");
            }

            double result = action.execute(x, y);
            System.out.println("Result: " + result);

        } catch (NumberFormatException e) {
            System.err.println("Error: incorrect Number Format");
        } catch (IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}
