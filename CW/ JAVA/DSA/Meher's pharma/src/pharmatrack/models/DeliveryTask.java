package pharmatrack.models;

public class DeliveryTask {
    private String taskId;
    private int startTime; // Represented as hour of the day (0-23)
    private int endTime;
    private int weight;
    private int value; // Utility or priority value

    public DeliveryTask(String taskId, int startTime, int endTime, int weight, int value) {
        this.taskId = taskId;
        this.startTime = startTime;
        this.endTime = endTime;
        this.weight = weight;
        this.value = value;
    }

    public String getTaskId() { return taskId; }
    public int getStartTime() { return startTime; }
    public int getEndTime() { return endTime; }
    public int getWeight() { return weight; }
    public int getValue() { return value; }

    @Override
    public String toString() {
        return "DeliveryTask{" +
                "ID='" + taskId + '\'' +
                ", Time=[" + startTime + " to " + endTime + "]" +
                ", Weight=" + weight +
                ", Value=" + value +
                '}';
    }
}
