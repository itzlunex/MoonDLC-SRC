package us.m0vy.moondlc.m0vyguard;

import java.util.List;

public final class LyricLine {
    private final long startTime;
    private final long endTime;
    private final String text;
    private final List<LyricWord> words;

    public LyricLine(long startTime, long endTime, String text, List<LyricWord> words) {
        this.startTime = startTime;
        this.endTime = endTime;
        this.text = text;
        this.words = words;
    }

    public long getStartTime() {
        return this.startTime;
    }

    public long getEndTime() {
        return this.endTime;
    }

    public String text() {
        return this.text;
    }

    public List<LyricWord> words() {
        return this.words;
    }

    public List<LyricWord> getWords() {
        return this.words;
    }

    public int getWordIndexAt(long time) {
        if (this.words == null) {
            return -1;
        }
        for (int i = 0; i < this.words.size(); i++) {
            LyricWord w = this.words.get(i);
            if (time >= w.getStartTime() && time <= w.getEndTime()) {
                return i;
            }
        }
        return -1;
    }

    public LyricWord computeLyricWord(long time) {
        int idx = this.getWordIndexAt(time);
        return idx >= 0 ? this.words.get(idx) : null;
    }
}
