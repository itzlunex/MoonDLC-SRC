package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import us.movy.moondlc.Moondlc;

public class Cls_311 {
    private final List<Cls_417> Cls_378 = new CopyOnWriteArrayList<>();
    private final List<Cls_685> id_5689 = new CopyOnWriteArrayList<>();
    private final Cls_255<Cls_021> id_5690 = this::id_5691;
    private static final int barxgt3wu8 = 162397690;
    private static final int mblj8bk1 = 920107182;

    public Cls_311() {
        Moondlc.getInstance().getEventManager().id_3618(this);
    }



    public void id_0118(Cls_754 var1, String var2, String var3) {
        try {
            Cls_321.id_5692(var2, var3);
        } catch (Exception var5) {
        }
    }

    public List id_5693() {
        return this.Cls_378;
    }

    private static String[] tkm53ktlgx(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public List id_5694() {
        return this.id_5689;
    }

    private void id_5691(Cls_021 var1) {
        for (Cls_417 var3 : this.Cls_378) {
            var3.id_5695();
        }

        float var5 = 0.0F;

        for (Cls_685 var4 : this.id_5689) {
            var4.id_5696();
            var4.id_5697(var1.id_0821(), var5);
            if (var4.id_5698().id_0228() >= 0.5F || !var4.id_5699().Cls_363(var4.id_5700())) {
                var5 += 30.0F;
            }
        }

        this.Cls_378.removeIf(Cls_417::id_5701);
        this.id_5689.removeIf(Cls_685::id_5702);
    }

    private static CallSite gg9wo7adlkomu(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ barxgt3wu8 ^ var1.hashCode() ^ var5 + mblj8bk1 + var8 * -1430937915) + barxgt3wu8) ^ mblj8bk1
                );
            }

            String[] var9 = tkm53ktlgx(new String(var7));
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

    public void id_1397(Cls_754 var1, String var2) {
        this.Cls_378.add(new Cls_417(var1, var2));

        try {
            String var3 = var2.toLowerCase();
            if (!var3.contains("loaded") && !var3.contains("загружен")) {
                boolean var4 = var3.contains("enabled") || var3.contains("включен") || var3.contains("enable");
                boolean var5 = var3.contains("disabled") || var3.contains("выключен") || var3.contains("disable");
                if (!var4 && !var5) {
                    Cls_321.id_5692("Info", var2);
                } else {
                    String var6 = var2;
                    var6 = var6.replace("enabled", "")
                        .replace("disabled", "")
                        .replace("Enabled", "")
                        .replace("Disabled", "")
                        .replace("включен", "")
                        .replace("выключен", "")
                        .trim();
                    Cls_321.id_5703(var6, var4);
                }
            } else {
                Cls_321.id_5704(var2);
            }
        } catch (Exception var7) {
        }
    }
}
