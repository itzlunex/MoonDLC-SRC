package us.m0vy.moondlc.m0vyguard;

import java.util.function.BooleanSupplier;

public abstract class Cls_241 implements Cls_113 {
    private final String id_4935;
    private final BooleanSupplier id_3219;

    @Override
    public String getName() {
        return this.id_4935;
    }

    public Cls_241(Cls_570 var1, String var2, BooleanSupplier var3) {
        this.id_4935 = var2;
        this.id_3219 = var3;
        this.id_2294(var1);
    }

    public Cls_241(Cls_570 var1, String var2) {
        this(var1, var2, Cls_241::FastBreakModule);
    }

    private static boolean FastBreakModule() {
        return false;
    }

    @Override
    public BooleanSupplier id_2292() {
        return this.id_3219;
    }

    @Override
    public String id_2293() {
        return this.getName() + ".description";
    }

    @Override
    public void id_2294(Cls_570 var1) {
        var1.id_1382().add(this);
    }

    private static String[] hs2etyzwgaaru(String var0) {
        return var0.split("\u0004\u0016", -1);
    }
}
