public class TimeTracker extends Thread {

    private int taskId;
    private TaskManager manager;
    private long startTime;
    private volatile boolean running = true;

    public TimeTracker(int taskId, TaskManager manager) {
        this.taskId = taskId;
        this.manager = manager;
    }

    @Override
    public void run() {
        startTime = System.currentTimeMillis();

        while (running) {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        long minutes = (System.currentTimeMillis() - startTime) / 60000;

        manager.getTasks().stream()
                .filter(t -> t.getTaskId() == taskId)
                .findFirst()
                .ifPresent(t -> {
                    t.setTimeSpent(t.getTimeSpent() + minutes);
                    manager.saveTasks();
                });
    }

    public void stopTracking() {
        running = false;
    }
}