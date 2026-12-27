package us.m0vy.moondlc.m0vyguard;

public final class IndexedNeuroSample {
    public final int id;
    public final NeuroSample sample;

    public IndexedNeuroSample(int id, NeuroSample sample) {
        this.id = id;
        this.sample = sample;
    }

    public IndexedNeuroSample(Object a, Object b) {
        this.id = a instanceof Number n ? n.intValue() : 0;
        this.sample = b instanceof NeuroSample s ? s : null;
    }
}
