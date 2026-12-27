package us.m0vy.moondlc.m0vyguard;

public enum TaskPriority {
    LOW(-2),
    NORMAL(0),
    ABOVE_NORMAL(2),
    VERY_HIGH(5),
    HIGH(4),
    HIGHEST(6);

    private final int priority;
    private static final TaskPriority[] VALUES = $values();

    TaskPriority(int priority) {
        this.priority = priority;
    }

    public int getPriority() {
        return this.priority;
    }

    private static TaskPriority[] $values() {
        TaskPriority[] taskPriorities = new TaskPriority[6];
        taskPriorities[0] = LOW;
        taskPriorities[1] = NORMAL;
        taskPriorities[2] = ABOVE_NORMAL;
        taskPriorities[3] = VERY_HIGH;
        taskPriorities[4] = HIGH;
        taskPriorities[5] = HIGHEST;
        return taskPriorities;
    }
}
