package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_4587;

public class Cls_431 {
    private Cls_323 Cls_013 = new Cls_323(250L, Cls_086.id_1740);
    private Cls_323 id_7301 = new Cls_323(250L, Cls_086.id_1740);
    private float Cls_157;
    private float id_3747;
    private String id_7302;
    private int id_5433;
    private int id_7303;
    private int id_7304;
    private int ElytraSwapModule;
    private static final int f2wwkg66j9 = 166834929;
    private static final int asj65fh = -225224321;

    public String getName() {
        return this.id_7302;
    }

    public Cls_431(String var1, int var2, int var3) {
        this.id_7302 = var1;
        this.id_5433 = var2;
        this.id_7303 = var3;
        this.id_7304 = this.id_5433;
        this.ElytraSwapModule = this.id_7303;
    }



    public void id_1634(int var1) {
        this.id_7303 = var1;
    }

    public void id_7305(Cls_323 var1) {
        this.id_7301 = var1;
    }

    public Cls_323 id_1639() {
        return this.Cls_013;
    }

    public void id_1632(int var1, int var2) {
        this.id_7304 = var1;
        this.ElytraSwapModule = var2;
        this.Cls_013 = new Cls_323(250L, Cls_086.id_1740);
    }

    public Cls_259 id_7306() {
        float var1 = this.Cls_013.id_5323();
        return Cls_424.id_7188(new Cls_259(this.id_7304), new Cls_259(this.id_5433), var1);
    }

    public int id_7307() {
        boolean var1 = true;
        int var2 = 1;
        var2 = var2 * 59 + Float.floatToIntBits(this.id_7308());
        var2 = var2 * 59 + Float.floatToIntBits(this.id_7309());
        var2 = var2 * 59 + this.id_1630();
        var2 = var2 * 59 + this.id_1631();
        var2 = var2 * 59 + this.id_7310();
        var2 = var2 * 59 + this.id_2717();
        Cls_323 var3 = this.id_1639();
        var2 = var2 * 59 + (var3 == null ? 43 : var3.hashCode());
        Cls_323 var4 = this.id_1624();
        var2 = var2 * 59 + (var4 == null ? 43 : var4.hashCode());
        String var5 = this.getName();
        return var2 * 59 + (var5 == null ? 43 : var5.hashCode());
    }

    public boolean id_7311(Object var1) {
        if (var1 == this) {
            return true;
        } else if (!(var1 instanceof Cls_431 var2)) {
            return false;
        } else {
            if (!var2.id_3996(this)) {
                return false;
            }

            if (Float.compare(this.id_7308(), var2.id_7308()) != 0) {
                return false;
            }

            if (Float.compare(this.id_7309(), var2.id_7309()) != 0) {
                return false;
            }

            if (this.id_1630() != var2.id_1630()) {
                return false;
            }

            if (this.id_1631() != var2.id_1631()) {
                return false;
            }

            if (this.id_7310() != var2.id_7310()) {
                return false;
            }

            if (this.id_2717() != var2.id_2717()) {
                return false;
            }

            Cls_323 var3 = this.id_1639();
            Cls_323 var4 = var2.id_1639();
            if (var3 == null) {
                if (var4 != null) {
                    return false;
                }
            } else if (!var3.equals(var4)) {
                return false;
            }

            Cls_323 var5 = this.id_1624();
            Cls_323 var6 = var2.id_1624();
            if (var5 == null ? var6 == null : var5.equals(var6)) {
                String var7 = this.getName();
                String var8 = var2.getName();
                if (var7 == null) {
                    if (var8 != null) {
                        return false;
                    }
                } else if (!var7.equals(var8)) {
                    return false;
                }

                return true;
            } else {
                return false;
            }
        }
    }

    public Cls_259 id_1648() {
        float var1 = this.Cls_013.id_5323();
        return Cls_424.id_7188(new Cls_259(this.ElytraSwapModule), new Cls_259(this.id_7303), var1);
    }

    public int id_7310() {
        return this.id_7304;
    }

    public Cls_259 id_7312() {
        float var1 = this.Cls_013.id_5323();
        return Cls_424.id_7188(new Cls_259(this.id_7304), new Cls_259(this.id_5433), var1);
    }

    public Cls_259 id_7313() {
        float var1 = this.Cls_013.id_5323();
        return Cls_424.id_7188(new Cls_259(this.id_7304), new Cls_259(this.id_5433), var1);
    }

    public void id_7314(class_4587 var1, double var2) {
        Cls_358.id_6283(
            var1,
            this.Cls_157 - 34.0F,
            this.id_3747 + 2.5F,
            27.0F,
            10.0F,
            Cls_549.all(2.0F),
            new Cls_259(this.id_5433).id_5167((int)var2).id_5166(0.4F + this.id_7301.id_5323() * 0.7F),
            new Cls_259(this.id_5433).id_5167((int)var2).id_5166(0.4F + this.id_7301.id_5323() * 0.7F),
            new Cls_259(this.id_7303).id_5167((int)var2).id_5166(0.4F + this.id_7301.id_5323() * 0.7F),
            new Cls_259(this.id_7303).id_5167((int)var2).id_5166(0.4F + this.id_7301.id_5323() * 0.7F)
        );
    }

    public void id_7315(float var1) {
        this.id_3747 = var1;
    }

    public void id_7316(int var1) {
        this.id_7304 = var1;
    }

    public void id_7317(Cls_323 var1) {
        this.Cls_013 = var1;
    }

    public float id_7309() {
        return this.id_3747;
    }

    private static String[] ooxuhxxdod(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite e0zfrxx4lnzw(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ f2wwkg66j9 ^ var1.hashCode() ^ var5 + asj65fh ^ var8 * 968682735 ^ f2wwkg66j9, 10) ^ asj65fh
                );
            }

            String[] var9 = ooxuhxxdod(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[1], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[2], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[2], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    public Cls_323 id_1624() {
        return this.id_7301;
    }

    public Cls_259 id_7318() {
        float var1 = this.Cls_013.id_5323();
        return Cls_424.id_7188(new Cls_259(this.id_7304), new Cls_259(this.id_5433), var1);
    }

    public int id_1630() {
        return this.id_5433;
    }

    public String id_7319() {
        String var1 = String.valueOf(this.id_1639());
        return "Theme(animation="
            + var1
            + ", checkAnimation="
            + this.id_1624()
            + ", x="
            + this.id_7308()
            + ", y="
            + this.id_7309()
            + ", name="
            + this.getName()
            + ", color1="
            + this.id_1630()
            + ", color2="
            + this.id_1631()
            + ", fromColor1="
            + this.id_7310()
            + ", fromColor2="
            + this.id_2717()
            + ")";
    }

    public Cls_259 id_1672() {
        return new Cls_259(32, 255, 32, 255);
    }

    public void id_1633(int var1) {
        this.id_5433 = var1;
    }

    public Cls_259 id_3180() {
        float var1 = this.Cls_013.id_5323();
        return Cls_424.id_7188(new Cls_259(this.id_7304), new Cls_259(this.id_5433), var1);
    }

    public Cls_259 id_7207() {
        float var1 = this.Cls_013.id_5323();
        return Cls_424.id_7188(new Cls_259(this.id_7304), new Cls_259(this.id_5433), var1);
    }

    public void id_2063(int var1) {
        this.ElytraSwapModule = var1;
    }

    public float id_7308() {
        return this.Cls_157;
    }

    public void id_3754(float var1) {
        this.Cls_157 = var1;
    }

    public int id_1631() {
        return this.id_7303;
    }

    protected boolean id_3996(Object var1) {
        return var1 instanceof Cls_431;
    }

    public Cls_259 Cls_140() {
        float var1 = this.Cls_013.id_5323();
        return Cls_424.id_7188(new Cls_259(this.id_7304), new Cls_259(this.id_5433), var1);
    }

    public void id_7320(String var1) {
        this.id_7302 = var1;
    }

    public Cls_259 id_3366() {
        float var1 = this.Cls_013.id_5323();
        return Cls_424.id_7188(new Cls_259(this.id_7304), new Cls_259(this.id_5433), var1);
    }

    public int id_2717() {
        return this.ElytraSwapModule;
    }
}
