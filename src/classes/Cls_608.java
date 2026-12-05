package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_608 {
    private final String id_7250;
    private final String id_9409;
    private final Cls_388 id_9410;

    public Cls_608(String name, String rawName, Cls_388 status) {
        this.id_7250 = name;
        this.id_9409 = rawName;
        this.id_9410 = status;
    }



    public String name() {
        return this.id_7250;
    }

    public Cls_388 status() {
        return this.id_9410;
    }

    public String rawName() {
        return this.id_9409;
    }
}
