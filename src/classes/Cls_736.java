package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.List;

public class Cls_736 {
    private final String id_10729;
    private final List<Cls_774> id_10730 = new ArrayList<>();
    private static final int dblpfvrq = -9240416;
    private static final int cu1d62few = 1977602931;

    public String getName() {
        return this.id_10729;
    }

    public Cls_736(String var1) {
        this.id_10729 = var1;
        this.id_10730.add(new Cls_774("Primary", new Color(190, 141, 255)));
        this.id_10730.add(new Cls_774("Secondary", new Color(168, 108, 255)));
        this.id_10730.add(new Cls_774("Blur", new Color(37, 33, 46)));
        this.id_10730.add(new Cls_774("Widget blur", new Color(23, 23, 32, 255)));
        this.id_10730.add(new Cls_774("Background blur", new Color(35, 29, 47, 255)));
        this.id_10730.add(new Cls_774("Text", new Color(231, 217, 255, 255)));
        this.id_10730.add(new Cls_774("Inactive text", new Color(152, 152, 152)));
        this.id_10730.add(new Cls_774("Knob", new Color(181, 151, 252)));
        this.id_10730.add(new Cls_774("Inactive knob", new Color(255, 255, 255)));
        this.id_10730.add(new Cls_774("Positive", new Color(130, 255, 130)));
        this.id_10730.add(new Cls_774("Middle", new Color(255, 200, 95)));
        this.id_10730.add(new Cls_774("Negative", new Color(255, 80, 80)));
    }



    public Color id_4508() {
        return this.id_1896("Widget blur");
    }

    public Color id_1896(String var1) {
        for (Cls_774 var3 : this.id_10730) {
            if (var3.getName().equalsIgnoreCase(var1)) {
                return var3.id_7930();
            }
        }

        return new Color(-1);
    }

    public Color id_4071() {
        return this.id_1896("Inactive text");
    }

    public Color id_1628() {
        return this.id_1896("Secondary");
    }

    public Color id_1627() {
        return this.id_1896("Primary");
    }

    public List<Cls_774> id_1636() {
        return this.id_10730;
    }

    public Color id_4519() {
        return this.id_1896("Blur");
    }

    private static CallSite wai76s7xbc(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ dblpfvrq ^ var1.hashCode()) + var5 + cu1d62few + var8 ^ dblpfvrq, 12) + cu1d62few);
            }

            String[] var9 = iaybf1efq4(new String(var7));
            int var10 = Integer.parseInt(var9[1]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[4], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[4], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    public Color id_10731() {
        return this.id_1896("Knob");
    }

    public Color id_4517() {
        return this.id_1896("Middle");
    }

    public Color Cls_333() {
        return this.id_1896("Negative");
    }

    public Color id_4526() {
        return this.id_1896("Text");
    }

    public Color id_4513() {
        return this.id_1896("Inactive knob");
    }

    private static String[] iaybf1efq4(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public Color id_4510() {
        return this.id_1896("Background blur");
    }

    public Color id_4524() {
        return this.id_1896("Positive");
    }
}
