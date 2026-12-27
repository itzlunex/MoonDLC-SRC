package us.m0vy.moondlc.m0vyguard;

public class UnusedHudWidget {
    private static UnusedHudWidget unusedHudWidget = new UnusedHudWidget();
    private final PriorityTaskQueue priorityTaskQueue = new PriorityTaskQueue();

    public PriorityTaskQueue getPriorityTaskQueue() {
        return this.priorityTaskQueue;
    }

    public static UnusedHudWidget getInstance() {
        return unusedHudWidget;
    }

    public float id_7764() {
        return this.priorityTaskQueue.getRequest() != null ? (Float)this.priorityTaskQueue.getRequest() : 1.0F;
    }

    public void id_6894(float request, RotationPriority rotationPriority, HudWidgetModule owner, int expiresIn) {
        this.priorityTaskQueue.add(new PriorityTask(expiresIn, rotationPriority.getPriority(), owner, request));
    }
}
