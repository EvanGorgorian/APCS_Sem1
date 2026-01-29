import java.util.*;

public class StepTracker {
    private int minSteps;

    private ArrayList<Integer> dailySteps;

    public StepTracker(int minSteps) {
        this.minSteps = minSteps;
        dailySteps = new ArrayList<Integer>();
    }

    public void addDailySteps(int steps) {
        dailySteps.add(steps);
    }

    public int activeDays() {
        int count = 0;
        for (int s : dailySteps) {
            if (s >= minSteps) {
                count++;
            }
        }
        return count;
    }

    public double averageSteps() {
        if (dailySteps.size() == 0) {
            return 0.0;
        }
        double total = 0;
        for (int s : dailySteps) {
            total += s;
        }
        return total / dailySteps.size();
    }
}
