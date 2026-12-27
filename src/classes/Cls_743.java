package us.m0vy.moondlc.m0vyguard;

import java.util.Objects;
import java.util.function.BooleanSupplier;

public class Cls_743 {
    private final Cls_575 id_10752;
    private final String id_0639;
    private final String id_1591;
    private final Cls_740 id_10753 = new Cls_740(300L, Cls_546.id_0201);
    private final Cls_740 id_9477 = new Cls_740(300L, Cls_546.id_0201);
    private final BooleanSupplier id_10754;
    private Cls_342 id_10141;
    private Cls_342 id_2221;
    private Cls_342 id_1380;
    private boolean id_0857;

    public String getName() {
        return this.id_0639;
    }

    public Cls_743(Cls_575 var1, String var2) {
        this(var1, var2, "", Cls_743::id_10755);
    }

    public Cls_743(Cls_575 var1, String var2, String var3, BooleanSupplier var4) {
        this.id_10752 = var1;
        this.id_0639 = var2;
        this.id_1591 = var3;
        this.id_10754 = var4;
        var1.Cls_764(this);
    }

    public Cls_743(Cls_575 var1, String var2, String var3) {
        this(var1, var2, var3, Cls_743::id_10756);
    }

    private static boolean id_10756() {
        return false;
    }

    public boolean id_8613() {
        return this.id_10754 != null && this.id_10754.getAsBoolean();
    }

    public String id_10757() {
        return this.id_0639;
    }

    public boolean id_0328() {
        return this.id_10752.id_0343() == this;
    }

    public Cls_743 id_1416() {
        this.id_10752.id_1215(this);
        return this;
    }

    public boolean id_5311(Object var1) {
        if (var1 == this) {
            return true;
        } else if (var1 != null && var1.getClass() == this.getClass()) {
            Cls_743 var2 = (Cls_743)var1;
            return Objects.equals(this.id_10752, var2.id_10752) && Objects.equals(this.id_0639, var2.id_0639) && Objects.equals(this.id_1591, var2.id_1591);
        } else {
            return false;
        }
    }

    private static boolean id_10755() {
        return false;
    }

    public BooleanSupplier id_10758() {
        return this.id_10754;
    }

    public int id_6540() {
        return Objects.hash(this.id_10752, this.id_0639, this.id_1591);
    }

    public void id_1271(Cls_342 var1) {
        this.id_2221 = var1;
    }

    public void id_10759(Cls_342 var1) {
        this.id_1380 = var1;
    }

    public void id_6791(boolean var1) {
        this.id_0857 = var1;
    }

    public Cls_575 id_10760() {
        return this.id_10752;
    }

    public Cls_740 id_10761() {
        return this.id_10753;
    }

    public boolean id_8998() {
        return this.id_0857;
    }

    public Cls_342 id_10285() {
        return this.id_10141;
    }

    public void id_10762(Cls_342 var1) {
        this.id_10141 = var1;
    }

    public Cls_342 Cls_013() {
        return this.id_2221;
    }

    public Cls_740 id_3544() {
        return this.id_9477;
    }

    public String id_2194() {
        return this.id_1591;
    }

    public Cls_342 id_9119() {
        return this.id_1380;
    }
}
