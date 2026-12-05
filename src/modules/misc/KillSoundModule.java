package us.m0vy.moondlc.m0vyguard;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.Random;
import java.util.Map.Entry;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import javax.sound.sampled.LineEvent;
import javax.sound.sampled.FloatControl.Type;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_2663;
import net.minecraft.class_2960;
import net.minecraft.class_3298;
import net.minecraft.class_3966;

@ModuleInfo(name = "KillSound", category = ModuleCategory.id_2775, desc = "Plays sounds on kill")
public class KillSoundModule extends ModuleBase {
    private static final long id_6683 = 12000L;
    private static final long Cls_092 = 2500L;
    private static final long id_6684 = 300L;
    private static String[] id_5033 = new String[0];
    private final Cls_366 id_1782 = new Cls_366(this, "Volume")
        .id_0154(1.0F)
        .id_0155(Float.intBitsToFloat(1036715454 + 97188418))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(2104055173 ^ 1067537797));
    private final Random Cls_731 = new Random();
    private final Map id_6685 = new HashMap();
    private class_1309 id_6686;
    private long id_5114;
    private Clip id_6687;
    private long id_6688;
    private final Cls_255<Cls_048> id_6689 = this::id_6690;
    private final Cls_255<Cls_235> id_6691 = this::id_6692;
    private final Cls_255<Cls_261> id_1438 = this::id_6693;
    private final Cls_255<Cls_024> id_3601 = this::id_6694;
    private static final int id_5000 = 970175059;
    private static final int id_1243 = 1181382343;
    private static final int id_6695 = -1425759168;
    private static final int id_6696 = -1900558075;
    private static final int cuxstt664 = -1338640167;
    private static final int sds38wsbsh = -1802920659;



    @Override
    public void nc() {
        int var1 = Cls_786.id_6697(-1106575821);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1372064566;
        if ((var2 ^ var1) != 1372064566) {
            int var10000 = Integer.rotateLeft(-272435963 ^ var1, 16) - 217664214;
            var10000 = (int)(3274217225842912079L ^ var1 ^ 5404463701304145713L);
        }

        this.id_6698();
        this.id_6685.clear();
        this.id_6686 = null;
    }

    private static int id_6699(class_1309 var0) {
        int var1 = 1126359098;
        var1 = Integer.rotateLeft(var1 * 1814797019, 13) ^ -441821032;
        int var2 = var1 ^ -2109640448;
        if ((var2 ^ var1) != -2109640448) {
            int var10000 = (-1050439366 ^ var1) + -162564749;
        }

        return var0.method_5628();
    }

    private void Cls_553(byte[] var1, float var2) {
        try {
            int var7 = 1136722068;
            var7 = Integer.rotateLeft(var7 * -679390199, 16) ^ -1091227273;
            var7 = Integer.rotateRight(System.identityHashCode(this) ^ var7, 24);
            var7 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var7;
            int var8 = var7 ^ -30762230;
            if ((var8 ^ var7) != -30762230) {
                int var10000 = (-1108632674 ^ var7) - -1230746718;
            }

            AudioInputStream var3 = AudioSystem.getAudioInputStream(new ByteArrayInputStream(var1));

            try {
                Clip var4 = id_5573();
                var4.open(var3);
                if (var4.isControlSupported(Type.MASTER_GAIN)) {
                    FloatControl var5 = (FloatControl)var4.getControl(Type.MASTER_GAIN);
                    float var6 = (float)(
                        Double.longBitsToDouble(8849227946215139279L ^ 4249926826763020239L)
                            * Math.log10(Math.max(id_6700(Integer.rotateLeft(803152182 ^ 1945620921, 14)), var2))
                    );
                    var5.setValue(Math.max(var5.getMinimum(), id_1548(var6, var5.getMaximum())));
                }

                this.id_6687 = var4;
                var4.addLineListener(varEv -> this.id_6611(var4, varEv));
                var4.start();
            } catch (Throwable var10) {
                if (var3 != null) {
                    try {
                        id_5471(var3);
                    } catch (Throwable var9) {
                        var10.addSuppressed(var9);
                    }
                }

                throw var10;
            }

            if (var3 != null) {
                var3.close();
            }
        } catch (Exception var11) {
            System.err.println("KillSound play error: " + var11.getMessage());
        }
    }

    private static float id_1548(float var0, float var1) {
        int var2 = -370578879;
        var2 = Integer.rotateLeft(var2 * 1874970937, 6) ^ -255700526;
        var2 = Integer.rotateLeft(Float.floatToIntBits(var1) ^ var2, 11);
        int var3 = var2 ^ 914526526;
        if ((var3 ^ var2) != 914526526) {
            int var10000 = (-546571393 ^ var2) - 2022585247;
        }

        return Math.min(var0, var1);
    }

    private static Clip id_5573() {
        int var0 = 20886804;
        var0 = Integer.rotateLeft(var0 * -1787322185, 21) ^ 860357464;
        int var1 = var0 ^ 871031244;
        if ((var1 ^ var0) != 871031244) {
            int var10000 = (852776152 ^ var0) - 1924516852;
        }

        try {
            return AudioSystem.getClip();
        } catch (javax.sound.sampled.LineUnavailableException e) {
            throw new RuntimeException(e);
        }
    }

    private static int id_4751(class_1309 var0) {
        int var1 = -1152286390;
        var1 = Integer.rotateLeft(var1 * -909290933, 24) ^ -463770906;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1387391478;
        if ((var2 ^ var1) != -1387391478) {
            int var10000 = (371169088 ^ var1) + -622544795;
        }

        return var0.method_5628();
    }

    private static int id_6701(class_1309 var0) {
        int var1 = Cls_786.id_6697(-1563053558);
        int var2 = var1 ^ -1386899309;
        if ((var2 ^ var1) != -1386899309) {
            int var10000 = (Integer.rotateLeft(260057753 ^ var1, 4) + -454899774) * 260057753;
            var10000 = (int)(-3660717706521023665L ^ var1 ^ -848784381299902540L);
        }

        return var0.method_5628();
    }

    private static void id_5471(AudioInputStream var0) {
        int var1 = -1229779682;
        var1 = Integer.rotateLeft(var1 * -1033710651, 15) ^ 730136578;
        int var2 = var1 ^ 1458729340;
        if ((var2 ^ var1) != 1458729340) {
            int var10000 = (-532579230 ^ var1) - -1889716303;
        }

        try {
            var0.close();
        } catch (java.io.IOException ignored) {
        }
    }

    private static String[] id_6702(String var0) {
        int var5 = Cls_786.id_6697(2064225150);
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        int var6 = var5 ^ 2079749508;
        if ((var6 ^ var5) != 2079749508) {
            int var10000 = (Integer.rotateRight(16770810 ^ var5, 3) + 593139585) * 16770811;
        }

        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private void id_1615(byte[] var1, float var2) {
        int var3 = -1920800193;
        var3 = Integer.rotateLeft(var3 * -1345589379, 4) ^ -1150440048;
        var3 = Integer.rotateRight(System.identityHashCode(this) ^ var3, 25);
        var3 = Float.floatToIntBits(var2) ^ var3;
        int var4 = var3 ^ 563043867;
        if ((var4 ^ var3) != 563043867) {
            int var10000 = (-1408388060 ^ var3) - -7957789;
        }

        this.Cls_553(var1, var2);
    }

    private static void id_6703(KillSoundModule var0, String var1) {
        int var2 = 6962799;
        var2 = Integer.rotateLeft(var2 * 1692502521, 23) ^ 1461432139;
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 12);
        int var3 = var2 ^ 2145020315;
        if ((var3 ^ var2) != 2145020315) {
            int var10000 = (2142263284 ^ var2) - 1636180836;
        }

        var0.id_6704(var1);
    }

    private static String id_6705(String var0, int var1, int var2, int var3) {
        int var6 = -1162678422;
        var6 = Integer.rotateLeft(var6 * 398524085, 23) ^ -1599455830;
        var6 = var1 ^ var6;
        var6 = var3 ^ var6;
        int var7 = var6 ^ -1245402363;
        if ((var7 ^ var6) != -1245402363) {
            int var10000 = (259409007 ^ var6) - 1166747581;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ 482123889) + var2 ^ var5 * 830513151) ^ id_5000) + id_1243);
        }

        return new String(var4);
    }

    private static class_1309 id_3348(class_1309 var0) {
        int var1 = 1073733125;
        var1 = Integer.rotateLeft(var1 * 537626521, 18) ^ -1531257422;
        int var2 = var1 ^ -1159173821;
        if ((var2 ^ var1) != -1159173821) {
            int var10000 = (-2062043322 ^ var1) - 988410626;
        }

        return var0.method_6124();
    }

    private static float id_6700(int var0) {
        int var1 = Cls_786.id_6697(-921151099);
        var1 = var0 ^ var1;
        int var2 = var1 ^ 509438485;
        if ((var2 ^ var1) != 509438485) {
            int var10000 = (Integer.rotateLeft(-683330672 ^ var1, 13) + 364830123) * -683330671;
        }

        return Float.intBitsToFloat(var0);
    }

    private static CallSite toon0k9v6km6v9(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ cuxstt664 ^ var1.hashCode() ^ var5 + sds38wsbsh ^ var8 * -954702073 ^ cuxstt664, 8) ^ sds38wsbsh
                );
            }

            String[] var9 = f92qu6ip3wdr6(new String(var7));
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

    private static String[] f92qu6ip3wdr6(String var0) {
        return var0.split("\u0004\u001c", -1);
    }

    private void id_6706(class_1297 var1, long var2) {
        try {
            int var7 = 275704267;
            var7 = Integer.rotateLeft(var7 * 1668949711, 25) ^ 230772348;
            var7 = System.identityHashCode(this) ^ var7;
            int var8 = var7 ^ -947821326;
            if ((var8 ^ var7) != -947821326) {
                int var10000 = (-672166599 ^ var7) - 641069679;
            }

            if ((477 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var9) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (mc.field_1724 != null && var1 instanceof class_1309 var4 && var4 != mc.field_1724 && var4 instanceof class_1657) {
            long var5 = System.currentTimeMillis();
            this.id_6685.put(var4.method_5628(), var5);
            this.id_6686 = var4;
            this.id_5114 = var5 - ((-7236991487047098020L ^ -7236991487047102532L) - var2);
        }
    }

    private static CallSite id_6707(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -2095007755;
            var15 = Integer.rotateLeft(var15 * -689011897, 28) ^ 2110013408;
            var15 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 6);
            var15 = var4 ^ var15;
            int var16 = var15 ^ -1714950816;
            if ((var16 ^ var15) != -1714950816) {
                int var10000 = (451369621 ^ var15) + 1515595590;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_6695 ^ var1.hashCode() ^ var5 + id_6696 ^ var8 * -463832495 ^ id_6695, 17) ^ id_6696);
            }

            String[] var9 = id_6702(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private void id_6690(Cls_048 var1) {
        int var2 = Cls_786.id_6697(496082067);
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 8);
        int var3 = var2 ^ 1391909283;
        if ((var3 ^ var2) != 1391909283) {
            int var10000 = (Integer.rotateLeft(1332167984 ^ var2, 12) + -1579220981) * 1332167985;
        }

        this.id_6706(var1.id_0453(), 524197098865468295L ^ 524197098865462631L);
    }

    private void id_6693(Cls_261 var1) {
        int var5 = Cls_786.id_6697(-1172805593);
        int var6 = var5 ^ 878427133;
        if ((var6 ^ var5) != 878427133) {
            int var10000 = (Integer.rotateRight(-1908157478 ^ var5, 4) + 1049904801) * -1908157477;
        }

        if (mc.field_1724 != null && mc.field_1687 != null && mc.field_1724.method_5805() && mc.field_1724.field_6213 <= 0) {
            if (var1.id_1704() instanceof class_2663 var2
                && var2.method_11470() == 3
                && var2.method_11469(mc.field_1687) instanceof class_1309 var4
                && this.id_6708(var4, var4.method_6065())) {
                this.IgnoreEntityModule();
                this.id_6709(var4);
            }
        }
    }

    private void id_6692(Cls_235 var1) {
        try {
            int var3 = -20722113;
            var3 = Integer.rotateLeft(var3 * 889340139, 18) ^ 999795154;
            var3 = System.identityHashCode(this) ^ var3;
            int var4 = var3 ^ 108724150;
            if ((var4 ^ var3) != 108724150) {
                int var10000 = (-122080887 ^ var3) + -1871158913;
            }

            if ((240 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        class_1309 var2 = var1.id_4797();
        if (this.id_6708(var2, var1.id_4148() != null ? var1.id_4148().method_5529() : null)) {
            this.IgnoreEntityModule();
            this.id_6709(var2);
        }
    }

    private void id_6694(Cls_024 var1) {
        int var6 = -2026513152;
        var6 = Integer.rotateLeft(var6 * -1752993559, 19) ^ -1774668739;
        var6 = Integer.rotateLeft(System.identityHashCode(this) ^ var6, 20);
        int var7 = var6 ^ -1712170023;
        if ((var7 ^ var6) != -1712170023) {
            int var10000 = (516392665 ^ var6) + -1198168385;
        }

        if (mc.field_1724 != null && mc.field_1687 != null && mc.field_1724.method_5805() && mc.field_1724.field_6213 <= 0) {
            class_1309 var2 = Cls_052.id_1118();
            if (var2 != null) {
                this.id_6706(var2, 1838732270920557035L ^ 1838732270920558639L);
            }

            if (mc.field_1765 instanceof class_3966 var3) {
                this.id_6706(var3.method_17782(), -3584586091241424780L ^ -3584586091241426512L);
            }

            long var8 = System.currentTimeMillis();
            Iterator var5 = this.id_6685.entrySet().iterator();

            while (var5.hasNext()) {
                if (var8 - (Long)((Entry)var5.next()).getValue() > (8714250131793898122L ^ 8714250131793888362L)) {
                    var5.remove();
                }
            }

            if (this.id_6686 != null && (this.id_6686.method_6032() <= 0.0F || !this.id_6686.method_5805())) {
                if (this.id_6708(this.id_6686, this.id_6686.method_6065())) {
                    this.IgnoreEntityModule();
                }

                this.id_6709(this.id_6686);
            }
        } else {
            this.id_6685.clear();
            this.id_6686 = null;
        }
    }

    private boolean id_6708(class_1309 var1, class_1297 var2) {
        int var7 = -1474784792;
        var7 = Integer.rotateLeft(var7 * 830388143, 24) ^ 1795875724;
        var7 = Integer.rotateRight(System.identityHashCode(this) ^ var7, 18);
        var7 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var7;
        int var8 = var7 ^ 542373816;
        if ((var8 ^ var7) != 542373816) {
            int var10000 = (-2008324528 ^ var7) + -777713185;
        }

        if (mc.field_1724 != null && var1 != null && var1 != mc.field_1724 && var1 instanceof class_1657) {
            long var3 = System.currentTimeMillis();
            Long var5 = (Long)this.id_6685.get(id_4751(var1));
            if (var5 != null && var3 - var5 <= (3688650120593323925L ^ 3688650120593316213L)) {
                return true;
            } else if (this.id_6686 != null && this.id_6686.method_5628() == id_6701(var1) && var3 - this.id_5114 <= (-5210259836920135931L ^ -5210259836920147483L)) {
                return true;
            } else if (var2 != mc.field_1724 && id_3348(var1) != mc.field_1724) {
                class_1309 var6 = Cls_052.id_1118();
                return var6 != null
                    && var6.method_5628() == var1.method_5628()
                    && mc.field_1724.method_5739(var1) < Float.intBitsToFloat(696435887 + 398277457);
            } else {
                return true;
            }
        } else {
            return false;
        }
    }

    private void IgnoreEntityModule() {
        long var1 = 0L;
        int var5 = 0;
        int var3 = 845478363;
        var3 = Integer.rotateLeft(var3 * -978150473, 8) ^ 1837237789;
        var3 = Integer.rotateRight(System.identityHashCode(this) ^ var3, 15);
        int var4 = Integer.rotateLeft(var3 ^ 225437331, 10) ^ -1852628450 ^ -1852628450;

        while (true) {
            var5 = Integer.rotateRight(var4, 10) ^ var3;
            if (var5 > 343346026) {
                if (var5 > 658851386) {
                    if (var5 > 1539138168) {
                        if (var5 == 1547063741) {
                            int var36 = Integer.rotateRight(516943490 ^ var3, 6) + -1081376519;
                            var4 = Integer.rotateLeft(var3 ^ -243314361, 10);
                            var36 = (Integer.rotateLeft(-186916163 ^ var3, 17) - -1426189282) * -186916163;
                            var36 = (int)(3920749063910517583L ^ var3 ^ 7237428749643923715L);
                            var4 = Integer.rotateLeft(var3 ^ 1504149262, 10);
                            var36 = Integer.rotateLeft(567959241 ^ var3, 7) + 500111762;
                            var36 = (int)(-2060131898091050161L ^ var3 ^ 2060540977981451008L);
                            var4 = Integer.rotateLeft(var3 ^ 225437331, 10);
                            var5 -= 2;
                            continue;
                        }

                        if (var5 == 1796832352) {
                            int var10000 = (Integer.rotateRight(-1997969061 ^ var3, 4) + -1734254272) * -1997969061;
                            return;
                        }
                    } else {
                        if (var5 == 704385755) {
                            int var43 = (Integer.rotateLeft(649446644 ^ var3, 7) - -1268746041) * 649446645;
                            this.id_6688 = var1;
                            this.id_6698();
                            id_6703(this, id_5033[this.Cls_731.nextInt(id_5033.length)]);
                            return;
                        }

                        if (var5 == 1539138168) {
                            int var41 = (Integer.rotateLeft(611156437 ^ var3, 7) - 1839224838) * 611156437;
                            var41 = (int)(-1810675851032466609L ^ var3 ^ -6728233694832074641L);

                            try {
                                var5 += 5;
                                if ((4500514167233507789L ^ var3 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var4 = Integer.rotateLeft(var3 ^ 225437331, 10) + -88102245 - -88102245;
                            } catch (IllegalStateException var8) {
                                var4 = Integer.rotateLeft(var3 ^ 225437331, 10) ^ 916406576 ^ 916406576;
                            }
                            continue;
                        }
                    }
                } else {
                    if (var5 == 366262848) {
                        int var50 = (Integer.rotateLeft(-979961291 ^ var3, 11) - -240784474) * -979961291;
                        var50 = (int)(514628651431816015L ^ var3 ^ 6152061239447626649L);
                        var4 = (int)(Integer.rotateLeft(var3 ^ 803902759, 10) ^ -3208223754253983466L ^ -3208223754253983466L);
                        var50 = (Integer.rotateRight(1867793939 ^ var3, 16) + 2140281736) * 1867793939;

                        try {
                            var5 -= 2;
                            if ((4372345218291630771L ^ var3 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var4 = Integer.rotateLeft(var3 ^ 225437331, 10) ^ -234551293 ^ -234551293;
                        } catch (IllegalStateException var7) {
                            var4 = Integer.rotateLeft(var3 ^ 225437331, 10) ^ -1514962482 ^ -1514962482;
                        }

                        var5 += 5;
                        continue;
                    }

                    if (var5 == 640042967) {
                        int var48 = (Integer.rotateRight(1550540151 ^ var3, 14) - 895348900) * 1550540151;
                        var4 = Integer.rotateLeft(var3 ^ -1909361175, 10) ^ -2085349692 ^ -2085349692;
                        var48 = Integer.rotateRight(790976162 ^ var3, 8) + -1176298279;

                        try {
                            var5 -= 3;
                            if ((-2901250601037399963L ^ var3 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var4 = Integer.rotateLeft(var3 ^ 225437331, 10);
                        } catch (NoSuchElementException var9) {
                            var4 = (int)(Integer.rotateLeft(var3 ^ 225437331, 10) ^ -8973947345698740636L ^ -8973947345698740636L);
                        }

                        var5 += 3;
                        continue;
                    }

                    int var44 = (Integer.rotateRight(-1033874374 ^ var3, 11) + -1912090047) * -1033874373;
                    if (var5 == 658851386) {
                        var44 = (Integer.rotateRight(-86059146 ^ var3, 18) - 1700378245) * -86059145;
                        var4 = (int)(Integer.rotateLeft(var3 ^ 1539446246, 10) ^ -8646817683531530391L ^ -8646817683531530391L);
                        var44 = (Integer.rotateRight(1037547871 ^ var3, 10) - -2122509892) * 1037547871;
                        var4 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var3 ^ 1361636261, 10)));
                        var44 = (Integer.rotateRight(-819032270 ^ var3, 12) + 453047881) * -819032269;
                        var4 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var3 ^ 225437331, 10)));
                        var5 -= 5;
                        continue;
                    }
                }
            } else if (var5 > -1592874883) {
                if (var5 > -550767195) {
                    if (var5 == 225437331) {
                        int var58 = Integer.rotateRight(120929155 ^ var3, 3) + -472919016;
                        var1 = System.currentTimeMillis();
                        if (var1 - this.id_6688 < (-895500764205937188L ^ -895500764205937424L)) {
                            var58 = (int)(-2884127289482817494L ^ var3 ^ -687553172256718302L);
                            var4 = Integer.rotateLeft(var3 ^ 1796832352, 10) ^ 1580892533 ^ 1580892533;
                            var5 -= 3;
                        } else {
                            var4 = (int)(Integer.rotateLeft(var3 ^ 704385755, 10) ^ 8436769463322102584L ^ 8436769463322102584L);
                            var58 = (Integer.rotateRight(-700998754 ^ var3, 13) - -182880419) * -700998753;
                        }
                        continue;
                    }

                    if (var5 == 343346026) {
                        int var54 = Integer.rotateLeft(1225436289 ^ var3, 12) + -592936230;
                        var54 = (int)(-8378944099577435313L ^ var3 ^ -574064804030268767L);
                        var4 = Integer.rotateLeft(var3 ^ 951435965, 10) + 2064985141 - 2064985141;
                        var54 = (Integer.rotateLeft(1524995481 ^ var3, 14) + 103464130) * 1524995481;
                        var54 = (int)(-7469435880741737649L ^ var3 ^ -8486889349320237697L);
                        var4 = Integer.rotateLeft(var3 ^ 225437331, 10);
                        var5 += 2;
                        continue;
                    }

                    int var53 = (Integer.rotateRight(-1319411714 ^ var3, 9) - 2121154301) * -1319411713;
                } else {
                    if (var5 == -669686091) {
                        int var65 = (Integer.rotateLeft(1928205589 ^ var3, 17) - -281924410) * 1928205589;
                        var65 = (int)(-5738506044035503281L ^ var3 ^ -8421587154723353240L);
                        var4 = (int)(Integer.rotateLeft(var3 ^ 331544028, 10) ^ -4590371583823367217L ^ -4590371583823367217L);
                        var65 = (Integer.rotateRight(266106546 ^ var3, 4) + -267387191) * 266106547;

                        try {
                            var5--;
                            if ((6642810722305692283L ^ var3 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var4 = Integer.rotateLeft(var3 ^ 225437331, 10);
                        } catch (UnsupportedOperationException var6) {
                            var4 = Integer.rotateLeft(var3 ^ 225437331, 10);
                        }

                        var5 += 5;
                        continue;
                    }

                    if (var5 == -550767195) {
                        int var61 = Integer.rotateLeft(386871244 ^ var3, 5) - -818648849;
                        var4 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var3 ^ -1469227776, 10)));
                        var61 = (Integer.rotateLeft(676420656 ^ var3, 8) + -432551669) * 676420657;
                        var4 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var3 ^ 225437331, 10)));
                        var61 = Integer.rotateLeft(1790130529 ^ var3, 16) + -267283974;
                        var61 = (int)(-6340620378299897009L ^ var3 ^ -3186152587905139246L);
                        var5--;
                        continue;
                    }
                }
            } else {
                if (var5 == -2052312073) {
                    int var74 = Integer.rotateRight(481027691 ^ var3, 6) + 2100201008;
                    var4 = Integer.rotateLeft(var3 ^ 225437331, 10) + -285075740 - -285075740;
                    var5 += 4;
                    continue;
                }

                if (var5 == -1738884142) {
                    int var71 = (Integer.rotateRight(-719982561 ^ var3, 13) - -771378436) * -719982561;
                    var71 = (int)(-7858652694755539297L ^ var3 ^ 1690375363761834033L);
                    var4 = (int)(Integer.rotateLeft(var3 ^ -1008689959, 10) ^ 3944099092469319694L ^ 3944099092469319694L);
                    var71 = (int)(-2194557070297565697L ^ var3 ^ 5080446982847753927L);
                    var4 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var3 ^ 225437331, 10)));
                    var5++;
                    continue;
                }

                if (var5 == -1592874883) {
                    int var69 = (Integer.rotateRight(-1192040902 ^ var3, 10) + 1774682177) * -1192040901;
                    var4 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var3 ^ -1540279315, 10)));
                    var69 = (Integer.rotateRight(943944766 ^ var3, 10) - -729238851) * 943944767;
                    var4 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var3 ^ 225437331, 10)));
                    var5 -= 4;
                    continue;
                }
            }

            int var68 = (Integer.rotateRight(-302778666 ^ var3, 16) - -722959579) * -302778665;
            var4 = Integer.rotateLeft(var3 ^ 225437331, 10) + -1557115676 - -1557115676;
        }
    }

    private void id_6709(class_1309 var1) {
        int var4 = 0;
        int var2 = 1767607732;
        var2 = Integer.rotateLeft(var2 * 1102460017, 5) ^ -1562880654;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 9);
        int var3 = (1936865953 * 54336697 + -1596919418 ^ var2) + 600623747 - 600623747;

        while (true) {
            switch (((var3 ^ var2) - -1596919418) * 725756297) {
                case -2009201854:
                    int var71 = Integer.rotateLeft(1785461064 ^ var2, 16) + -412037389;
                    var3 = (-1233424896 * 54336697 + -1596919418 ^ var2) + -280758983 - -280758983;
                    var71 = Integer.rotateRight(-1658457501 ^ var2, 6) + 200669496;

                    try {
                        if ((-2606120631632424995L ^ var2 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var3 = 1936865953 * 54336697 + -1596919418 ^ var2;
                    } catch (IllegalArgumentException var7) {
                        var3 = (int)(1936865953 * 54336697 + -1596919418 ^ var2 ^ -5627612874804067906L ^ -5627612874804067906L);
                    }

                    var4 -= 2;
                    break;
                case -1929973352:
                    int var66 = Integer.rotateLeft(-1831380315 ^ var2, 5) - -864970442;
                    var66 = (int)(5793305430022482767L ^ var2 ^ 1459310427727531290L);
                    var3 = 2029602996 * 54336697 + -1596919418 ^ var2 ^ 607414035 ^ 607414035;
                    var66 = (Integer.rotateRight(-554312233 ^ var2, 14) - 69434436) * -554312233;
                    var66 = (int)(5645016451689401528L ^ var2 ^ -4869788752125939329L);
                    var3 = -1366407614 * 54336697 + -1596919418 ^ var2 ^ -156824198 ^ -156824198;
                    var66 = (int)(4722897417052107967L ^ var2 ^ -3950852370600481081L);
                    var3 = (1936865953 * 54336697 + -1596919418 ^ var2) + 1532851933 - 1532851933;
                    var4++;
                    break;
                case -1608998946:
                    int var65 = Integer.rotateRight(251877551 ^ var2, 4) - -708486036;

                    try {
                        var4--;
                        if ((-3499913804955655367L ^ var2 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var3 = 1936865953 * 54336697 + -1596919418 ^ var2;
                    } catch (UnsupportedOperationException var6) {
                        var3 = Integer.reverse(Integer.reverse(1936865953 * 54336697 + -1596919418 ^ var2));
                    }

                    var4 += 2;
                    break;
                case -1590734714:
                    int var63 = Integer.rotateRight(1534458574 ^ var2, 14) - 396820013;
                    var3 = (1954446910 * 54336697 + -1596919418 ^ var2) + -1133987787 - -1133987787;
                    var63 = (Integer.rotateRight(965127255 ^ var2, 10) - -72581692) * 965127255;
                    var3 = 1936865953 * 54336697 + -1596919418 ^ var2 ^ 1092363649 ^ 1092363649;
                    break;
                case -1002564344:
                    int var61 = (Integer.rotateLeft(-285030339 ^ var2, 16) - -172761442) * -285030339;
                    var61 = (int)(3292243478462131023L ^ var2 ^ 3562491453709612721L);

                    try {
                        var3 = (int)(1936865953 * 54336697 + -1596919418 ^ var2 ^ -6448096233177724567L ^ -6448096233177724567L);
                    } catch (IllegalArgumentException var9) {
                        var3 = 1936865953 * 54336697 + -1596919418 ^ var2 ^ -466170864 ^ -466170864;
                    }

                    var4 += 2;
                    break;
                case -388092994:
                    int var59 = (Integer.rotateRight(158400283 ^ var2, 4) + 688685952) * 158400283;
                    var3 = -252619220 * 54336697 + -1596919418 ^ var2 ^ 938601422 ^ 938601422;
                    var59 = (Integer.rotateRight(-374931118 ^ var2, 16) + 1335281705) * -374931117;

                    try {
                        if ((1412083173607906017L ^ var2 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var3 = (1936865953 * 54336697 + -1596919418 ^ var2) + 2069872533 - 2069872533;
                    } catch (IllegalArgumentException var8) {
                        var3 = (1936865953 * 54336697 + -1596919418 ^ var2) + 248695577 - 248695577;
                    }

                    var4 += 2;
                    break;
                case -372095778:
                    int var58 = (Integer.rotateLeft(1416938128 ^ var2, 13) + 1048653483) * 1416938129;

                    try {
                        var4--;
                        if ((-2672705042335711603L ^ var2 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var3 = 1936865953 * 54336697 + -1596919418 ^ var2;
                    } catch (NoSuchElementException var10) {
                        var3 = 1936865953 * 54336697 + -1596919418 ^ var2;
                    }
                    break;
                case 191795190:
                    int var56 = (Integer.rotateLeft(-34416552 ^ var2, 18) + -993668637) * -34416551;
                    var3 = 1646079198 * 54336697 + -1596919418 ^ var2;
                    var56 = (Integer.rotateRight(1539590554 ^ var2, 14) + 555911393) * 1539590555;

                    try {
                        var4 += 5;
                        if ((2977525941166213123L ^ var2 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var3 = 1936865953 * 54336697 + -1596919418 ^ var2;
                    } catch (IllegalStateException var5) {
                        var3 = (int)(1936865953 * 54336697 + -1596919418 ^ var2 ^ -7452628241711426636L ^ -7452628241711426636L);
                    }

                    var4 += 4;
                    break;
                case 283829635:
                    int var53 = (Integer.rotateLeft(-514376804 ^ var2, 15) - 1307432735) * -514376803;
                    var3 = -1093066490 * 54336697 + -1596919418 ^ var2 ^ 1171137443 ^ 1171137443;
                    var53 = (Integer.rotateRight(-1177067338 ^ var2, 10) - -2056104635) * -1177067337;
                    var3 = Integer.reverse(Integer.reverse(-2109209951 * 54336697 + -1596919418 ^ var2));
                    var53 = (Integer.rotateRight(-513567269 ^ var2, 15) + 1332528320) * -513567269;
                    var3 = Integer.reverse(Integer.reverse(1936865953 * 54336697 + -1596919418 ^ var2));
                    break;
                case 496517179:
                    int var49 = (Integer.rotateLeft(436992785 ^ var2, 6) + 735118922) * 436992785;
                    var49 = (int)(-2830137242690458801L ^ var2 ^ 6280413828827585699L);
                    var3 = -895802011 * 54336697 + -1596919418 ^ var2;
                    var49 = Integer.rotateRight(-1711337533 ^ var2, 6) + -1438611496;
                    var3 = (int)(1936865953 * 54336697 + -1596919418 ^ var2 ^ 1991403851262968310L ^ 1991403851262968310L);
                    var49 = Integer.rotateRight(1127328047 ^ var2, 11) - 660675564;
                    var4 -= 4;
                    break;
                case 622629923:
                    int var46 = Integer.rotateRight(-1988550170 ^ var2, 4) - -1442268651;
                    var3 = 1936865953 * 54336697 + -1596919418 ^ var2 ^ 1724940372 ^ 1724940372;
                    var46 = Integer.rotateLeft(114175721 ^ var2, 3) + -682275470;
                    var46 = (int)(-4288411096473867441L ^ var2 ^ -227287632722778840L);
                    break;
                case 823242671:
                    int var44 = Integer.rotateLeft(237457965 ^ var2, 4) - -1155493202;
                    var44 = (int)(-3704777972124423345L ^ var2 ^ 382950116785927418L);
                    if (this.id_6686.method_5628() == id_6699(var1)) {
                        try {
                            var4 -= 3;
                            if ((9034389059180927797L ^ var2 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var3 = 2050963706 * 54336697 + -1596919418 ^ var2 ^ 1307412300 ^ 1307412300;
                        } catch (ArithmeticException var12) {
                            var3 = 2050963706 * 54336697 + -1596919418 ^ var2;
                        }

                        var4 -= 5;
                    } else {
                        try {
                            if ((5344865856730773041L ^ var2 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var3 = 1482125891 * 54336697 + -1596919418 ^ var2;
                        } catch (ArithmeticException var11) {
                            var3 = 1482125891 * 54336697 + -1596919418 ^ var2 ^ 1788052706 ^ 1788052706;
                        }

                        var4--;
                    }
                    break;
                case 1231835410:
                    int var41 = (Integer.rotateRight(2051694942 ^ var2, 18) - -748721763) * 2051694943;
                    var3 = Integer.reverse(Integer.reverse(1823611320 * 54336697 + -1596919418 ^ var2));
                    var41 = (Integer.rotateLeft(-954276239 ^ var2, 11) + 555452138) * -954276239;
                    var41 = (int)(408781158106852175L ^ var2 ^ 7919724093190547081L);
                    var3 = 1936865953 * 54336697 + -1596919418 ^ var2;
                    var4--;
                    break;
                case 1237191155:
                    int var38 = Integer.rotateRight(-1918688154 ^ var2, 4) - 723453845;
                    this.id_6685.remove(var1.method_5628());
                    if (this.id_6686 == null) {
                        var38 = (int)(8505334436145764276L ^ var2 ^ -844908677326487101L);
                        var3 = (1482125891 * 54336697 + -1596919418 ^ var2) + 1750649612 - 1750649612;
                        var4 -= 2;
                    } else {
                        var3 = 823242671 * 54336697 + -1596919418 ^ var2;
                        var38 = (Integer.rotateRight(1082545334 ^ var2, 11) - -727588539) * 1082545335;
                        var4 -= 4;
                    }
                    break;
                case 1482125891:
                    int var37 = Integer.rotateRight(1902926126 ^ var2, 17) - -1065587763;
                    return;
                case 1936865953:
                    int var33 = Integer.rotateRight(1610081131 ^ var2, 14) + -1553848016;
                    if (var1 != null) {
                        var33 = (int)(-4385534924779709722L ^ var2 ^ 1946021699282152343L);
                        var3 = (1485825625 * 54336697 + -1596919418 ^ var2) + 2103768895 - 2103768895;
                        var33 = (int)(-5282849776748182252L ^ var2 ^ -1924018993068326770L);
                        var3 = Integer.reverse(Integer.reverse(1237191155 * 54336697 + -1596919418 ^ var2));
                        var4 += 2;
                    } else {
                        var3 = Integer.reverse(Integer.reverse(-1966758667 * 54336697 + -1596919418 ^ var2));
                        var33 = Integer.rotateRight(-150435581 ^ var2, 17) + -295291240;
                        var3 = (1482125891 * 54336697 + -1596919418 ^ var2) + -110439911 - -110439911;
                        var4 -= 2;
                    }
                    break;
                case 2050963706:
                    int var30 = Integer.rotateRight(618647874 ^ var2, 7) + 2071459385;
                    this.id_6686 = null;
                    var30 = (int)(-1289387352546714279L ^ var2 ^ -6385717693389704729L);
                    var3 = 755787787 * 54336697 + -1596919418 ^ var2 ^ -1938054342 ^ -1938054342;
                    var30 = (int)(-532721713018658397L ^ var2 ^ 3866791589764422887L);
                    var3 = (int)(1482125891 * 54336697 + -1596919418 ^ var2 ^ -327034023848921976L ^ -327034023848921976L);
                    var4 += 4;
                    break;
                default:
                    int var10000 = Integer.rotateLeft(2033947693 ^ var2, 18) - -1298886482;
                    var10000 = (int)(-4933348075745514673L ^ var2 ^ -8552191543917094205L);
                    var3 = (int)(1936865953 * 54336697 + -1596919418 ^ var2 ^ -2820451408755858015L ^ -2820451408755858015L);
            }
        }
    }

    private void id_6704(String var1) {
        int var4 = 0;
        int var2 = 779194463;
        var2 = Integer.rotateLeft(var2 * -2101977383, 21) ^ 468491204;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 8);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = Integer.reverse(var2 ^ 1074228640 ^ -2056021820) + 1127612906 - 1127612906;

        while (true) {
            var4 = Integer.reverse(var3) ^ var2 ^ -2056021820;
            if (var4 == 1302076791) {
                int var65 = Integer.rotateRight(419735115 ^ var2, 6) + 200131152;
                mc.execute(() -> this.Cls_134(var1));
                return;
            }

            if (var4 != -1095903079) {
                if (var4 != 1074228640) {
                    switch (var4) {
                        case -2005557317:
                            int var60 = Integer.rotateRight(1551514955 ^ var2, 14) + 925567824;

                            try {
                                var4 += 2;
                                if ((-2063733128858161969L ^ var2 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var3 = Integer.reverse(var2 ^ 1074228640 ^ -2056021820);
                            } catch (IllegalArgumentException var5) {
                                var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ 1074228640 ^ -2056021820)));
                            }
                            break;
                        case -1866362851:
                            int var58 = Integer.rotateLeft(99696364 ^ var2, 3) - -1131135537;
                            var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ -297247566 ^ -2056021820)));
                            var58 = Integer.rotateRight(1677596679 ^ var2, 15) - 539133972;
                            var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ 1074228640 ^ -2056021820)));
                            break;
                        case -1774403863:
                            int var56 = (Integer.rotateLeft(-1810709995 ^ var2, 5) - -224190522) * -1810709995;
                            var56 = (int)(6242108003258264399L ^ var2 ^ 2675282327117562001L);
                            return;
                        case -1191228079:
                            int var54 = (Integer.rotateRight(-2080270889 ^ var2, 3) - 9356356) * -2080270889;
                            var54 = (int)(-4278381906592189965L ^ var2 ^ -5056130017633753967L);
                            var3 = (int)(Integer.reverse(var2 ^ 1074228640 ^ -2056021820) ^ -8990698867886009309L ^ -8990698867886009309L);
                            var4 -= 5;
                            break;
                        case -948760427:
                            int var50 = Integer.rotateLeft(1631993669 ^ var2, 15) - -874559338;
                            var50 = (int)(-6632516405959529649L ^ var2 ^ -2341727657773176264L);
                            var3 = Integer.reverse(var2 ^ -982343619 ^ -2056021820) ^ -483089755 ^ -483089755;
                            var50 = (Integer.rotateLeft(1443188441 ^ var2, 13) + 1862413186) * 1443188441;
                            var50 = (int)(-7730462964832736433L ^ var2 ^ 4375391186449892542L);
                            var3 = Integer.reverse(var2 ^ 1074228640 ^ -2056021820);
                            var4 -= 5;
                            break;
                        case -794842062:
                            int var47 = Integer.rotateLeft(-1489965851 ^ var2, 7) - 1128943350;
                            var47 = (int)(7314482240951741263L ^ var2 ^ 8701098628539311829L);
                            var3 = Integer.reverse(var2 ^ 1223006567 ^ -2056021820);
                            var47 = Integer.rotateLeft(335511116 ^ var2, 5) - 1884154479;
                            var3 = Integer.reverse(var2 ^ 1074228640 ^ -2056021820) ^ 1820209396 ^ 1820209396;
                            break;
                        case 398217366:
                            int var45 = (Integer.rotateRight(932717011 ^ var2, 9) + -1077299256) * 932717011;
                            var3 = Integer.reverse(var2 ^ 1332862024 ^ -2056021820) + -820702434 - -820702434;
                            var45 = (Integer.rotateRight(-1357138466 ^ var2, 8) - 951624989) * -1357138465;
                            var3 = (int)(Integer.reverse(var2 ^ 1074228640 ^ -2056021820) ^ -2019928997804733825L ^ -2019928997804733825L);
                            var4 += 3;
                            break;
                        case 792213050:
                            int var41 = Integer.rotateRight(-387654865 ^ var2, 16) - 940845548;
                            var3 = Integer.reverse(var2 ^ -1015043161 ^ -2056021820) ^ -1099800702 ^ -1099800702;
                            var41 = Integer.rotateRight(1232151751 ^ var2, 12) - -384756908;
                            var3 = Integer.reverse(var2 ^ 1074228640 ^ -2056021820) + 1393083666 - 1393083666;
                            var41 = Integer.rotateLeft(860241125 ^ var2, 9) - 970915574;
                            var41 = (int)(-1012022559172662449L ^ var2 ^ -2828116417529229768L);
                            break;
                        case 1189518137:
                            int var38 = Integer.rotateLeft(481839744 ^ var2, 6) + 2125374651;
                            var3 = Integer.reverse(var2 ^ -1883446125 ^ -2056021820) ^ -660483151 ^ -660483151;
                            var38 = Integer.rotateLeft(-897645532 ^ var2, 12) - -1983963241;
                            var38 = (int)(7151302534008232817L ^ var2 ^ -939240897436619860L);
                            var3 = Integer.reverse(var2 ^ 1074228640 ^ -2056021820) ^ -2117680829 ^ -2117680829;
                            var4 += 2;
                            break;
                        case 1377139471:
                            int var34 = Integer.rotateRight(796771043 ^ var2, 8) + -996656968;
                            var3 = Integer.reverse(var2 ^ -849406051 ^ -2056021820) ^ -928398404 ^ -928398404;
                            var34 = Integer.rotateLeft(-437393811 ^ var2, 15) - -601061778;
                            var34 = (int)(2837065799369550671L ^ var2 ^ 7912968693749506927L);
                            var3 = Integer.reverse(var2 ^ -694159297 ^ -2056021820);
                            var34 = (Integer.rotateRight(2070798547 ^ var2, 18) + -156510008) * 2070798547;
                            var3 = (int)(Integer.reverse(var2 ^ 1074228640 ^ -2056021820) ^ 8917785068100201932L ^ 8917785068100201932L);
                            var4 -= 3;
                            break;
                        case 1472774202:
                            int var32 = (Integer.rotateRight(-495586253 ^ var2, 15) + 1889939816) * -495586253;
                            var3 = (int)(Integer.reverse(var2 ^ 1074228640 ^ -2056021820) ^ -5360023081772319060L ^ -5360023081772319060L);
                            var32 = Integer.rotateRight(447355718 ^ var2, 6) - 1056369845;
                            var4 += 3;
                            break;
                        default:
                            int var10000 = Integer.rotateLeft(890899209 ^ var2, 9) + 1921316178;
                            var10000 = (int)(-601048906828813489L ^ var2 ^ -5253304816868244864L);
                            var3 = Integer.reverse(var2 ^ 1074228640 ^ -2056021820) + 15870705 - 15870705;
                    }
                } else {
                    int var61 = Integer.rotateLeft(-58184632 ^ var2, 18) + -1730479117;
                    if (mc != null) {
                        try {
                            var4 += 5;
                            if ((-7451640173263217041L ^ var2 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ 1302076791 ^ -2056021820)));
                        } catch (ArithmeticException var7) {
                            var3 = Integer.reverse(var2 ^ 1302076791 ^ -2056021820) + -145539103 - -145539103;
                        }

                        var4 -= 3;
                    } else {
                        try {
                            var4 += 2;
                            if ((-1435514693891696079L ^ var2 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var3 = Integer.reverse(var2 ^ -1774403863 ^ -2056021820);
                        } catch (IllegalArgumentException var6) {
                            var3 = Integer.reverse(var2 ^ -1774403863 ^ -2056021820) + -1037907876 - -1037907876;
                        }
                    }
                }
            } else {
                int var62 = (Integer.rotateLeft(-1728351436 ^ var2, 6) - -1966042489) * -1728351435;
                var3 = (int)(Integer.reverse(var2 ^ -2023164908 ^ -2056021820) ^ 2679108587797128251L ^ 2679108587797128251L);
                var62 = (Integer.rotateLeft(1552898233 ^ var2, 14) + 968449442) * 1552898233;
                var62 = (int)(-7044203194673206449L ^ var2 ^ 1186842650271584682L);
                var3 = Integer.reverse(var2 ^ 1074228640 ^ -2056021820) ^ -1021135587 ^ -1021135587;
                var4 -= 2;
            }
        }
    }

    private void Cls_134(String var1) {
        try {
            int var8 = -1520253017;
            var8 = Integer.rotateLeft(var8 * -1819453171, 5) ^ 1218398371;
            var8 = System.identityHashCode(this) ^ var8;
            int var9 = var8 ^ -1136962678;
            if ((var9 ^ var8) != -1136962678) {
                int var10000 = (425301037 ^ var8) - 473391647;
            }

            if (!Cls_834.id_0021()) {
                Cls_834.id_0022();
            }

            class_2960 var2 = class_2960.method_60655("moondlc", "sounds/" + var1);
            Optional var3 = mc.method_1478().method_14486(var2);
            if (var3.isEmpty()) {
                System.err.println("KillSound resource not found: " + var2);
                return;
            }

            byte[] var4;
            try (InputStream var5 = ((class_3298)var3.get()).method_14482()) {
                var4 = var5.readAllBytes();
            }

            float var13 = Math.max(1.0F, this.id_1782.id_0175()) / Float.intBitsToFloat(1020312606 - -100090850);
            new Thread(() -> this.id_1615(var4, var13), "Moondlc-KillSound").start();
        } catch (Exception var12) {
            System.err.println("KillSound load error: " + var12.getMessage());
        }
    }

    private void id_6611(Clip var1, LineEvent var2) {
        int var5 = 0;
        int var3 = -1222514874;
        var3 = Integer.rotateLeft(var3 * 726952365, 15) ^ 536295165;
        var3 = System.identityHashCode(this) ^ var3;
        var3 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var3;
        int var4 = (var3 ^ 1208431761) + -144903470 - -144903470;

        while (true) {
            var5 = var4 ^ var3;
            switch (var5 & 7) {
                case 0:
                    if (var5 == 2000028248) {
                        int var79 = Integer.rotateLeft(1406074253 ^ var3, 13) - 711873358;
                        var79 = (int)(-7963398025050264753L ^ var3 ^ 6489831211500343081L);
                        var4 = (int)(var3 ^ 413206806 ^ -485361216414931842L ^ -485361216414931842L);
                        var79 = (Integer.rotateLeft(1616066864 ^ var3, 15) + -1368290293) * 1616066865;
                        var79 = (int)(3130754723874723161L ^ var3 ^ -6567872886846653644L);
                        var4 = var3 ^ 2132872779 ^ 825350042 ^ 825350042;
                        var79 = (int)(-4378678016227909662L ^ var3 ^ 7090510155198114726L);
                        var4 = (int)(var3 ^ 1208431761 ^ 8646044571407495623L ^ 8646044571407495623L);
                        var5 -= 5;
                        continue;
                    }
                    break;
                case 1:
                    if (var5 == 529893865) {
                        int var73 = (Integer.rotateLeft(-209171175 ^ var3, 17) + -2116094654) * -209171175;
                        var73 = (int)(3547397400934280015L ^ var3 ^ 4267304795393085348L);
                        var1.close();
                        if (this.id_6687 == var1) {
                            var73 = (int)(-3579042372453192776L ^ var3 ^ -6725757682716364424L);
                            var4 = var3 ^ -1273706254;
                        } else {
                            var73 = (int)(-1521734893235275177L ^ var3 ^ -7986464911825274862L);
                            var4 = (var3 ^ 616634204) + 1436881379 - 1436881379;
                            var73 = (int)(8750034245249067816L ^ var3 ^ 5107765419166883597L);
                            var4 = (var3 ^ 1241873749) + -1282567999 - -1282567999;
                        }
                        continue;
                    }

                    if (var5 == 1208431761) {
                        int var68 = Integer.rotateLeft(-306259835 ^ var3, 16) - -830875818;
                        var68 = (int)(3390215152817466191L ^ var3 ^ 1153065653066396617L);
                        if (var2.getType() != javax.sound.sampled.LineEvent.Type.STOP) {
                            var68 = (int)(4786978067017007853L ^ var3 ^ 8868094502481242380L);
                            var4 = Integer.reverse(Integer.reverse(var3 ^ 253350220));
                            var68 = (int)(-8036049668990785256L ^ var3 ^ -7800647547234120411L);
                            var4 = var3 ^ 1241873749;
                            var5 += 3;
                        } else {
                            var4 = (int)(var3 ^ 529893865 ^ 681791255141405349L ^ 681791255141405349L);
                            var68 = (Integer.rotateLeft(-820921672 ^ var3, 12) + 394476419) * -820921671;
                            var5 += 4;
                        }
                        continue;
                    }

                    int var66 = Integer.rotateLeft(-1746453499 ^ var3, 5) - 1767760854;
                    var66 = (int)(6148981636128369487L ^ var3 ^ -2810102019019700358L);
                    break;
                case 2:
                    if (var5 == -361027190) {
                        int var64 = (Integer.rotateRight(1254085015 ^ var3, 12) - 295174276) * 1254085015;
                        var64 = (int)(3858654611827156733L ^ var3 ^ -7014042572563822904L);
                        var4 = var3 ^ 1208431761 ^ -2092946140 ^ -2092946140;
                        var5 += 5;
                        continue;
                    }

                    if (var5 == 421325138) {
                        int var63 = (Integer.rotateRight(1511067003 ^ var3, 14) + -328318688) * 1511067003;

                        try {
                            var5++;
                            var4 = (int)(var3 ^ 1208431761 ^ 6364868808817825326L ^ 6364868808817825326L);
                        } catch (IllegalStateException var9) {
                            var4 = (int)(var3 ^ 1208431761 ^ 7123714307710203992L ^ 7123714307710203992L);
                        }

                        var5 += 2;
                        continue;
                    }

                    if (var5 == 1377144290) {
                        int var62 = Integer.rotateRight(222178118 ^ var3, 4) - -1629168459;

                        try {
                            var5 -= 2;
                            if ((5525050165589886025L ^ var3 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var4 = var3 ^ 1208431761 ^ -1440887036 ^ -1440887036;
                        } catch (UnsupportedOperationException var6) {
                            var4 = (int)(var3 ^ 1208431761 ^ 8611650911607104864L ^ 8611650911607104864L);
                        }

                        var5 -= 5;
                        continue;
                    }

                    if (var5 == -1790890758) {
                        int var60 = (Integer.rotateRight(-1019946758 ^ var3, 11) + -1480333951) * -1019946757;
                        var4 = Integer.reverse(Integer.reverse(var3 ^ 1333684532));
                        var60 = (Integer.rotateRight(-1331197481 ^ var3, 9) - 1755795524) * -1331197481;
                        var4 = (var3 ^ 1208431761) + -1003612211 - -1003612211;
                        var5 -= 2;
                        continue;
                    }

                    if (var5 == 992218570) {
                        int var55 = Integer.rotateLeft(128173704 ^ var3, 3) + -248337997;
                        var4 = (var3 ^ -154991835) + 1813514721 - 1813514721;
                        var55 = (Integer.rotateLeft(-1224549451 ^ var3, 9) - 766917158) * -1224549451;
                        var55 = (int)(8480407325982911311L ^ var3 ^ 1612432815058142897L);
                        var4 = (var3 ^ -1960963229) + 1809562713 - 1809562713;
                        var55 = Integer.rotateLeft(-1160133183 ^ var3, 10) + -1531145830;
                        var55 = (int)(8677147837803588431L ^ var3 ^ 3064843694885133575L);
                        var4 = (var3 ^ 1208431761) + -2137205064 - -2137205064;
                        var5 -= 3;
                        continue;
                    }

                    if (var5 == -1282388270) {
                        int var52 = (Integer.rotateRight(60251442 ^ var3, 3) + 1941039177) * 60251443;
                        var52 = (int)(5769609341388553056L ^ var3 ^ 8588893118498541042L);
                        var4 = (var3 ^ -429749946) + -2135192943 - -2135192943;
                        var52 = (int)(9042755459241233266L ^ var3 ^ 6425292152062039853L);
                        var4 = (int)(var3 ^ 1208431761 ^ 1390140539633865368L ^ 1390140539633865368L);
                        continue;
                    }

                    if (var5 == -1273706254) {
                        int var50 = (Integer.rotateLeft(385219960 ^ var3, 5) + -869838653) * 385219961;
                        this.id_6687 = null;
                        var50 = (int)(3248462804885297730L ^ var3 ^ 5340057703742175224L);
                        var4 = (int)(var3 ^ 1241873749 ^ 5854734589214764232L ^ 5854734589214764232L);
                        var5 += 3;
                        continue;
                    }
                case 3:
                default:
                    break;
                case 4:
                    if (var5 == 26383180) {
                        int var47 = Integer.rotateLeft(1524982792 ^ var3, 14) + 103070771;
                        var4 = var3 ^ -1522248613 ^ 1652758527 ^ 1652758527;
                        var47 = Integer.rotateLeft(1240430025 ^ var3, 12) + -128130414;
                        var47 = (int)(-8404319487916709041L ^ var3 ^ 5375190303726156650L);

                        try {
                            var5 -= 4;
                            if ((1567159098259800997L ^ var3 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var4 = (var3 ^ 1208431761) + 1474432416 - 1474432416;
                        } catch (IllegalStateException var8) {
                            var4 = Integer.reverse(Integer.reverse(var3 ^ 1208431761));
                        }

                        var5 -= 3;
                        continue;
                    }
                    break;
                case 5:
                    if (var5 == 1241873749) {
                        int var46 = Integer.rotateRight(-117812725 ^ var3, 18) + 716017296;
                        return;
                    }
                    break;
                case 6:
                    if (var5 == -81240866) {
                        int var43 = (Integer.rotateLeft(-279375344 ^ var3, 16) + 2543403) * -279375343;
                        var4 = Integer.reverse(Integer.reverse(var3 ^ 366130042));
                        var43 = (Integer.rotateLeft(-65863047 ^ var3, 18) + -1968509982) * -65863047;
                        var43 = (int)(4513077710327966543L ^ var3 ^ -6487291114767658862L);

                        try {
                            if ((5667873314003091129L ^ var3 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var4 = var3 ^ 1208431761;
                        } catch (IllegalArgumentException var7) {
                            var4 = (var3 ^ 1208431761) + -14866402 - -14866402;
                        }

                        var5 -= 5;
                        continue;
                    }

                    if (var5 == -156601706) {
                        int var41 = (Integer.rotateRight(-759862477 ^ var3, 13) + -2007655832) * -759862477;
                        var4 = Integer.reverse(Integer.reverse(var3 ^ 1425358550));
                        var41 = (Integer.rotateLeft(-1337046220 ^ var3, 9) - 1574484615) * -1337046219;

                        try {
                            if ((-1084638990661071927L ^ var3 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var4 = var3 ^ 1208431761;
                        } catch (NoSuchElementException var10) {
                            var4 = (int)(var3 ^ 1208431761 ^ -4298103844934670479L ^ -4298103844934670479L);
                        }

                        var5++;
                        continue;
                    }

                    int var40 = (Integer.rotateRight(9895059 ^ var3, 3) + 379991304) * 9895059;
                    break;
                case 7:
                    if (var5 == 1309599967) {
                        int var10000 = (Integer.rotateRight(-724455054 ^ var3, 13) + -910025719) * -724455053;
                        var10000 = (int)(5278729220327004990L ^ var3 ^ 6770276461742604114L);
                        var4 = var3 ^ 1208431761;
                        var5 += 5;
                        continue;
                    }
            }

            int var78 = Integer.rotateRight(-1563434769 ^ var3, 7) - -1148593108;
            var4 = Integer.reverse(Integer.reverse(var3 ^ 1208431761));
        }
    }

    private void id_6698() {
        int var3 = 0;
        int var1 = -115938764;
        var1 = Integer.rotateLeft(var1 * -104427557, 24) ^ 1472287202;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 18);
        int var2 = Integer.rotateLeft(var1 ^ 1694991075, 9) + -1545078719 - -1545078719;

        while (true) {
            var3 = Integer.rotateRight(var2, 9) ^ var1;
            if (var3 > -448884574) {
                if (var3 > 555441085) {
                    if (var3 > 1450795637) {
                        if (var3 == 1601345966) {
                            int var48 = Integer.rotateLeft(-1194579488 ^ var1, 10) + 1695986011;
                            Cls_834.id_0022();
                            throw null;
                        }

                        if (var3 == 1694991075) {
                            int var43 = Integer.rotateRight(-1570663989 ^ var1, 7) + -1372698928;
                            if (Cls_834.id_0021()) {
                                var43 = (int)(8956872629324889918L ^ var1 ^ -7703937009020349109L);
                                var2 = Integer.rotateLeft(var1 ^ -1908821292, 9) + 806435272 - 806435272;
                                var43 = (int)(-5439968515531740946L ^ var1 ^ 5736152592325199059L);
                                var2 = Integer.rotateLeft(var1 ^ -1293165938, 9) ^ 365311213 ^ 365311213;
                                var3 -= 4;
                            } else {
                                var43 = (int)(-2418819547459388591L ^ var1 ^ -4778583770103803636L);
                                var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ 2054917753, 9)));
                                var43 = (int)(-8655707783867507308L ^ var1 ^ -9065181660054642160L);
                                var2 = (int)(Integer.rotateLeft(var1 ^ 1601345966, 9) ^ 4141364885888281809L ^ 4141364885888281809L);
                                var3 -= 5;
                            }
                            continue;
                        }

                        int var10000 = (Integer.rotateRight(-972641570 ^ var1, 11) - -13873123) * -972641569;
                        if (var3 == 1827081593) {
                            var10000 = (Integer.rotateRight(112786975 ^ var1, 3) - -725326596) * 112786975;
                            this.id_6687.close();
                            this.id_6687 = null;
                            var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ -793699109, 9)));
                            var10000 = (Integer.rotateLeft(1931135953 ^ var1, 17) + -191083126) * 1931135953;
                            var10000 = (int)(-5645150067953964209L ^ var1 ^ 3938542022594973313L);
                            var2 = Integer.rotateLeft(var1 ^ -1989145722, 9) ^ -941405626 ^ -941405626;
                            var3 -= 4;
                            continue;
                        }
                    } else {
                        if (var3 == 1057027328) {
                            int var51 = Integer.rotateRight(-256001046 ^ var1, 17) + 727146641;
                            this.id_6687.close();
                            this.id_6687 = null;

                            try {
                                var3 += 4;
                                if ((2154419863839714725L ^ var1 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ -1989145722, 9)));
                            } catch (IllegalStateException var5) {
                                var2 = (int)(Integer.rotateLeft(var1 ^ -1989145722, 9) ^ -3616816645668127053L ^ -3616816645668127053L);
                            }

                            var3 -= 2;
                            continue;
                        }

                        if (var3 == 1450795637) {
                            int var49 = Integer.rotateLeft(-687486163 ^ var1, 13) - 236009902;
                            var49 = (int)(1564830515596684111L ^ var1 ^ 3985829818682410687L);
                            var2 = Integer.rotateLeft(var1 ^ 1694991075, 9) + -652463348 - -652463348;
                            var3 -= 4;
                            continue;
                        }
                    }
                } else if (var3 > 103256348) {
                    if (var3 == 136522292) {
                        int var59 = (Integer.rotateLeft(2107023540 ^ var1, 18) - 966464775) * 2107023541;
                        var2 = (int)(Integer.rotateLeft(var1 ^ 1694991075, 9) ^ -2440385346486959556L ^ -2440385346486959556L);
                        var59 = (Integer.rotateRight(-811880389 ^ var1, 12) + 674756192) * -811880389;
                        var3 -= 2;
                        continue;
                    }

                    if (var3 == 226127923) {
                        int var55 = (Integer.rotateLeft(-129324527 ^ var1, 18) + 359151434) * -129324527;
                        var55 = (int)(4249150836117400399L ^ var1 ^ -781230386889238495L);
                        var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ -1300144392, 9)));
                        var55 = (Integer.rotateRight(-1459876906 ^ var1, 8) - 2061700645) * -1459876905;
                        var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ -1552935119, 9)));
                        var55 = Integer.rotateRight(-1259262650 ^ var1, 9) - -309192011;
                        var2 = (int)(Integer.rotateLeft(var1 ^ 1694991075, 9) ^ -1185338509260143161L ^ -1185338509260143161L);
                        continue;
                    }

                    int var52 = Integer.rotateLeft(1189660356 ^ var1, 11) - -1701990153;
                    if (var3 == 555441085) {
                        var52 = Integer.rotateRight(881861422 ^ var1, 9) - 1641144781;
                        this.id_6687.stop();
                        var2 = Integer.rotateLeft(var1 ^ 1521945914, 9) ^ 782182387 ^ 782182387;
                        var52 = (Integer.rotateRight(1539792023 ^ var1, 14) - 562156932) * 1539792023;
                        var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ 1827081593, 9)));
                        var3--;
                        continue;
                    }
                } else {
                    if (var3 == -445299476) {
                        int var63 = Integer.rotateRight(-851967538 ^ var1, 12) - -567945427;
                        var2 = Integer.rotateLeft(var1 ^ 1694991075, 9) ^ -1351814813 ^ -1351814813;
                        var3 += 5;
                        continue;
                    }

                    if (var3 == 103256348) {
                        int var61 = (Integer.rotateRight(445840215 ^ var1, 6) - 1009389252) * 445840215;
                        var2 = Integer.rotateLeft(var1 ^ 1555538162, 9) ^ 2118489280 ^ 2118489280;
                        var61 = Integer.rotateRight(-1080739033 ^ var1, 10) - 930072820;
                        var2 = Integer.rotateLeft(var1 ^ 1694991075, 9) + 492913471 - 492913471;
                        var3 -= 4;
                        continue;
                    }
                }
            } else if (var3 > -1320409302) {
                if (var3 > -1060534988) {
                    if (var3 == -754319326) {
                        int var70 = (Integer.rotateLeft(817368792 ^ var1, 9) + -358126749) * 817368793;
                        var2 = Integer.rotateLeft(var1 ^ 1694991075, 9);
                        var70 = (Integer.rotateRight(1631597563 ^ var1, 15) + -886838624) * 1631597563;
                        continue;
                    }

                    if (var3 == -551967280) {
                        int var67 = Integer.rotateLeft(1043152416 ^ var1, 10) + -1948768997;
                        if (!this.id_6687.isRunning()) {
                            var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ 1057027328, 9)));
                            var3--;
                        } else {
                            var67 = (int)(-2394872030340541275L ^ var1 ^ -7757548614877179818L);
                            var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ 587380433, 9)));
                            var67 = (int)(6880927836435308193L ^ var1 ^ 1414942917757571882L);
                            var2 = Integer.rotateLeft(var1 ^ 555441085, 9);
                            var3 -= 4;
                        }
                        continue;
                    }

                    int var64 = Integer.rotateRight(-1787209974 ^ var1, 5) + 504310129;
                    if (var3 == -448884574) {
                        var64 = Integer.rotateRight(234348646 ^ var1, 4) - -1251882091;
                        var2 = (int)(Integer.rotateLeft(var1 ^ 449107167, 9) ^ 6344850560357888233L ^ 6344850560357888233L);
                        var64 = Integer.rotateRight(-338826897 ^ var1, 16) - -1840454740;
                        var2 = (int)(Integer.rotateLeft(var1 ^ 1694991075, 9) ^ -4515430737416723174L ^ -4515430737416723174L);
                        var3 -= 4;
                        continue;
                    }
                } else {
                    if (var3 == -1293165938) {
                        int var73 = Integer.rotateLeft(850045445 ^ var1, 9) - 654849494;
                        var73 = (int)(-1146161465932846257L ^ var1 ^ -792489385957765663L);
                        if (this.id_6687 != null) {
                            try {
                                var3--;
                                var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ -551967280, 9)));
                            } catch (ArithmeticException var6) {
                                var2 = Integer.rotateLeft(var1 ^ -551967280, 9) ^ 609464340 ^ 609464340;
                            }
                        } else {
                            var73 = (int)(-7650130227419546425L ^ var1 ^ 8313353438509958779L);
                            var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ 527502008, 9)));
                            var73 = (int)(5258076929646446867L ^ var1 ^ 2253803340381109281L);
                            var2 = Integer.rotateLeft(var1 ^ -1989145722, 9);
                            var3 -= 2;
                        }
                        continue;
                    }

                    if (var3 == -1060534988) {
                        int var72 = (Integer.rotateRight(1973305043 ^ var1, 17) + 1116158664) * 1973305043;
                        var2 = Integer.rotateLeft(var1 ^ 1694991075, 9) ^ -1884767697 ^ -1884767697;
                        var3 -= 3;
                        continue;
                    }
                }
            } else if (var3 > -1965510801) {
                if (var3 == -1714228955) {
                    int var84 = Integer.rotateRight(-538677265 ^ var1, 14) - 554118444;
                    var84 = (int)(-2353621399190266967L ^ var1 ^ 9146150796045587325L);
                    var2 = Integer.rotateLeft(var1 ^ 858458380, 9);
                    var84 = (int)(4290396530941690911L ^ var1 ^ -1971622252321842492L);
                    var2 = Integer.rotateLeft(var1 ^ 1694991075, 9);
                    var3 -= 3;
                    continue;
                }

                if (var3 == -1682142922) {
                    int var83 = (Integer.rotateLeft(-1937217668 ^ var1, 4) - 149038911) * -1937217667;

                    try {
                        var3 += 2;
                        if ((3457460613524762785L ^ var1 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ 1694991075, 9)));
                    } catch (UnsupportedOperationException var4) {
                        var2 = Integer.rotateLeft(var1 ^ 1694991075, 9);
                    }

                    var3 += 4;
                    continue;
                }

                int var77 = Integer.rotateRight(167613222 ^ var1, 4) - 974287061;
                if (var3 == -1320409302) {
                    var77 = Integer.rotateLeft(-83619731 ^ var1, 18) - 1776000110;
                    var77 = (int)(4158720557398158159L ^ var1 ^ -9092623499201487172L);
                    var2 = (int)(Integer.rotateLeft(var1 ^ 112243741, 9) ^ -159280070671704884L ^ -159280070671704884L);
                    var77 = (Integer.rotateLeft(257365853 ^ var1, 4) - -538348674) * 257365853;
                    var77 = (int)(-3610275703631320241L ^ var1 ^ -8092824381925345766L);
                    var2 = (int)(Integer.rotateLeft(var1 ^ 1694991075, 9) ^ -3478869159654343002L ^ -3478869159654343002L);
                    var77 = (Integer.rotateRight(-842279201 ^ var1, 12) - -267606980) * -842279201;
                    continue;
                }
            } else {
                if (var3 == -1989145722) {
                    int var90 = (Integer.rotateLeft(913994265 ^ var1, 9) + -1657704382) * 913994265;
                    var90 = (int)(-808154085267805361L ^ var1 ^ 4987880735772263488L);
                    return;
                }

                if (var3 == -1965510801) {
                    int var88 = (Integer.rotateLeft(-1648798372 ^ var1, 6) - 500102495) * -1648798371;
                    var2 = (int)(Integer.rotateLeft(var1 ^ 2038743974, 9) ^ 7430266517126023164L ^ 7430266517126023164L);
                    var88 = (Integer.rotateRight(-371776398 ^ var1, 16) + 1433078025) * -371776397;
                    var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ 1694991075, 9)));
                    continue;
                }
            }

            int var87 = (Integer.rotateLeft(1105512860 ^ var1, 11) - -15595233) * 1105512861;
            var2 = Integer.rotateLeft(var1 ^ 1694991075, 9) ^ 555842186 ^ 555842186;
        }
    }
}
