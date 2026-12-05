package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public abstract class Cls_155 extends Cls_736 {
    private static final int rmgra91kw = 369158606;
    private static final int k7gvum46 = 1986407345;

    public Cls_155(String var1) {
        super(var1);
    }



    public abstract Color id_0431();

    public abstract Color id_0432();

    public abstract Color id_0433();

    public abstract Color id_0434();

    private static CallSite kn1ekke2yu(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ rmgra91kw ^ var1.hashCode()) + var5 + k7gvum46 + var8 ^ rmgra91kw, 23) + k7gvum46);
            }

            String[] var9 = fwz4xs2p(new String(var7));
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

    public abstract Color id_0435();

    public abstract Color id_0436();

    public abstract Color Cls_136();

    public abstract Color id_0437();

    public abstract Color id_0438();

    private static String[] fwz4xs2p(String var0) {
        return var0.split("\u0003\u001a", -1);
    }

    public Cls_155 id_2961() {
        for (Cls_774 var2 : (java.util.List<Cls_774>)this.id_1636()) {
            switch (var2.getName()) {
                case "Primary":
                    var2.id_1637(this.id_0434());
                    break;
                case "Secondary":
                    var2.id_1637(this.id_0438());
                    break;
                case "Blur":
                    var2.id_1637(this.id_0435());
                    break;
                case "Widget blur":
                    var2.id_1637(this.id_0431());
                    break;
                case "Background blur":
                    var2.id_1637(this.id_0437());
                    break;
                case "Text":
                    var2.id_1637(this.id_0436());
                    break;
                case "Inactive text":
                    var2.id_1637(this.id_0432());
                    break;
                case "Knob":
                    var2.id_1637(this.Cls_136());
                    break;
                case "Inactive knob":
                    var2.id_1637(this.id_0433());
            }
        }

        return this;
    }
}
