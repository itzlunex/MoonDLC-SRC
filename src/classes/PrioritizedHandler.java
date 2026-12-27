package us.m0vy.moondlc.m0vyguard;

import java.util.function.Consumer;

public class PrioritizedHandler<T> implements Comparable<PrioritizedHandler<T>> {
    private static int id_11179;
    private final int id_2228;
    private final Consumer<T> consumer;
    private final long id_1967;

    public PrioritizedHandler(int var1, Consumer<T> consumer) {
        this.id_2228 = var1;
        this.consumer = consumer;
        this.id_1967 = id_11179++;
    }

    public PrioritizedHandler(Consumer<T> consumer) {
        this(0, consumer);
    }

    public int compareTo(PrioritizedHandler<T> prioritizedHandler) {
        int var2 = Integer.compare(prioritizedHandler.id_2228, this.id_2228);
        return var2 != 0 ? var2 : Long.compare(this.id_1967, prioritizedHandler.id_1967);
    }

    public int getPriority() {
        return this.id_2228;
    }

    public Consumer getHandler() {
        return this.consumer;
    }
}
