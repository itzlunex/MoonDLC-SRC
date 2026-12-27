package us.m0vy.moondlc.m0vyguard;

public class Pair {
    private final Object first;
    private final Object second;

    public Pair(Object x, Object y) {
        this.first = x;
        this.second = y;
    }

    public Object getFirst() {
        return this.first;
    }

    public Object getSecond() {
        return this.second;
    }
}
