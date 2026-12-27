package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public abstract class Cls_093 {
    private final String Cls_483;
    protected Object id_1922;
    private final List<Consumer> HitParticlesModule = new ArrayList<>();

    public String getName() {
        return this.Cls_483;
    }

    public Cls_093(String var1, Object var2) {
        this.Cls_483 = var1;
        this.id_1922 = var2;
    }

    public abstract String Cls_385();

    public abstract void id_1923(String var1);

    public Cls_093 id_1769(Consumer var1) {
        this.HitParticlesModule.add(var1);
        return this;
    }

    public void id_1924(Object var1) {
        if (this.id_1922 == null || !this.id_1922.equals(var1)) {
            this.id_1922 = var1;

            for (Consumer var3 : this.HitParticlesModule) {
                var3.accept(var1);
            }

            Cls_784.id_0998().id_1925();
        }
    }

    public Object id_1926() {
        return this.id_1922;
    }
}
