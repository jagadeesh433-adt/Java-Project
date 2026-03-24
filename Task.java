import java.io.Serializable;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Task implements Serializable {

    private static final long serialVersionUID = 1L;

    private int taskId;
    private String taskName;
    private int priority; // 1=High, 2=Medium, 3=Low
    private LocalDate deadline;
    private String status; // Pending, In Progress, Completed
    private long timeSpent; // minutes

    public Task(int taskId, String taskName, int priority, LocalDate deadline) {
        this.taskId = taskId;
        this.taskName = taskName;
        setPriority(priority);
        this.deadline = deadline;
        this.status = "Pending";
        this.timeSpent = 0;
    }

    public int getTaskId() { return taskId; }
    public String getTaskName() { return taskName; }
    public int getPriority() { return priority; }
    public LocalDate getDeadline() { return deadline; }
    public String getStatus() { return status; }
    public long getTimeSpent() { return timeSpent; }

    public void setTaskName(String taskName) {
        if (taskName != null && !taskName.trim().isEmpty())
            this.taskName = taskName;
    }

    public void setPriority(int priority) {
        if (priority >= 1 && priority <= 3)
            this.priority = priority;
        else
            throw new IllegalArgumentException("Priority must be 1-3");
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    public void setStatus(String status) {
        if (status.equals("Pending") ||
            status.equals("In Progress") ||
            status.equals("Completed"))
            this.status = status;
    }

    public void setTimeSpent(long timeSpent) {
        if (timeSpent >= 0)
            this.timeSpent = timeSpent;
    }

    @Override
    public String toString() {
        return taskId + "|" +
               taskName.replace("|", "") + "|" +
               priority + "|" +
               deadline.format(DateTimeFormatter.ISO_LOCAL_DATE) + "|" +
               status + "|" +
               timeSpent;
    }

    public static Task fromString(String line) {
        try {
            String[] parts = line.split("\\|");
            if (parts.length != 6) return null;

            Task task = new Task(
                    Integer.parseInt(parts[0]),
                    parts[1],
                    Integer.parseInt(parts[2]),
                    LocalDate.parse(parts[3])
            );
            task.setStatus(parts[4]);
            task.setTimeSpent(Long.parseLong(parts[5]));
            return task;

        } catch (Exception e) {
            return null;
        }
    }
}