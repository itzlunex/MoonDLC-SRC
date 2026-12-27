package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import net.minecraft.class_241;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_7833;
import org.joml.Vector2i;

public class Cls_706 implements Cls_595 {
    private static final Cls_706 id_8856 = null;
    private Vector2i id_1637 = null;
    private Vector2i id_10144 = null;
    private final Cls_054 id_10464 = new Cls_054();
    private final Cls_054 id_10465 = new Cls_054();

    public void id_0852(Vector2i var1) {
        this.id_1637 = var1;
    }

    private static double id_6634(double var0) {
        return Math.toDegrees(var0);
    }

    public Cls_054 id_10467() {
        return this.id_10465;
    }

    public static Cls_706 id_0845() {
        return id_8856;
    }

    public Vector2i id_0846() {
        return this.id_1637;
    }

    public void id_5206(class_332 var1) {
        if (this.id_1637 != null) {
            this.id_10144 = this.id_1637;
        }

        if (var1 != null) {
            float var2 = Cls_280.id_5448().id_5449();
            boolean var3 = this.id_1637 == null;
            boolean var4 = this.id_10144 == null;
            float var5 = !var4 ? this.id_10469(this.id_10144) : this.id_10469(new Vector2i(0, 0));
            float var6 = 10.0F;
            float var7 = 3.0F;
            this.id_10464.id_1128();
            this.id_10465.id_1128();
            this.id_10464.Cls_652(var5 <= var7 ? 0.0 : (var5 >= var6 ? 1.0 : (var5 - var7) / (var6 - var7)), 500L, Cls_381.id_2087);
            this.id_10465.Cls_652(var3 ? 0.0 : 1.0, 500L, Cls_381.id_2087);
            if (!(this.id_10464.id_1127() < 0.1) && !(this.id_10465.id_1127() < 0.1)) {
                float var8 = (float)this.id_10465.id_1127();
                double var9 = this.id_10464.id_1127() * var8;
                float var11 = mc.method_22683().method_4486() / 2.0F;
                float var12 = mc.method_22683().method_4502() / 6.0F;
                float var13 = var3 ? 0.0F : this.id_10144.x;
                float var14 = var3 ? 0.0F : this.id_10144.y;
                float var15 = this.id_3151(new class_241(var13, var14)) - mc.field_1724.method_36454();
                float var16 = 12.0F * var2;
                var1.method_51448().method_22903();
                var1.method_51448().method_46416(var11, var12, 0.0F);
                var1.method_51448().method_22907(class_7833.field_40718.rotationDegrees(var15));
                var1.method_51448().method_46416(-var11, -var12, 0.0F);
                Color var17 = Cls_117.id_2408(Cls_217.id_1860((int)var9), (int)(255.0 * var9));
                Cls_349 var18 = new Cls_349(var17.getRed(), var17.getGreen(), var17.getBlue(), var17.getAlpha());
                ArrowsModule.id_1287().id_1293(Cls_721.of(var1), var11, var12 - var16 * 1.75F, 22.0F * var2, var18, true);
                var1.method_51448().method_22909();
                float var19 = var12 + var16 * (2.0F - var8);
                Cls_121.id_1879.id_2495(var1.method_51448(), String.format("%.1f", var5) + "m", var11, var19, 8.0F * var2, Cls_217.id_1891((int)(255.0 * var9)));
            }
        }
    }

    private float id_3151(class_241 var1) {
        if (!id_1200()) {
            Cls_834.id_0022();
        }

        if (mc.field_1724 == null) {
            return 0.0F;
        }

        double var2 = var1.field_1343 - mc.field_1724.method_19538().field_1352;
        double var4 = var1.field_1342 - mc.field_1724.method_19538().field_1350;
        return (float)(-id_6634(Math.atan2(var2, var4)));
    }

    private float id_10469(Vector2i var1) {
        double var2 = mc.field_1724.method_19538().field_1352 - var1.x;
        double var4 = mc.field_1724.method_19538().field_1350 - var1.y;
        return class_3532.method_15355((float)(var2 * var2 + var4 * var4));
    }

    public Cls_054 id_10470() {
        return this.id_10464;
    }

    public void id_10471(Vector2i var1) {
        this.id_10144 = var1;
    }

    public Vector2i id_1618() {
        return this.id_10144;
    }

    private static boolean id_1200() {
        return Cls_834.id_0021();
    }

    private static String[] rltvbkcf8t2ny(String var0) {
        return var0.split("\u0002\u0016", -1);
    }
}
