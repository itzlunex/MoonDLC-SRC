package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_2960;

public class Cls_648 extends Cls_744 {
    private final String id_8092;
    private final float id_0948;
    private final String id_9853;
    private final Runnable id_9854;
    private final Cls_462 id_6971 = new Cls_462(400L, 0.0F, Cls_195.id_2354);
    private final Cls_462 id_4916 = new Cls_462(200L, 0.0F, Cls_195.id_3847);
    private static final int thjs7g9pxru = 571550499;
    private static final int xfdxeapgid = -898021425;

    public Cls_648(String var1, float var2, String var3, Runnable var4) {
        this.id_8092 = var1;
        this.id_0948 = var2;
        this.id_9853 = var3;
        this.id_9854 = var4;
    }



    public void id_9855(double var1, double var3, int var5) {
        if (this.Cls_112(var1, var3) && var5 == 0 && this.id_6971.id_2732() == 1.0F) {
            this.id_9854.run();
        }
    }

    private static CallSite q3fid0z9b3uox(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ thjs7g9pxru ^ var1.hashCode() ^ var5 + xfdxeapgid ^ var8 * 1061691475 ^ thjs7g9pxru, 9) ^ xfdxeapgid
                );
            }

            String[] var9 = c8z8w3qrq71uk(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[3], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[3], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] c8z8w3qrq71uk(String var0) {
        return var0.split("\u0004\u001a", -1);
    }

    public Cls_462 id_9856() {
        return this.id_6971;
    }

    public void Cls_126(Cls_220 var1) {
        boolean var2 = this.Cls_112(var1.getMouseX(), var1.getMouseY()) && this.id_6971.id_2732() == 1.0F;
        this.id_4916.id_3998(var2);
        float var3 = this.id_6971.id_2732();
        float var4 = this.id_4916.id_2732();
        float var5 = 0.38F * var3;
        float var6 = 20.0F;
        float var7 = 20.0F;
        float var8 = 30.0F;
        var1.drawRoundedRect(this.id_9857, this.id_2620, this.HitMarkerModule, this.id_9858, Cls_146.all(6.0F), new Cls_574(var6, var7, var8).id_2315(255.0F * var5));
        float var9 = 255.0F * var3;
        float var10 = 10.0F;
        float var11 = this.id_2620 + (this.id_9858 - this.id_0948) / 2.0F;
        var1.drawTexture(class_2960.method_60655("moondlc", this.id_8092), this.id_9857 + var10, var11, this.id_0948, this.id_0948, Cls_574.id_2298.id_2315(var9));
        Cls_099 var12 = Cls_316.id_3133.id_9859(12.0F);
        float var13 = this.id_9857 + var10 + this.id_0948 + 7.0F;
        float var14 = this.id_2620 + (this.id_9858 - var12.id_2010()) / 2.0F - 1.0F;
        var1.drawText(var12, this.id_9853, var13, var14, Cls_574.id_2298.id_2315(var9));
    }
}
