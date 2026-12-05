package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.List;

public class Cls_411 extends Cls_361 {
    private static final Cls_411 id_7032 = new Cls_411();
    private final List<Cls_439> id_7033 = new ArrayList<>();
    private final List id_7034 = new ArrayList();
    private final Cls_736 id_7035 = new Cls_736("Moondlc");
    private Cls_736 id_7036 = this.id_7035;
    protected Cls_736 id_0859;
    private final String id_2634 = "Create custom theme...";
    private String id_2161 = "";
    private boolean id_7037;
    private Cls_313 id_1499 = new Cls_313(-1.0F, -1.0F, -1.0F);
    private final Cls_054 id_7038 = new Cls_054();
    private boolean Cls_397;
    private float id_7039;
    private static final int dyzaznp = -817779510;
    private static final int zmysrtknqnv = -1938762623;

    public Cls_411() {
        this.id_6332(this.id_6333(95.0F));
        this.id_5259(this.id_6333(150.0F));
        Cls_617.id_6410().id_2266(new Cls_775<Cls_617>(-1, this::id_7040));
    }



    public static Cls_411 id_1619() {
        return id_7032;
    }

    public Cls_054 id_7041() {
        return this.id_7038;
    }

    public Cls_313 id_7042() {
        return this.id_1499;
    }

    public String id_7043() {
        return "Create custom theme...";
    }

    public void id_7044(float var1) {
        this.id_7039 = var1;
    }

    public boolean Cls_728() {
        return this.id_7037;
    }

    public boolean id_7045() {
        return this.Cls_397;
    }

    public Cls_736 id_1638() {
        return this.id_7036;
    }

    private int id_7046() {
        return (int)(this.id_7038.id_1127() * this.id_7039 * 255.0);
    }

    public Cls_736 id_7047() {
        return this.id_7035;
    }

    public List<Cls_439> id_1620() {
        return this.id_7033;
    }

    private void id_7040(Cls_617 var1) {
        this.id_6332(this.id_6333(95.0F));
    }

    public List id_7048() {
        return this.id_7034;
    }

    public void id_1621() {
        Cls_464.id_1642().id_7049();
        Cls_736 var1 = Cls_464.id_1642().id_5183();
        String var2 = var1 == null ? this.id_7035.getName() : var1.getName();

        for (Cls_439 var4 : this.id_7033) {
            if (var4 != null && var4.id_1626() != null && var4.id_1626().getName().equalsIgnoreCase(var2)) {
                this.id_7036 = var4.id_1626();
                return;
            }
        }

        this.id_7036 = var1 == null ? this.id_7035 : var1;
        this.id_7033.add(new Cls_439(this.id_7036));
    }

    public String id_7050() {
        return this.id_2161;
    }

    public void id_7051() {
        this.id_7052();
    }

    public float id_7053() {
        return this.id_7039;
    }

    public void id_1644(Cls_736 var1) {
        this.id_7036 = var1;
    }

    private void id_7052() {
        Cls_464.id_1642().id_7049();
    }

    public void id_1645(boolean var1) {
        if (!var1) {
            Cls_464.id_1642().Cls_460();
        } else if (this.id_7036 != null) {
            Cls_464.id_1642().id_2502(this.id_7036);
        }
    }

    public Cls_736 id_7054() {
        return this.id_0859;
    }

    public void id_6322(boolean var1) {
        this.Cls_397 = var1;
    }

    private static CallSite o3fw058cfoz9(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ dyzaznp ^ var1.hashCode()) + var5 + zmysrtknqnv + var8 ^ dyzaznp, 14) + zmysrtknqnv
                );
            }

            String[] var9 = ql8pfu2ao69oz7(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[2], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[1], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[1], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] ql8pfu2ao69oz7(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
