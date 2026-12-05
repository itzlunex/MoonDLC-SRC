package us.m0vy.moondlc.m0vyguard;

import java.util.List;

public final class id_4759 {
    private final long startTime;
    private final long endTime;
    private final String text;
    private final List<id_4285> words;

    public id_4759(long startTime, long endTime, String text, List<id_4285> words) {
        this.startTime = startTime;
        this.endTime = endTime;
        this.text = text;
        this.words = words;
    }

    public long id_8053() {
        return this.startTime;
    }

    public long id_5631() {
        return this.endTime;
    }

    public String text() {
        return this.text;
    }

    public List<id_4285> words() {
        return this.words;
    }

    public List<id_4285> id_1469() {
        return this.words;
    }

    public int id_4762(long time) {
        if (this.words == null) {
            return -1;
        }
        for (int i = 0; i < this.words.size(); i++) {
            id_4285 w = this.words.get(i);
            if (time >= w.id_4765() && time <= w.id_4764()) {
                return i;
            }
        }
        return -1;
    }

    public id_4285 id_4763(long time) {
        int idx = this.id_4762(time);
        return idx >= 0 ? this.words.get(idx) : null;
    }
}
