package us.m0vy.moondlc.m0vyguard;

public class PendingPing {
    public final int parameter;
    public final long sendTime;

    public PendingPing(int id, long sendTime) {
        this.parameter = id;
        this.sendTime = sendTime;
    }
}
