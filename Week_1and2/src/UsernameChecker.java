import java.util.*;

public class UsernameChecker {

    private HashMap<String, Integer> usernameMap = new HashMap<>();

    private HashMap<String, Integer> attemptFrequency = new HashMap<>();

    public UsernameChecker() {
        usernameMap.put("john_doe", 101);
        usernameMap.put("admin", 102);
        usernameMap.put("user123", 103);
    }

    public boolean checkAvailability(String username) {

        attemptFrequency.put(username,
                attemptFrequency.getOrDefault(username, 0) + 1);

        return !usernameMap.containsKey(username);
    }

    public List<String> suggestAlternatives(String username) {

        List<String> suggestions = new ArrayList<>();

        for (int i = 1; i <= 5; i++) {
            String suggestion = username + i;

            if (!usernameMap.containsKey(suggestion)) {
                suggestions.add(suggestion);
            }
        }

        suggestions.add(username.replace("_", "."));

        return suggestions;
    }

    public String getMostAttempted() {

        String mostAttempted = null;
        int max = 0;

        for (Map.Entry<String, Integer> entry : attemptFrequency.entrySet()) {

            if (entry.getValue() > max) {
                max = entry.getValue();
                mostAttempted = entry.getKey();
            }
        }

        return mostAttempted + " (" + max + " attempts)";
    }

    public static void main(String[] args) {

        UsernameChecker checker = new UsernameChecker();

        System.out.println("checkAvailability(john_doe) -> "
                + checker.checkAvailability("john_doe"));

        System.out.println("checkAvailability(jane_smith) -> "
                + checker.checkAvailability("jane_smith"));

        System.out.println("Suggestions for john_doe -> "
                + checker.suggestAlternatives("john_doe"));

        System.out.println("Most attempted username -> "
                + checker.getMostAttempted());
    }
}