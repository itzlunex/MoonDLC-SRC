package us.m0vy.moondlc.m0vyguard;

import java.io.File;

public abstract class Cls_141 {
    public final Cls_399 id_2780 = this.getClass().getAnnotation(Cls_399.class);
    public final File id_2781 = new File(Cls_586.id_2782, this.id_2780.name() + "." + this.id_2780.fileType());

    public Cls_399 id_2785() {
        return this.id_2780;
    }

    public File id_2786() {
        return this.id_2781;
    }

    public abstract void id_2787();

    public abstract void id_1431();
}
