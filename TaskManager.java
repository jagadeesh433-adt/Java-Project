import java.io.*;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class TaskManager {

    private List<Task> tasks = new ArrayList<>();
    private Map<Integer, TimeTracker> trackers = new HashMap<>();
    private final String TASKS_FILE = "tasks.txt";

    // Constructor
    public TaskManager() {
        loadTasks();
    }

    // ================= ADD TASK =================
    public void addTask(int id, String name, int priority, String dateStr) {

        // Check duplicate ID
        for (Task t : tasks) {
            if (t.getTaskId() == id) {
                System.out.println("Task ID already exists!");
                return;
            }
        }

        try {
            LocalDate deadline = LocalDate.parse(dateStr);
            Task task = new Task(id, name, priority, deadline);
            tasks.add(task);
            saveTasks();
            System.out.println("Task added successfully.");

        } catch (Exception e) {
            System.out.println("Invalid input. Make sure date format is YYYY-MM-DD.");
        }
    }

    // ================= GET ALL TASKS =================
    public List<Task> getTasks() {
        return tasks;
    }

    // ================= UPDATE STATUS =================
    public void updateStatus(int id, String status) {

        boolean found = false;

        for (Task t : tasks) {

            if (t.getTaskId() == id) {
                if (!status.equals("Pending") &&
                    !status.equals("In Progress") &&
                    !status.equals("Completed")) {

                    System.out.println("Invalid status value.");
                    return;
                }

                t.setStatus(status);
                saveTasks();
                found = true;

                System.out.println("Task status updated successfully.");
                break;
            }
        }

        if (!found) {
            System.out.println("Task with ID " + id + " not found.");
        }
    }

    // ================= DELETE TASK =================
    public void deleteTask(int id) {

        boolean removed = tasks.removeIf(t -> t.getTaskId() == id);

        if (removed) {
            saveTasks();
            System.out.println("Task deleted successfully.");
        } else {
            System.out.println("Task not found.");
        }
    }

    // ================= SCHEDULE TASKS =================
    public List<Task> scheduleTasks() {

        return tasks.stream()
                .sorted(Comparator
                        .comparing(Task::getPriority)
                        .thenComparing(Task::getDeadline))
                .collect(Collectors.toList());
    }

    // ================= START TIME TRACK =================
    public void startTimeTrack(int id) {

        if (trackers.containsKey(id)) {
            System.out.println("Already tracking this task.");
            return;
        }

        Optional<Task> optionalTask = tasks.stream()
                .filter(t -> t.getTaskId() == id)
                .findFirst();

        if (optionalTask.isPresent()) {

            TimeTracker tracker = new TimeTracker(id, this);
            trackers.put(id, tracker);
            tracker.start();

            System.out.println("Time tracking started.");

        } else {
            System.out.println("Task not found.");
        }
    }

    // ================= STOP TIME TRACK =================
    public void stopTimeTrack(int id) {

        TimeTracker tracker = trackers.get(id);

        if (tracker != null) {
            tracker.stopTracking();
            trackers.remove(id);
            System.out.println("Time tracking stopped.");
        } else {
            System.out.println("No active tracking for this task.");
        }
    }

    // ================= SAVE TASKS TO FILE =================
    public void saveTasks() {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(TASKS_FILE))) {

            for (Task task : tasks) {
                bw.write(task.toString());
                bw.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving tasks.");
        }
    }

    // ================= LOAD TASKS FROM FILE =================
    private void loadTasks() {

        try (BufferedReader br = new BufferedReader(new FileReader(TASKS_FILE))) {

            String line;

            while ((line = br.readLine()) != null) {

                Task task = Task.fromString(line);

                if (task != null) {
                    tasks.add(task);
                }
            }

        } catch (IOException e) {
            System.out.println("No existing tasks found. Starting fresh.");
        }
    }
}