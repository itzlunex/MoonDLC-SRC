package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.class_1297;
import net.minecraft.class_1671;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_243;
import net.minecraft.class_332;
import org.joml.Vector2f;

@ModuleInfo(name = "Firework ESP", category = ModuleCategory.Cls_213, desc = "Shows indicators where fireworks were launched")
public class FireworkESPModule extends ModuleBase {
    private static FireworkESPModule id_5085;
    private static final int id_1182 = 15;
    private static final String id_0265 = "Firework";
    private static final float id_5086 = 12.0F;
    private static final float id_5087 = 4.0F;
    private static final float NoDesyncModule = 1.7F;
    private static final float id_2149 = 6.0F;
    private static final float id_1877 = 0.55F;
    private static final float id_5088 = 8.8F;
    private static final float id_5089 = 2.5F;
    private static final float Cls_511 = 7.1F;
    private static final float id_5090 = 2.1F;
    private final Cls_366 id_1708 = new Cls_366(this, "Fade Time (ms)")
        .id_0154(Float.intBitsToFloat(-1622531004 + -1531978820))
        .id_0155(Float.intBitsToFloat(305508989 - -862358915))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(425574364 ^ -1990344871, 23)))
        .id_0157(Float.intBitsToFloat(1198660862 - 46341374));
    private final Map<Integer, Cls_558> id_3098 = new ConcurrentHashMap<>();
    private final Cls_255<Cls_657> id_5091 = this::Cls_023;
    private final Cls_255<Cls_021> id_5092 = this::id_5093;
    private static final int id_0007 = -560385190;
    private static final int id_5094 = -348033659;
    private static final int TridentBoostModule = 1444330521;
    private static final int id_5095 = -1280903483;
    private static final int kc06v0ahjy6zl = -1052127146;
    private static final int lp3zfibxxn = -388015590;

    public FireworkESPModule() {
        id_5085 = this;
    }



    @Override
    public void nt() {
        int var1 = 2084032430;
        var1 = Integer.rotateLeft(var1 * 1238197179, 14) ^ 2133284928;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 294698844;
        if ((var2 ^ var1) != 294698844) {
            int var10000 = (1839689970 ^ var1) - -1451679073;
        }

        this.id_3098.clear();
    }

    @Override
    public void nc() {
        int var1 = id_5096.id_3161(-1288789570);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 8);
        int var2 = var1 ^ -459328749;
        if ((var2 ^ var1) != -459328749) {
            int var10000 = Integer.rotateLeft(1471255213 ^ var1, 13) - -1562484178;
            var10000 = (int)(-7709251547286934705L ^ var1 ^ -8912479514106755113L);
        }

        this.id_3098.clear();
    }

    private static int id_0319(Color var0) {
        int var1 = id_5096.id_3161(2050626355);
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 27);
        int var2 = var1 ^ 1510076074;
        if ((var2 ^ var1) != 1510076074) {
            int var10000 = (Integer.rotateLeft(540802457 ^ var1, 7) + -341748542) * 540802457;
            var10000 = (int)(-2123073784820470961L ^ var1 ^ 6501090210568759491L);
        }

        return var0.getRed();
    }

    private static CallSite id_5097(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 422564136;
            var15 = Integer.rotateLeft(var15 * -563892123, 3) ^ -1619316454;
            var15 = Integer.rotateRight((var3 != null ? System.identityHashCode(var3) : 0) ^ var15, 9);
            var15 = (var6 != null ? System.identityHashCode(var6) : 0) ^ var15;
            int var16 = var15 ^ -518691887;
            if ((var16 ^ var15) != -518691887) {
                int var10000 = (-130370823 ^ var15) + -1450937960;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ TridentBoostModule ^ var1.hashCode() ^ var5 + id_5095 ^ var8 * 773170989 ^ TridentBoostModule, 10) ^ id_5095);
            }

            String[] var9 = Cls_503(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private void CrossHairModule(class_332 var1, class_1799 var2, float var3, float var4, float var5, float var6) {
        var1.method_51448().method_22903();
        var1.method_51448().method_46416(var3, var4, 0.0F);
        var1.method_51448().method_22905(var5, var5, 1.0F);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, Math.max(0.0F, Math.min(1.0F, var6)));

        try {
            var1.method_51427(var2, 0, 0);
        } catch (Exception var8) {
        }

        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.disableBlend();
        var1.method_51448().method_22909();
    }

    private int Cls_246(float var1, int var2) {
        int var3 = -1714000602;
        var3 = Integer.rotateLeft(var3 * 1682266949, 18) ^ 1046831036;
        var3 = Float.floatToIntBits(var1) ^ var3;
        var3 = var2 ^ var3;
        int var4 = var3 ^ 438910798;
        if ((var4 ^ var3) != 438910798) {
            int var10000 = (-2080419224 ^ var3) - -1377434145;
        }

        return Math.max(0, Math.min(var2, Math.round(var2 * var1)));
    }

    private static String[] gm1qf0fpedvtv(String var0) {
        return var0.split("\u0004\u001a", -1);
    }

    private void Cls_023(Cls_657 var1) {
        int var4 = 0;
        int var2 = -156012913;
        var2 = Integer.rotateLeft(var2 * -2074240325, 15) ^ -1077237142;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = (var2 ^ -1486662022) + 310815262 - 310815262;

        while (true) {
            switch (var3 ^ var2) {
                case -2073586832:
                    int var58 = Integer.rotateLeft(388113576 ^ var2, 5) + -780136557;
                    var58 = (int)(2173991427617870558L ^ var2 ^ -2436997826943938170L);
                    var3 = (int)(var2 ^ -1486662022 ^ -3495579243463785391L ^ -3495579243463785391L);
                    var4 += 2;
                    break;
                case -1916616178:
                    int var56 = Integer.rotateRight(-1140290966 ^ var2, 10) + -916037103;
                    var3 = var2 ^ 1191686010;
                    var56 = (Integer.rotateLeft(-202554704 ^ var2, 17) + -1910984053) * -202554703;
                    var3 = (var2 ^ -1486662022) + -1517883631 - -1517883631;
                    break;
                case -1573802548:
                    int var51 = (Integer.rotateLeft(-326414223 ^ var2, 16) + -1455661846) * -326414223;
                    var51 = (int)(3330973002456427343L ^ var2 ^ 137503937094349218L);
                    var3 = Integer.reverse(Integer.reverse(var2 ^ 1097618608));
                    var51 = Integer.rotateLeft(-1855606963 ^ var2, 5) - -1615996530;
                    var51 = (int)(6041299006357039951L ^ var2 ^ -31381048932103553L);
                    var3 = Integer.reverse(Integer.reverse(var2 ^ -1556170698));
                    var51 = (Integer.rotateRight(974538523 ^ var2, 10) + 219167616) * 974538523;
                    var3 = (int)(var2 ^ -1486662022 ^ -6768110746964519998L ^ -6768110746964519998L);
                    var4++;
                    break;
                case -1486662022:
                    int var47 = Integer.rotateRight(1423569795 ^ var2, 13) + 1254235160;
                    if (mc.field_1724 == null) {
                        var3 = var2 ^ -591326926;
                        var47 = Integer.rotateLeft(392165901 ^ var2, 5) - -654514482;
                        var47 = (int)(-3031674408347047089L ^ var2 ^ 6129543241310668299L);
                    } else {
                        var47 = (int)(7630165724684587014L ^ var2 ^ 7775876991293292054L);
                        var3 = (var2 ^ -1088574596) + 769450364 - 769450364;
                        var4 -= 4;
                    }
                    break;
                case -1174644043:
                    int var45 = Integer.rotateRight(1380104010 ^ var2, 13) + -93204175;
                    var3 = (var2 ^ -1648359053) + -1422421654 - -1422421654;
                    var45 = (Integer.rotateRight(1203971638 ^ var2, 11) - -1258340411) * 1203971639;
                    var3 = var2 ^ -1486662022 ^ 1444742311 ^ 1444742311;
                    break;
                case -1088574596:
                    int var42 = Integer.rotateLeft(-69124248 ^ var2, 18) + -2069607213;
                    if (mc.field_1687 == null) {
                        try {
                            if ((1659389289021035585L ^ var2 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var3 = var2 ^ -591326926;
                        } catch (IllegalStateException var9) {
                            var3 = Integer.reverse(Integer.reverse(var2 ^ -591326926));
                        }
                    } else {
                        var42 = (int)(-1488163550017406484L ^ var2 ^ 807656975834708832L);
                        var3 = var2 ^ -279380663 ^ -1754301936 ^ -1754301936;
                        var42 = (int)(5734848798968084732L ^ var2 ^ 8089294585477411581L);
                        var3 = Integer.reverse(Integer.reverse(var2 ^ 375632135));
                        var4 -= 5;
                    }
                    break;
                case -971187610:
                    int var40 = Integer.rotateRight(-1056426037 ^ var2, 11) + 1683775696;
                    var3 = var2 ^ -81038676 ^ -891406481 ^ -891406481;
                    var40 = Integer.rotateLeft(1486288904 ^ var2, 14) + -1096439757;

                    try {
                        var4 += 5;
                        if ((-3768120842176356205L ^ var2 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var3 = (int)(var2 ^ -1486662022 ^ -1364567396852287204L ^ -1364567396852287204L);
                    } catch (NoSuchElementException var6) {
                        var3 = (var2 ^ -1486662022) + -156571113 - -156571113;
                    }
                    break;
                case -718427125:
                    int var38 = Integer.rotateLeft(-1197312180 ^ var2, 10) - 1611272559;
                    var3 = (int)(var2 ^ -1362700416 ^ 8642075724383850484L ^ 8642075724383850484L);
                    var38 = (Integer.rotateRight(-870812673 ^ var2, 12) - -1152144612) * -870812673;

                    try {
                        var4--;
                        if ((5661661446011169605L ^ var2 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var3 = (var2 ^ -1486662022) + -1938175378 - -1938175378;
                    } catch (NoSuchElementException var7) {
                        var3 = (var2 ^ -1486662022) + 1193330835 - 1193330835;
                    }

                    var4 += 5;
                    break;
                case -600580791:
                    int var35 = (Integer.rotateLeft(1217259581 ^ var2, 12) - -846414178) * 1217259581;
                    var35 = (int)(-8484986206460515505L ^ var2 ^ 8174177472136919471L);
                    var3 = (int)(var2 ^ 1958093549 ^ -7239224984591379335L ^ -7239224984591379335L);
                    var35 = Integer.rotateRight(-1302683865 ^ var2, 9) - -1655249676;
                    var3 = Integer.reverse(Integer.reverse(var2 ^ -1486662022));
                    var4 += 2;
                    break;
                case -591326926:
                    int var34 = Integer.rotateRight(-784562773 ^ var2, 13) + 1521602288;
                    return;
                case 375632135:
                    int var33 = (Integer.rotateRight(-1265089509 ^ var2, 9) + -489824640) * -1265089509;
                    this.id_3871();
                    return;
                case 723897572:
                    int var29 = (Integer.rotateLeft(706177301 ^ var2, 8) - 489904326) * 706177301;
                    var29 = (int)(-1682719910472127665L ^ var2 ^ 8295774662075907226L);
                    var3 = var2 ^ -1086596298 ^ -922315795 ^ -922315795;
                    var29 = Integer.rotateLeft(1980509677 ^ var2, 17) - 1339502318;
                    var29 = (int)(-5422751971262796977L ^ var2 ^ -373654620612279124L);
                    var3 = Integer.reverse(Integer.reverse(var2 ^ -1486662022));
                    var4 += 5;
                    break;
                case 787586515:
                    int var27 = Integer.rotateLeft(194875789 ^ var2, 4) - 1819426638;
                    var27 = (int)(-3949868322365576369L ^ var2 ^ -9074609100692111473L);

                    try {
                        var4 += 5;
                        if ((4613092263948379711L ^ var2 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var3 = (var2 ^ -1486662022) + 1669970633 - 1669970633;
                    } catch (IllegalStateException var5) {
                        var3 = Integer.reverse(Integer.reverse(var2 ^ -1486662022));
                    }

                    var4 -= 3;
                    break;
                case 1161497381:
                    int var26 = (Integer.rotateLeft(-1688468872 ^ var2, 6) + -729683005) * -1688468871;

                    try {
                        var4 -= 3;
                        if ((7039877577386932851L ^ var2 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var3 = Integer.reverse(Integer.reverse(var2 ^ -1486662022));
                    } catch (ArithmeticException var8) {
                        var3 = Integer.reverse(Integer.reverse(var2 ^ -1486662022));
                    }

                    var4 -= 2;
                    break;
                case 1991000395:
                    int var23 = Integer.rotateRight(-59489585 ^ var2, 18) - -1770932660;
                    var23 = (int)(4708493547218420136L ^ var2 ^ 2787366341843562366L);
                    var3 = (var2 ^ -500340482) + 884386173 - 884386173;
                    var23 = (int)(7147257228763218788L ^ var2 ^ -6027767661865243727L);
                    var3 = (int)(var2 ^ -1486662022 ^ -8027368160922172779L ^ -8027368160922172779L);
                    break;
                default:
                    int var10000 = (Integer.rotateLeft(11917137 ^ var2, 3) + 442675722) * 11917137;
                    var10000 = (int)(-4465467000082863281L ^ var2 ^ 1128295855115741663L);
                    var3 = var2 ^ -1486662022;
            }
        }
    }

    private static CallSite vmtxd2dkn6(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ kc06v0ahjy6zl ^ var1.hashCode() ^ var5 + lp3zfibxxn ^ var8 * -1170505373 ^ kc06v0ahjy6zl, 27)
                        ^ lp3zfibxxn
                );
            }

            String[] var9 = gm1qf0fpedvtv(new String(var7));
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

    private void id_5093(Cls_021 var1) {
        try {
            int var2 = 1795829692;
            var2 = Integer.rotateLeft(var2 * -2056088223, 10) ^ -381189541;
            int var3 = var2 ^ 1629928702;
            if ((var3 ^ var2) != 1629928702) {
                int var10000 = (170693442 ^ var2) - 1120012881;
            }

            if ((165 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        if (mc.field_1724 != null && mc.field_1687 != null) {
            this.id_5098(var1.id_0821(), var1.Cls_077());
        }
    }

    private void id_5099(class_332 var1, Cls_558 var2, float var3, float var4, float var5) {
        int var6 = this.Cls_246(var5, 255);
        float var7 = Cls_121.id_1879.id_1795("Firework", 7.1F);
        float var8 = 19.3F + var7;
        float var9 = var3 - var8 / 2.0F;
        float var10 = var4 - 12.0F - 6.0F;
        Color var11 = new Color(0, 0, 0, this.Cls_246(var5, 100));
        Color var12 = this.id_5100(Cls_217.id_1880(), var6);
        Cls_097.id_1970(var1.method_51448(), var9, var10, var8, 12.0F, Cls_691.all(1.7F), Cls_349.id_1261(var11.getRGB()));
        float var13 = var9 + 4.0F;
        float var14 = var10 + 1.5999999F;
        this.CrossHairModule(var1, this.id_5101(var2), var13, var14, 0.55F, var5);
        Cls_121.id_1879.id_1789(var1.method_51448(), "Firework", var13 + 8.8F + 2.5F, var10 + 2.1F, 7.1F, var12, 0.0F);
    }

    private static boolean id_5102(long var0, long var2, Entry<Integer, Cls_558> var4) {
        return var0 - ((Cls_558)var4.getValue()).id_0845 > var2;
    }

    private void id_5098(class_332 var1, float var2) {
        long var3 = System.currentTimeMillis();
        long var5 = (long)this.id_1708.id_1840();
        int var7 = 0;

        for (Entry<Integer, Cls_558> var9 : this.id_3098.entrySet()) {
            if (var7 >= 15) {
                break;
            }

            Cls_558 var10 = (Cls_558)var9.getValue();
            long var11 = var3 - var10.id_0845;
            if (var11 <= var5) {
                Vector2f var13 = Cls_047.id_1063(new class_243(var10.id_4507, var10.Cls_522, var10.id_5103));
                if (var13.x != 3.4028235E38F && var13.y != 3.4028235E38F) {
                    float var14 = 1.0F - (float)var11 / (float)var5;
                    this.id_5099(var1, var10, var13.x, var13.y, var14);
                    var7++;
                }
            }
        }
    }

    private void id_3871() {
        long var1 = System.currentTimeMillis();
        long var3 = (long)this.id_1708.id_1840();
        this.id_3098.entrySet().removeIf(var4 -> id_5102(var1, var3, var4));
        if (this.id_3098.size() < 15) {
            for (class_1297 var6 : mc.field_1687.method_18112()) {
                if (var6 instanceof class_1671 var7 && !this.id_3098.containsKey(var7.method_5628())) {
                    this.id_3098.put(var7.method_5628(), new Cls_558(var7.method_23317(), var7.method_23318(), var7.method_23321(), var1, var7.method_7495()));
                    if (this.id_3098.size() >= 15) {
                        break;
                    }
                }
            }
        }
    }

    private Color id_5100(Color var1, int var2) {
        Color var3 = null;
        int var6 = 0;
        int var4 = -442769773;
        var4 = Integer.rotateLeft(var4 * 1390982755, 5) ^ -1756135412;
        var4 = Integer.rotateLeft(System.identityHashCode(this) ^ var4, 20);
        var4 = Integer.rotateRight(var2 ^ var4, 25);
        int var5 = (int)(795424549 + var4 ^ 5375625379848091999L ^ 5375625379848091999L);

        while (true) {
            switch (var5 - var4) {
                case -2121523867:
                    int var54 = Integer.rotateRight(-260823218 ^ var4, 17) - 577659309;
                    var5 = -688942724 + var4 ^ 1413816992 ^ 1413816992;
                    var54 = Integer.rotateLeft(-655134875 ^ var4, 14) - 1238899830;
                    var54 = (int)(1892005902841867087L ^ var4 ^ 9205501786804820306L);
                    var5 = 795424549 + var4;
                    break;
                case -1831878870:
                    int var51 = Integer.rotateRight(-640340341 ^ var4, 14) + 1697530384;
                    var51 = (int)(416528546747226662L ^ var4 ^ 6950052481991419486L);
                    var5 = (int)(1250365794 + var4 ^ -1834484654263477331L ^ -1834484654263477331L);
                    var51 = (int)(6670151649825113791L ^ var4 ^ -5018409472228780813L);
                    var5 = Integer.reverse(Integer.reverse(795424549 + var4));
                    var6 += 5;
                    break;
                case 91843688:
                    int var49 = Integer.rotateRight(1360771399 ^ var4, 13) - -692515116;
                    var3 = new Color(id_0319(var1), id_5104(var1), id_5105(var1), id_5106(0, id_5107(835975229 - 835974974, var2)));
                    var5 = 1889209639 + var4;
                    var49 = (Integer.rotateRight(986277874 ^ var4, 10) + 583087497) * 986277875;
                    var5 = 1103964826 + var4 + 1413407069 - 1413407069;
                    var6 += 5;
                    break;
                case 279780293:
                    int var46 = Integer.rotateRight(1536982703 ^ var4, 14) - 475068012;
                    var5 = -347490890 + var4 ^ 1277417261 ^ 1277417261;
                    var46 = Integer.rotateRight(1366094882 ^ var4, 13) + -527487143;
                    var46 = (int)(-241215437125002500L ^ var4 ^ -946377050005023585L);
                    var5 = Integer.reverse(Integer.reverse(795424549 + var4));
                    break;
                case 511315836:
                    int var44 = Integer.rotateLeft(-189237212 ^ var4, 17) - -1498141801;
                    var5 = Integer.reverse(Integer.reverse(-1871324222 + var4));
                    var44 = (Integer.rotateRight(-2077450698 ^ var4, 3) - 96782277) * -2077450697;
                    var5 = 795424549 + var4 ^ 335884560 ^ 335884560;
                    break;
                case 581423923:
                    int var43 = Integer.rotateRight(-515789082 ^ var4, 15) - 1263652117;

                    try {
                        var6 -= 5;
                        var5 = 795424549 + var4 + 724920820 - 724920820;
                    } catch (NoSuchElementException var7) {
                        var5 = Integer.reverse(Integer.reverse(795424549 + var4));
                    }

                    var6 -= 3;
                    break;
                case 795424549:
                    int var42 = (Integer.rotateLeft(474388504 ^ var4, 6) + 1894386211) * 474388505;
                    if (Cls_834.id_0021()) {
                        try {
                            var5 = 91843688 + var4 + -386638191 - -386638191;
                        } catch (NoSuchElementException var11) {
                            var5 = 91843688 + var4 ^ 290246001 ^ 290246001;
                        }

                        var6 += 3;
                    } else {
                        var5 = 1052780339 + var4 ^ 269358344 ^ 269358344;
                        var6++;
                    }
                    break;
                case 809950193:
                    int var40 = (Integer.rotateLeft(350660213 ^ var4, 5) - -1941190810) * 350660213;
                    var40 = (int)(-3002765945550345393L ^ var4 ^ -1305899743478021767L);
                    var5 = 795424549 + var4;
                    break;
                case 1052780339:
                    int var38 = Integer.rotateLeft(-1123064627 ^ var4, 10) - -382020594;
                    var38 = (int)(9204736346224388943L ^ var4 ^ 7534666325050348202L);
                    Cls_834.id_0022();

                    try {
                        var6 += 4;
                        var5 = (int)(91843688 + var4 ^ 4255385489317301562L ^ 4255385489317301562L);
                    } catch (NoSuchElementException var10) {
                        var5 = 91843688 + var4;
                    }

                    var6 -= 4;
                    break;
                case 1085664367:
                    int var36 = Integer.rotateLeft(1141821317 ^ var4, 11) - 1109966934;
                    var36 = (int)(-8738001733435462833L ^ var4 ^ 4467714978810994857L);

                    try {
                        var6 += 5;
                        if ((-1630313202740438655L ^ var4 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var5 = 795424549 + var4 ^ -2116920907 ^ -2116920907;
                    } catch (IllegalArgumentException var8) {
                        var5 = (int)(795424549 + var4 ^ 8483045729733998629L ^ 8483045729733998629L);
                    }

                    var6 -= 2;
                    break;
                case 1103964826:
                    return var3;
                case 1216613085:
                    int var31 = Integer.rotateRight(1142980514 ^ var4, 11) + 1145902041;
                    var5 = -1335656964 + var4 + -1106163905 - -1106163905;
                    var31 = (Integer.rotateLeft(-1014624999 ^ var4, 11) + -1315359422) * -1014624999;
                    var31 = (int)(86873668509297487L ^ var4 ^ -4956067241461698632L);
                    var31 = (int)(-7475188569284670262L ^ var4 ^ 7657027322124606804L);
                    var5 = (int)(-59587206 + var4 ^ 538416624638872096L ^ 538416624638872096L);
                    var31 = (int)(4646570126361590951L ^ var4 ^ 2351538441921572134L);
                    var5 = 795424549 + var4 ^ 1885834640 ^ 1885834640;
                    break;
                case 1862866113:
                    int var29 = (Integer.rotateRight(-1439643946 ^ var4, 8) - -1606044891) * -1439643945;
                    var5 = 795424549 + var4;
                    var29 = (Integer.rotateLeft(651678864 ^ var4, 7) + -1199547221) * 651678865;
                    var6++;
                    break;
                case 1940756162:
                    int var26 = Integer.rotateLeft(532438280 ^ var4, 6) + -601038029;
                    var5 = 1190131882 + var4 ^ -134528797 ^ -134528797;
                    var26 = (Integer.rotateLeft(-2068276688 ^ var4, 3) + 381176587) * -2068276687;
                    var26 = (int)(4377422164718788899L ^ var4 ^ -8504903535033199442L);
                    var5 = Integer.reverse(Integer.reverse(795424549 + var4));
                    var6 -= 4;
                    break;
                case 2029683503:
                    int var24 = Integer.rotateRight(-1621240246 ^ var4, 6) + 1354404401;
                    var5 = Integer.reverse(Integer.reverse(1278857592 + var4));
                    var24 = (Integer.rotateRight(1034010110 ^ var4, 10) - 2062786813) * 1034010111;

                    try {
                        var6--;
                        if ((-4486507221776610613L ^ var4 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var5 = (int)(795424549 + var4 ^ 2658388153058827946L ^ 2658388153058827946L);
                    } catch (NoSuchElementException var9) {
                        var5 = 795424549 + var4 ^ 766218350 ^ 766218350;
                    }

                    var6 += 3;
                    break;
                default:
                    int var10000 = Integer.rotateRight(-1234109021 ^ var4, 9) + 470570488;
                    var5 = (int)(795424549 + var4 ^ -7354044041359996479L ^ -7354044041359996479L);
            }
        }
    }

    private class_1799 id_5101(Cls_558 var1) {
        class_1799 var2 = null;
        int var5 = 0;
        int var3 = 720372155;
        var3 = Integer.rotateLeft(var3 * 484879923, 19) ^ 416629943;
        int var4 = var3 ^ 38484838 ^ 1043673716 ^ 1043673716;

        while (true) {
            var5 = var4 ^ var3;
            if (var5 > 144679343) {
                if (var5 > 1552032808) {
                    if (var5 > 1935486088) {
                        if (var5 == 2039872625) {
                            return var2;
                        }

                        if (var5 == 2055466557) {
                            int var10000 = (Integer.rotateLeft(-1824797987 ^ var3, 5) - -660918274) * -1824797987;
                            var10000 = (int)(5875338102785239887L ^ var3 ^ 3796678634332819139L);
                            var4 = var3 ^ 814157580 ^ -1731378305 ^ -1731378305;
                            var10000 = (Integer.rotateLeft(-78740131 ^ var3, 18) - 1927267710) * -78740131;
                            var10000 = (int)(4178262246278097743L ^ var3 ^ -6075211748863254999L);
                            var4 = Integer.reverse(Integer.reverse(var3 ^ 38484838));
                            var5 += 5;
                            continue;
                        }
                    } else {
                        if (var5 == 1599605405) {
                            int var42 = Integer.rotateRight(861521323 ^ var3, 9) + 1010601712;
                            var4 = var3 ^ -1327018529 ^ 1256201239 ^ 1256201239;
                            var42 = (Integer.rotateRight(-999293990 ^ var3, 11) + -840098143) * -999293989;
                            var4 = var3 ^ 38484838;
                            var42 = (Integer.rotateRight(563304475 ^ var3, 7) + 355814016) * 563304475;
                            continue;
                        }

                        if (var5 == 1935486088) {
                            int var38 = Integer.rotateLeft(221208649 ^ var3, 4) + -1659221998;
                            var38 = (int)(-3486403538235102385L ^ var3 ^ 7032514966598464234L);
                            var2 = var1.id_5108;
                            var4 = Integer.reverse(Integer.reverse(var3 ^ 2039872625));
                            var38 = Integer.rotateLeft(-715502835 ^ var3, 13) - -632506930;
                            var38 = (int)(1722878852458670927L ^ var3 ^ 3967815420172927488L);
                            var5 -= 3;
                            continue;
                        }
                    }
                } else if (var5 > 405562544) {
                    if (var5 == 657632641) {
                        int var48 = Integer.rotateRight(1764439522 ^ var3, 16) + -1063705191;

                        try {
                            if ((-19685712271705051L ^ var3 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var4 = Integer.reverse(Integer.reverse(var3 ^ 38484838));
                        } catch (UnsupportedOperationException var9) {
                            var4 = var3 ^ 38484838;
                        }
                        continue;
                    }

                    if (var5 == 1552032808) {
                        int var46 = Integer.rotateRight(-817071634 ^ var3, 12) - 513827597;
                        var4 = (int)(var3 ^ 199391643 ^ 8307595001487560538L ^ 8307595001487560538L);
                        var46 = (Integer.rotateRight(-888888522 ^ var3, 12) - -1712495931) * -888888521;
                        var4 = Integer.reverse(Integer.reverse(var3 ^ 38484838));
                        continue;
                    }

                    int var45 = Integer.rotateRight(1491653323 ^ var3, 14) + -930142768;
                } else {
                    if (var5 == 195371275) {
                        int var51 = Integer.rotateRight(-1509686329 ^ var3, 7) - 517608532;
                        var4 = (var3 ^ 38484838) + -1993336176 - -1993336176;
                        var5 += 4;
                        continue;
                    }

                    if (var5 == 405562544) {
                        int var49 = Integer.rotateLeft(666188549 ^ var3, 7) - -749746986;
                        var49 = (int)(-1943420645768107185L ^ var3 ^ -2954217207095597090L);
                        var4 = var3 ^ 38484838 ^ -863713652 ^ -863713652;
                        var5 -= 2;
                        continue;
                    }
                }
            } else if (var5 > -476597648) {
                if (var5 > -89662300) {
                    if (var5 == 38484838) {
                        int var56 = (Integer.rotateRight(1424712722 ^ var3, 13) + 1289665897) * 1424712723;
                        if (var1.id_5108 == null) {
                            try {
                                var5 += 3;
                                var4 = (var3 ^ 144679343) + 611355644 - 611355644;
                            } catch (UnsupportedOperationException var11) {
                                var4 = var3 ^ 144679343 ^ -690437602 ^ -690437602;
                            }

                            var5 -= 2;
                        } else {
                            try {
                                var5--;
                                var4 = (var3 ^ -690748953) + 328402524 - 328402524;
                            } catch (ArithmeticException var10) {
                                var4 = (int)(var3 ^ -690748953 ^ -1753717545107181375L ^ -1753717545107181375L);
                            }

                            var5 += 2;
                        }
                        continue;
                    }

                    if (var5 == 144679343) {
                        int var53 = (Integer.rotateRight(655243902 ^ var3, 7) - -1089031043) * 655243903;
                        var2 = new class_1799(class_1802.field_8639);
                        var53 = (int)(-4645532469230164337L ^ var3 ^ 8996759734194852574L);
                        var4 = var3 ^ -354059393;
                        var53 = (int)(-1929564384273974219L ^ var3 ^ 7179912662175475616L);
                        var4 = var3 ^ 2039872625 ^ 869382716 ^ 869382716;
                        var5--;
                        continue;
                    }

                    int var52 = (Integer.rotateLeft(-338451492 ^ var3, 16) - -1828817185) * -338451491;
                } else {
                    if (var5 == -360324126) {
                        int var60 = Integer.rotateLeft(2055926497 ^ var3, 18) + -617543558;
                        var60 = (int)(-5172282071404188849L ^ var3 ^ 4956355538380709281L);
                        var4 = var3 ^ -395920028 ^ -1310665306 ^ -1310665306;
                        var60 = Integer.rotateLeft(126047553 ^ var3, 3) + -314248678;
                        var60 = (int)(-4237329263716144305L ^ var3 ^ 831058279709288370L);
                        var60 = (int)(-183483913313295801L ^ var3 ^ -5060791029307254983L);
                        var4 = var3 ^ 38484838 ^ -1472322119 ^ -1472322119;
                        continue;
                    }

                    if (var5 == -89662300) {
                        int var57 = (Integer.rotateLeft(1220917169 ^ var3, 12) + -733028950) * 1220917169;
                        var57 = (int)(-8469272484492547249L ^ var3 ^ -3573462155859019457L);
                        var4 = var3 ^ 272991797;
                        var57 = (Integer.rotateRight(-1066171594 ^ var3, 11) - 1381663429) * -1066171593;

                        try {
                            var5 -= 3;
                            if ((-1505480125755181853L ^ var3 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var4 = var3 ^ 38484838 ^ 489196630 ^ 489196630;
                        } catch (IllegalStateException var8) {
                            var4 = var3 ^ 38484838 ^ -1473991574 ^ -1473991574;
                        }
                        continue;
                    }
                }
            } else if (var5 > -1365159171) {
                if (var5 == -690748953) {
                    int var69 = Integer.rotateLeft(-627566268 ^ var3, 14) - 2093526647;
                    if (id_5109(var1.id_5108)) {
                        var4 = var3 ^ -683882677;
                        var69 = (Integer.rotateLeft(740465625 ^ var3, 8) + 1552842370) * 740465625;
                        var69 = (int)(-1256445041999287473L ^ var3 ^ -7586169423846149903L);
                        var4 = (var3 ^ 144679343) + 1544742068 - 1544742068;
                    } else {
                        try {
                            if ((-3610878679720914231L ^ var3 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var4 = (var3 ^ 1935486088) + -176928206 - -176928206;
                        } catch (ArithmeticException var12) {
                            var4 = var3 ^ 1935486088;
                        }

                        var5 += 4;
                    }
                    continue;
                }

                if (var5 == -476597648) {
                    int var67 = Integer.rotateLeft(1903181805 ^ var3, 17) - -1057661714;
                    var67 = (int)(-5493668272231093425L ^ var3 ^ -2391267253674259884L);

                    try {
                        var5++;
                        if ((8276707268625086855L ^ var3 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var4 = (int)(var3 ^ 38484838 ^ -9164880504492833922L ^ -9164880504492833922L);
                    } catch (ArithmeticException var6) {
                        var4 = Integer.reverse(Integer.reverse(var3 ^ 38484838));
                    }

                    var5 -= 3;
                    continue;
                }

                int var65 = Integer.rotateLeft(-839315103 ^ var3, 12) + -175719942;
                var65 = (int)(1102184936348379983L ^ var3 ^ -8950760110939327674L);
            } else {
                if (var5 == -1708911500) {
                    int var77 = Integer.rotateRight(409308587 ^ var3, 6) + -123091216;

                    try {
                        var5 += 3;
                        var4 = Integer.reverse(Integer.reverse(var3 ^ 38484838));
                    } catch (NoSuchElementException var7) {
                        var4 = Integer.reverse(Integer.reverse(var3 ^ 38484838));
                    }

                    var5 += 3;
                    continue;
                }

                if (var5 == -1365159171) {
                    int var74 = Integer.rotateLeft(1591441416 ^ var3, 14) + -2131679181;
                    var74 = (int)(-316752120060030974L ^ var3 ^ -6183214400180954396L);
                    var4 = (int)(var3 ^ -220408755 ^ -5920675682661919841L ^ -5920675682661919841L);
                    var74 = (int)(5588992856214892034L ^ var3 ^ -3190552434118019343L);
                    var4 = (int)(var3 ^ 38484838 ^ 662061487898390397L ^ 662061487898390397L);
                    var5 -= 5;
                    continue;
                }

                int var72 = (Integer.rotateLeft(563778936 ^ var3, 7) + 370522307) * 563778937;
            }

            int var73 = (Integer.rotateLeft(-608364804 ^ var3, 14) - -1606195265) * -608364803;
            var4 = var3 ^ 38484838;
        }
    }

    public static FireworkESPModule id_5110() {
        int var0 = -1557062119;
        var0 = Integer.rotateLeft(var0 * -1073813721, 6) ^ 1834056661;
        int var1 = var0 ^ 703791094;
        if ((var1 ^ var0) != 703791094) {
            int var10000 = (-1966874129 ^ var0) - -724159073;
        }

        return id_5085;
    }

    private static int id_5104(Color var0) {
        int var1 = 1036147072;
        var1 = Integer.rotateLeft(var1 * 1503404687, 24) ^ 1786441664;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 20);
        int var2 = var1 ^ 216402351;
        if ((var2 ^ var1) != 216402351) {
            int var10000 = (824463407 ^ var1) + -740594184;
        }

        return var0.getGreen();
    }

    private static int id_5105(Color var0) {
        int var1 = 2082960211;
        var1 = Integer.rotateLeft(var1 * 1557891229, 18) ^ 457031708;
        int var2 = var1 ^ 1524400620;
        if ((var2 ^ var1) != 1524400620) {
            int var10000 = (654045887 ^ var1) - 483646460;
        }

        return var0.getBlue();
    }

    private static int id_5107(int var0, int var1) {
        int var2 = 156165688;
        var2 = Integer.rotateLeft(var2 * 194618787, 11) ^ -1532318942;
        var2 = var0 ^ var2;
        int var3 = var2 ^ -1665326282;
        if ((var3 ^ var2) != -1665326282) {
            int var10000 = (-1779186418 ^ var2) - 1857424479;
        }

        return Math.min(var0, var1);
    }

    private static int id_5106(int var0, int var1) {
        int var2 = 1195485614;
        var2 = Integer.rotateLeft(var2 * 1942128799, 13) ^ -1086732354;
        var2 = var0 ^ var2;
        var2 = var1 ^ var2;
        int var3 = var2 ^ -180812544;
        if ((var3 ^ var2) != -180812544) {
            int var10000 = (-1300714322 ^ var2) + -244301931;
        }

        return Math.max(var0, var1);
    }

    private static String[] Cls_503(String var0) {
        int var5 = 349108841;
        var5 = Integer.rotateLeft(var5 * -883754415, 19) ^ -901240413;
        var5 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 17);
        int var6 = var5 ^ -198873116;
        if ((var6 ^ var5) != -198873116) {
            int var10000 = (-521431667 ^ var5) + 1916226912;
        }

        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static String id_5111(String var0, int var1, int var2, int var3) {
        int var6 = -1106146292;
        var6 = Integer.rotateLeft(var6 * -816504601, 6) ^ 1520105611;
        int var7 = var6 ^ 1025825320;
        if ((var7 ^ var6) != 1025825320) {
            int var10000 = (-2093656540 ^ var6) + 1760501259;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 172324315 ^ var2 ^ var5 * 418186703 ^ id_0007, 26) ^ id_5094);
        }

        return new String(var4);
    }

    private static boolean id_5109(class_1799 var0) {
        int var1 = id_5096.id_3161(944675773);
        int var2 = var1 ^ 1801965613;
        if ((var2 ^ var1) != 1801965613) {
            int var10000 = (Integer.rotateLeft(1395215248 ^ var1, 13) + 375244203) * 1395215249;
        }

        return var0.method_7960();
    }
}
