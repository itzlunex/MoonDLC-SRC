package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class Cls_104 {
    private final List id_2189 = new ArrayList();
    private String id_2190 = "";
    private final List id_2191 = new ArrayList();
    private final List id_2192 = new ArrayList();
    private boolean id_2193 = true;
    private Cls_719 id_2194;

    private Cls_104(String var1) {
        this.id_2189.add(var1);
    }

    public static Cls_104 id_2195(String var0) {
        return new Cls_104(var0);
    }

    public Cls_046 id_0839() {
        if (this.id_2193 && this.id_2194 == null) {
            throw new IllegalStateException("Executable command requires handler");
        } else if (!this.id_2193 && this.id_2194 != null) {
            throw new IllegalStateException("Hub command cannot have handler");
        } else {
            return new Cls_620(this.id_2189, this.id_2190, this.id_2191, this.id_2192, this.id_2193, this.id_2194);
        }
    }

    public Cls_104 WaypointsModule(String var1) {
        this.id_2190 = var1;
        return this;
    }

    public Cls_104 VehicleBoostModule(String... var1) {
        this.id_2189.addAll(Arrays.asList(var1));
        return this;
    }

    public Cls_104 id_2199(Cls_046 var1) {
        this.id_2192.add(var1);
        return this;
    }

    public Cls_104 id_2200() {
        Cls_104 var1 = null;

        if (!AnchorTapModule()) {
            this.id_2193 = false;
            var1 = this;
            return var1;
        }

        throw null;
    }

    private static boolean AnchorTapModule() {
        return Cls_834.id_0025();
    }

    private static void id_2201() {
        Cls_834.id_0022();
    }

    private static Cls_142 id_2202(String var0) {
        return Cls_142.id_2203(var0);
    }

    public Cls_104 id_0854(String var1, Consumer<Cls_142> var2) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        Cls_142 var3 = id_2202(var1);
        var2.accept(var3);
        this.id_2191.add(var3.id_2204());
        return this;
    }

    public Cls_104 id_0855(Cls_719 var1) {
        if (!Cls_834.id_0021()) {
            id_2201();
            throw null;
        } else {
            this.id_2194 = var1;
            return this;
        }
    }

    public static Cls_104 id_0856(String var0, Consumer<Cls_104> var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        Cls_104 var2 = new Cls_104(var0);
        var1.accept(var2);
        return var2;
    }
}
