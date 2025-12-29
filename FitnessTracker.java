import java.util.Scanner;

class FitnessTracker {
    private int steps;
    private int workoutMinutes;

    public FitnessTracker() {
        steps = 0;
        workoutMinutes = 0;
    }

    public void addSteps(int steps) {
        this.steps += steps;
    }

    public void addWorkout(int minutes) {
        this.workoutMinutes += minutes;
    }

    public double calculateCalories() {
        // Simple calorie estimation
        return (steps * 0.04) + (workoutMinutes * 7);
    }

    public void showSummary() {
        System.out.println("\n--- Daily Fitness Summary ---");
        System.out.println("Steps: " + steps);
        System.out.println("Workout Minutes: " + workoutMinutes);
        System.out.printf("Calories Burned: %.2f\n", calculateCalories());
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        FitnessTracker tracker = new FitnessTracker();

        while (true) {
            System.out.println("\n1. Add Steps");
            System.out.println("2. Add Workout Minutes");
            System.out.println("3. View Summary");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a number.");
                scanner.next(); // clear invalid input
                continue;
            }
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter steps: ");
                    tracker.addSteps(scanner.nextInt());
                    break;

                case 2:
                    System.out.print("Enter workout minutes: ");
                    tracker.addWorkout(scanner.nextInt());
                    break;

                case 3:
                    tracker.showSummary();
                    break;

                case 4:
                    System.out.println("Good job staying active! 💪");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}

