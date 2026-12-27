package us.m0vy.moondlc.m0vyguard;

public class Timer {
    private long startTime;

    public Timer() {
        this.reset();
    }

    public boolean hasElapsed(long milliseconds) {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return System.currentTimeMillis() - milliseconds >= this.startTime;
        }
    }

    public void reset() {
        this.startTime = System.currentTimeMillis();
    }

    public long id_7796() {
        return System.currentTimeMillis() - this.startTime;
    }

    public void setStartTime(long startTime) {
        this.startTime = startTime;
    }

    public long getStartTime() {
        return this.startTime;
    }
}
