package us.m0vy.moondlc.m0vyguard;

public final class LyricWord {
    private final String text;
    private final long startTime;
    private final long endTime;

    public LyricWord(String text, long startTime, long endTime) {
        this.text = text;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public String text() {
        return this.text;
    }

    public long startTime() {
        return this.startTime;
    }

    public long endTime() {
        return this.endTime;
    }

    public String getText() {
        return this.text;
    }

    public long getStartTime() {
        return this.startTime;
    }

    public long getEndTime() {
        return this.endTime;
    }

    public float Cls_456(long time) {
        return 0.0F;
    }
}
