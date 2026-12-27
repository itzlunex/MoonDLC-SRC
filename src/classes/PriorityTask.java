package us.m0vy.moondlc.m0vyguard;

public class PriorityTask {
    public int expiresIn;
    public final int priority;
    public final Object owner;
    public final Object request;

    public PriorityTask(int expiresIn, int priority, Object owner, Object request) {
        this.expiresIn = expiresIn;
        this.priority = priority;
        this.owner = owner;
        this.request = request;
    }

    public String Cls_413() {
        return "Task(expiresIn=" + this.expiresIn + ", priority=" + this.priority + ", provider=" + this.owner + ", value=" + this.request + ")";
    }

    public void id_0191() {
    }
}
