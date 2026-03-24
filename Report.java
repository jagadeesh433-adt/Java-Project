import java.util.List;

public class Report {

    private int totalTasks;
    private int completedTasks;
    private long totalTime;
    private double productivityScore;

    public Report(List<Task> tasks) {
        this.totalTasks = tasks.size();
        this.completedTasks = (int) tasks.stream()
                .filter(t -> t.getStatus().equals("Completed"))
                .count();
        this.totalTime = tasks.stream()
                .mapToLong(Task::getTimeSpent)
                .sum();

        this.productivityScore =
                totalTasks > 0 ?
                        ((double) completedTasks / totalTasks) * 100
                        : 0;
    }

    public void displayReport() {
        System.out.println("\n----- Productivity Report -----");
        System.out.println("Total Tasks: " + totalTasks);
        System.out.println("Completed Tasks: " + completedTasks);
        System.out.println("Total Time Spent (minutes): " + totalTime);
        System.out.println("Productivity Score: " + productivityScore + "%");
    }
}