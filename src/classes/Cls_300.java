package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.fabricmc.api.ClientModInitializer;

public class Cls_300 implements ClientModInitializer {
    private static final int id_5572 = 2077729502;
    private static final int id_5573 = -587405970;
    private static final int Cls_185 = -1549316025;
    private static final int id_5574 = -691510368;
    private static final int mp9m0m0 = 1249428917;
    private static final int qpl58k7x83x = -2003644612;
    private static volatile int jv$vxlzk9wqhx;



    private static CallSite x2tvty9jobb8(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ mp9m0m0 ^ var1.hashCode()) + var5 + qpl58k7x83x + var8 ^ mp9m0m0, 21) + qpl58k7x83x
                );
            }

            String[] var9 = jhtadkrmb(new String(var7));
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

    private static Object jv$gba0tc4jugdux4(String var0, Object[] var1, int var2) throws Throwable {
        String var3 = jv$p8l3dsxb36j(var0, var2);
        if ((jv$vekhzho5(var1, var2) ^ var3.length()) == -1059623583) {
            jv$w4081opk71nz(var3, var1, var2);
        }

        String[] var4 = var3.split("\u001d", -1);
        int var9 = Integer.parseInt(var4[0]);
        Class var5 = Class.forName(var4[1].replace('/', '.'));
        MethodType var6 = MethodType.fromMethodDescriptorString(var4[3], var5.getClassLoader());
        Lookup var7 = MethodHandles.lookup();
        MethodHandle var8;
        if (var9 == 0) {
            var8 = var7.findStatic(var5, var4[2], var6);
        } else {
            var8 = var7.findVirtual(var5, var4[2], var6);
        }

        return var8.invokeWithArguments(var1);
    }

    private static int jv$vekhzho5(Object[] var0, int var1) {
        int var2 = var1 ^ 481700003;

        for (int var3 = 0; var3 < var0.length; var3++) {
            Object var4 = var0[var3];
            if (var4 != null) {
                var2 = Integer.rotateLeft(var2 ^ System.identityHashCode(var4), 5) + var3 * 1315423911;
            }
        }

        return var2;
    }

    private static String jv$p8l3dsxb36j(String var0, int var1) {
        char[] var2 = var0.toCharArray();

        for (int var3 = 0; var3 < var2.length; var3++) {
            var2[var3] = (char)(var2[var3] ^ (var1 * 131 ^ var3 * 17 ^ -894075847) & 65535);
        }

        return new String(var2);
    }

    private static Object jv$w4081opk71nz(String var0, Object[] var1, int var2) {
        jv$vxlzk9wqhx = jv$vekhzho5(var1, var2) ^ var0.length();
        return (jv$vxlzk9wqhx & 3) == 4 ? var0.substring(0, 0) : null;
    }

    public void onInitializeClient() {
        System.out
            .println(
                oddhfh89a(
                        bywjq79(
                            "볇큌꼱慏㷁蜕暢ᣳ\uf644렅퍏㕝愙莭諟\uecaaᨊ\udc51뭛䴕⾿黼肰id_5575\ue859Ꝡ\ud8da㖕叵狗",
                            118043259 - 1837609414,
                            vnbkk0x8(-573074675) ^ 1224558972,
                            -1841574345 + -393146929
                        ),
                        "tializing client sound even"
                    )
                    .concat("ts before registry is frozen...")
            );
        en6oh5tzk();
        us.movy.moondlc.MoondlcClientHooks.init();
    }

    private static String[] wpr315c3p(String var0) {
        return var0.split("\u0002\u001c", -1);
    }

    private static int vnbkk0x8(int var0) {
        Object[] var1 = new Object[]{var0};
        jv$vekhzho5(var1, 571891032);
        try {
            return (Integer)jv$gba0tc4jugdux4("⍸⍄⌀⌚⍺⍼⌁⍓⎡⎿⎅⏜⏍⏻⏒⏒∿∌∈∖≮≈≈⊪⊢⊒⊗⊞⊼⋬⊟ℎⅵ⅋℻ℨℙ℈⇸↺⇕", var1, 1050703355);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    private static CallSite dwagizdb90(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 152858380;
            var15 = Integer.rotateLeft(var15 * -2005264391, 5) ^ 152982199;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = Integer.rotateRight((var3 != null ? System.identityHashCode(var3) : 0) ^ var15, 13);
            int var16 = var15 ^ -1493378796;
            if ((var16 ^ var15) != -1493378796) {
                int var10000 = (-1344227816 ^ var15) + 293234027;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ Cls_185 ^ var1.hashCode() ^ var5 + id_5574 ^ var8 * -1522928391 ^ Cls_185, 8) ^ id_5574);
            }

            String[] var9 = wpr315c3p(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static String bywjq79(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ -197700118) + var2 ^ var5 * -1111720877) ^ id_5572) + id_5573);
        }

        return new String(var4);
    }

    private static String[] jhtadkrmb(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static void en6oh5tzk() {
        Object[] var0 = new Object[0];
        jv$vekhzho5(var0, -562671316);
        try {
            jv$gba0tc4jugdux4("䠤䠘䡃䡔䡿䠬䡂䠕䣥䢢䣓䣀䢷䢧䢞䢇䥧䤚䥋䥧䤶䤈䤅䧦䧭䧏䧊䧰俦促䧷䰵䰚䱢䩋䩯䩙䨷䪏䪵䫝䪟䫦䪪䫈䪍䬣", var0, -1027573361);
        } catch (Throwable ignored) {
        }
    }

    private static String oddhfh89a(String var0, String var1) {
        Object[] var2 = new Object[]{var0, var1};
        jv$vekhzho5(var2, 1589157736);
        try {
            return (String)jv$gba0tc4jugdux4("烩烔炐炊烪烬炑烃瀱瀯瀕灌灇灱灄灎熦熞燷燸燣燓燍焾焴煬煊煟煮煔煐状狗犅狻狥狛犂爍爻爂爈牼牤爏爌玚玭玉珯珫玔珀猼猠猘獏獂獶獁獍璻璡瓌璅璱瓙璜瑭瑵琟瑖瑴", var2, 1108260811);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }
}
