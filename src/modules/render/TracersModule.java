package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import net.minecraft.class_10142;
import net.minecraft.class_1297;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_293.class_5596;
import net.minecraft.class_4587.class_4665;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.lwjgl.opengl.GL11;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Tracers", category = ModuleCategory.Cls_213, desc = "Draws lines to tracked entities")
public class TracersModule extends ModuleBase {
    private final Cls_214 id_6433 = new Cls_214(this, "Players").id_0305(true);
    private final Cls_214 id_6434 = new Cls_214(this, "Mobs").id_0305(false);
    private final Cls_214 id_5339 = new Cls_214(this, "Show Friends").id_0305(true);
    private final Cls_366 id_6435 = new Cls_366(this, "Max Dist".concat("ance"))
        .id_0154(Float.intBitsToFloat(1383588901 + -293069861))
        .id_0155(Float.intBitsToFloat(1405061318 - 272599238))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(-742933982 ^ -743990750, 10)))
        .id_0157(Float.intBitsToFloat(-1460957722 ^ -362050074));
    private final Cls_366 id_6436 = new Cls_366(this, "Line Width")
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(1161720474 ^ 100561562))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(865931156 ^ 11418467, 22)))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(-1842801878 ^ -1839819990, 7)));
    private final Cls_575 Cls_537 = new Cls_575(this, "Target P".concat("oint"));
    private final Cls_743 id_0485 = new Cls_743(this.Cls_537, "Head");
    private final Cls_743 Cls_802 = new Cls_743(this.Cls_537, "Body").id_1416();
    private final Cls_743 id_6437 = new Cls_743(this.Cls_537, "Legs");
    private final Cls_208 id_4983 = new Cls_208(this, "Player".concat(" Color"))
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(99097906 - -1033298638),
                Float.intBitsToFloat(Integer.rotateLeft(-1722495030 ^ -2102603832, 29)),
                Float.intBitsToFloat(Integer.reverse(277256086) ^ 714498312),
                Float.intBitsToFloat(Integer.reverse(2112717488) ^ 1312733118)
            )
        );
    private final Cls_208 id_6438 = new Cls_208(this, "Frien".concat("d Color"))
        .id_0303(
            new Cls_349(
                0.0F,
                Float.intBitsToFloat(Integer.rotateLeft(1734883121 ^ 1734369105, 11)),
                Float.intBitsToFloat(Integer.rotateLeft(2146566431 ^ -1074654784, 18)),
                Float.intBitsToFloat(1122246111 ^ 26942943)
            )
        );
    private final Cls_208 id_5927 = new Cls_208(this, "Mob Color")
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(Integer.reverse(-1119004987) ^ -535448899),
                Float.intBitsToFloat(1262662688 - 135115808),
                Float.intBitsToFloat(919363909 + 197238459),
                Float.intBitsToFloat(-981219296 - -2113615840)
            )
        );
    private final Cls_255<Cls_657> id_6439 = this::id_6440;
    private static final int id_6441 = -576449624;
    private static final int id_6442 = 712854276;
    private static final int id_6443 = 1400073801;
    private static final int id_6444 = 388525216;
    private static final int pvn3xuuu66t = -1304376469;
    private static final int fdiywyygsusg = 1196733354;



    @Override
    public void nt() {
        int var1 = 1063085618;
        var1 = Integer.rotateLeft(var1 * -80043295, 3) ^ -298286375;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 21);
        int var2 = var1 ^ 1838897705;
        if ((var2 ^ var1) != 1838897705) {
            int var10000 = (1388723227 ^ var1) + 1756823323;
        }
    }

    @Override
    public void nc() {
        int var1 = id_4306.id_6445(-1110749506);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 25);
        int var2 = var1 ^ 1721155251;
        if ((var2 ^ var1) != 1721155251) {
            int var10000 = Integer.rotateLeft(-614600691 ^ var1, 14) - -1799507762;
            var10000 = (int)(1868815931301751631L ^ var1 ^ 4688391360552214031L);
        }
    }

    private static CallSite hjw83w23li7wjm(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ pvn3xuuu66t ^ var1.hashCode()) + var5 + fdiywyygsusg + var8 ^ pvn3xuuu66t, 3) + fdiywyygsusg
                );
            }

            String[] var9 = nnu4uv9f0(new String(var7));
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

    private static String id_6446(String var0, int var1, int var2, int var3) {
        int var6 = 241858252;
        var6 = Integer.rotateLeft(var6 * -751983379, 12) ^ 1343722667;
        var6 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var6, 25);
        var6 = Integer.rotateRight(var2 ^ var6, 19);
        int var7 = var6 ^ 866146347;
        if ((var7 ^ var6) != 866146347) {
            int var10000 = (1036660455 ^ var6) + 1272022342;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 293397094 ^ var2 ^ var5 * 392066273 ^ id_6441, 20) ^ id_6442);
        }

        return new String(var4);
    }

    private static int id_1428(Color var0) {
        int var1 = -1805253344;
        var1 = Integer.rotateLeft(var1 * 240481309, 21) ^ -394951051;
        int var2 = var1 ^ 1092914190;
        if ((var2 ^ var1) != 1092914190) {
            int var10000 = (-717059794 ^ var1) + 46909186;
        }

        return var0.getAlpha();
    }

    private static CallSite id_6447(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1356809135;
            var15 = Integer.rotateLeft(var15 * -657697425, 24) ^ 1212030201;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            var15 = var4 ^ var15;
            int var16 = var15 ^ -919561866;
            if ((var16 ^ var15) != -919561866) {
                int var10000 = (1712334119 ^ var15) + 694517224;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_6443 ^ var1.hashCode() ^ var5 + id_6444 ^ var8 * 341103459 ^ id_6443, 26) ^ id_6444);
            }

            String[] var9 = id_6448(new String(var7));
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

    private static class_4588 Cls_575(class_287 var0, Matrix4f var1, float var2, float var3, float var4) {
        int var5 = 209203213;
        var5 = Integer.rotateLeft(var5 * 953477771, 21) ^ 1695234788;
        var5 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 12);
        var5 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var5;
        int var6 = var5 ^ 806308623;
        if ((var6 ^ var5) != 806308623) {
            int var10000 = (1014463234 ^ var5) - 282031213;
        }

        return var0.method_22918(var1, var2, var3, var4);
    }

    private boolean id_6449(class_1309 var1) {
        int var3 = 182084404;
        var3 = Integer.rotateLeft(var3 * 1104037169, 26) ^ 111958294;
        var3 = System.identityHashCode(this) ^ var3;
        var3 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var3;
        int var4 = var3 ^ 1406870707;
        if ((var4 ^ var3) != 1406870707) {
            int var10000 = (1493256071 ^ var3) + -166745509;
        }

        if (var1 instanceof class_1657 var2) {
            if (!this.id_6433.id_0179()) {
                return false;
            } else {
                return id_6450(Moondlc.getInstance().getFriendManager(), var2.method_5477().getString()) && !id_6451(this.id_5339) ? false : !id_6452(var2);
            }
        } else {
            return this.id_6434.id_0179() && var1 instanceof class_1308;
        }
    }

    private void id_6453(class_4587 var1, float var2) {
        if (!mc.field_1690.field_1842 && mc.field_1724 != null && mc.field_1687 != null) {
            if (!(this.id_6436.id_0175() <= 0.0F)) {
                class_243 var3 = mc.field_1773.method_19418().method_19326();
                class_243 var4 = class_243.method_1030(mc.field_1724.method_5695(var2), mc.field_1724.method_5705(var2));
                class_243 var5 = var4.method_1021(0.1);
                class_4665 var6 = var1.method_23760();
                RenderSystem.enableBlend();
                RenderSystem.defaultBlendFunc();
                RenderSystem.disableCull();
                RenderSystem.disableDepthTest();
                GL11.glEnable(2848);
                GL11.glHint(3154, 4354);
                RenderSystem.setShader(class_10142.field_53864);
                RenderSystem.lineWidth(this.id_6436.id_0175());
                class_287 var7 = class_289.method_1348().method_60827(class_5596.field_27377, class_290.field_29337);
                boolean var8 = false;

                for (class_1297 var10 : mc.field_1687.method_18112()) {
                    if (var10 instanceof class_1309 var11 && var11 != mc.field_1724 && var11.method_5805() && this.id_6449(var11)) {
                        double var12 = mc.field_1724.method_5739(var11);
                        if (!(var12 > this.id_6435.id_0175())) {
                            class_243 var14;
                            if (this.Cls_537.id_1907("Head")) {
                                var14 = var11.method_30950(var2).method_1031(0.0, var11.method_18381(var11.method_18376()), 0.0);
                            } else if (this.Cls_537.id_1907("Body")) {
                                var14 = var11.method_30950(var2).method_1031(0.0, var11.method_17682() / 2.0, 0.0);
                            } else {
                                var14 = var11.method_30950(var2);
                            }

                            Color var15 = this.id_6454(var11);
                            this.id_6455(var7, var6, var5, var14.method_1020(var3), var15);
                            var8 = true;
                        }
                    }
                }

                if (var8) {
                    class_286.method_43433(var7.method_60800());
                }

                GL11.glDisable(2848);
                RenderSystem.lineWidth(1.0F);
                RenderSystem.enableDepthTest();
                RenderSystem.enableCull();
                RenderSystem.disableBlend();
            }
        }
    }

    private void id_6455(class_287 var1, class_4665 var2, class_243 var3, class_243 var4, Color var5) {
        try {
            int var7 = 1968329275;
            var7 = Integer.rotateLeft(var7 * 19362921, 13) ^ -1739857022;
            var7 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var7;
            var7 = (var3 != null ? System.identityHashCode(var3) : 0) ^ var7;
            int var8 = var7 ^ -908850493;
            if ((var8 ^ var7) != -908850493) {
                int var10000 = (-1132046088 ^ var7) - -1942569513;
            }

            if ((649 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var9) {
            throw null;
        }

        Vector3f var6 = this.id_6456(
            (float)(var4.field_1352 - var3.field_1352), (float)(var4.field_1351 - var3.field_1351), (float)(var4.field_1350 - var3.field_1350)
        );
        Cls_575(var1, var2.method_23761(), (float)var3.field_1352, (float)var3.field_1351, (float)var3.field_1350)
            .method_1336(var5.getRed(), var5.getGreen(), var5.getBlue(), id_1428(var5))
            .method_60831(var2, var6.x, var6.y, var6.z);
        var1.method_22918(var2.method_23761(), (float)var4.field_1352, (float)var4.field_1351, (float)var4.field_1350)
            .method_1336(var5.getRed(), var5.getGreen(), id_6457(var5), id_6458(var5))
            .method_60831(var2, var6.x, var6.y, var6.z);
    }

    private Color id_6454(class_1309 var1) {
        try {
            int var3 = 1636254225;
            var3 = Integer.rotateLeft(var3 * -1136651021, 5) ^ -1421951141;
            var3 = System.identityHashCode(this) ^ var3;
            int var4 = var3 ^ -1117274274;
            if ((var4 ^ var3) != -1117274274) {
                int var10000 = (-589234865 ^ var3) + -116335255;
            }

            if ((313 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return var1 instanceof class_1657 var2
                ? new Color((id_5451(id_6459()).id_0177(id_6460(var2).getString()) ? this.id_6438.id_0337() : id_6461(this.id_4983)).Cls_623(), true)
                : new Color(this.id_5927.id_0337().Cls_623(), true);
        }
    }

    private void id_6440(Cls_657 var1) {
        int var2 = -1112202994;
        var2 = Integer.rotateLeft(var2 * 52546689, 26) ^ 1518357574;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 7);
        int var3 = var2 ^ -1699151955;
        if ((var3 ^ var2) != -1699151955) {
            int var10000 = (655220387 ^ var2) + 1429384105;
        }

        this.id_6453(var1.id_0335(), var1.id_0333());
    }

    private Vector3f id_6456(float var1, float var2, float var3) {
        float var4 = 0.0F;
        Vector3f var5 = null;
        int var8 = 0;
        int var6 = -1733457222;
        var6 = Integer.rotateLeft(var6 * -851904851, 3) ^ -92476863;
        var6 = Integer.rotateLeft(System.identityHashCode(this) ^ var6, 18);
        var6 = Float.floatToIntBits(var1) ^ var6;
        int var7 = (var6 ^ 667036399 ^ -1338810601) + -1338810601 + -1523994087 - -1523994087;

        while (true) {
            var8 = var7 - -1338810601 ^ -1338810601 ^ var6;
            if (var8 == -752645849) {
                int var10000 = Integer.rotateLeft(1346408261 ^ var6, 13) - -1137772394;
                var10000 = (int)(-7858181599860036785L ^ var6 ^ -4647570666986895307L);
                var5 = new Vector3f(0.0F, 1.0F, 0.0F);
                if (!id_4306.id_6462(var6, 1102098448)) {
                    var10000 = (Integer.rotateLeft(-840306311 ^ var6, 12) + -206447390) * -840306311;
                    var10000 = (int)(1106582879780268879L ^ var6 ^ 4897808743224947559L);
                }

                var7 = (var6 ^ -1940307607 ^ -1338810601) + -1338810601;
            } else if (var8 != -1558443927) {
                int var40 = (Integer.rotateRight(-411049165 ^ var6, 15) + 215622248) * -411049165;
                if (var8 != -465841389) {
                    switch (var8) {
                        case -1940307607:
                            return var5;
                        case -1713442825:
                            var40 = (Integer.rotateRight(-1465737186 ^ var6, 8) - 1880031965) * -1465737185;
                            var7 = Integer.reverse(Integer.reverse((var6 ^ 1718818491 ^ -1338810601) + -1338810601));
                            var40 = (Integer.rotateLeft(-1758302243 ^ var6, 5) - 1400449790) * -1758302243;
                            var40 = (int)(6161137458727938895L ^ var6 ^ 9128940593139484368L);

                            try {
                                var8 -= 2;
                                var7 = Integer.reverse(Integer.reverse((var6 ^ 667036399 ^ -1338810601) + -1338810601));
                            } catch (IllegalStateException var11) {
                                var7 = (int)((var6 ^ 667036399 ^ -1338810601) + -1338810601 ^ -7878287569143082551L ^ -7878287569143082551L);
                            }

                            var8 += 3;
                            break;
                        case -931373408:
                            var40 = (Integer.rotateRight(-494334926 ^ var6, 15) + 1928730953) * -494334925;
                            var7 = (var6 ^ 1824812841 ^ -1338810601) + -1338810601;
                            var40 = (Integer.rotateLeft(1044162705 ^ var6, 10) + -1917450038) * 1044162705;
                            var40 = (int)(-248253592986391729L ^ var6 ^ -1141518357078977331L);

                            try {
                                var7 = (var6 ^ 667036399 ^ -1338810601) + -1338810601;
                            } catch (NoSuchElementException var10) {
                                var7 = (var6 ^ 667036399 ^ -1338810601) + -1338810601;
                            }

                            var8 -= 5;
                            break;
                        case -255532262:
                            var40 = (Integer.rotateRight(1873136606 ^ var6, 16) - -1989062883) * 1873136607;
                            var7 = (var6 ^ -645215138 ^ -1338810601) + -1338810601 ^ -1480959202 ^ -1480959202;
                            var40 = Integer.rotateLeft(-1149487411 ^ var6, 10) - -1201126898;
                            var40 = (int)(8777120881019513679L ^ var6 ^ -3706318344866406836L);
                            if (id_4306.id_6462(var6, 327489592)) {
                                var40 = (Integer.rotateRight(877081303 ^ var6, 9) - 1492961092) * 877081303;
                            }

                            var7 = Integer.reverse(Integer.reverse((var6 ^ 667036399 ^ -1338810601) + -1338810601));
                            break;
                        case 22700062:
                            var40 = Integer.rotateRight(-292311134 ^ var6, 16) + -398466087;

                            try {
                                var8--;
                                if ((-2949997392175243089L ^ var6 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var7 = (var6 ^ 667036399 ^ -1338810601) + -1338810601 + 1986364309 - 1986364309;
                            } catch (UnsupportedOperationException var12) {
                                var7 = (var6 ^ 667036399 ^ -1338810601) + -1338810601 + -1298961901 - -1298961901;
                            }

                            var8 += 4;
                            break;
                        case 178304088:
                            var40 = (Integer.rotateRight(-588788170 ^ var6, 14) - -999319611) * -588788169;
                            var7 = (var6 ^ -1750476342 ^ -1338810601) + -1338810601 ^ 974282299 ^ 974282299;
                            var40 = Integer.rotateLeft(371187752 ^ var6, 5) + -1304837101;
                            if (id_4306.id_6462(var6, 2037037815)) {
                                var40 = (Integer.rotateLeft(1588105240 ^ var6, 14) + 2059866659) * 1588105241;
                            }

                            var7 = (int)((var6 ^ 667036399 ^ -1338810601) + -1338810601 ^ -8410728210334005225L ^ -8410728210334005225L);
                            var8 += 3;
                            break;
                        case 393441294:
                            id_4306.id_6463(-648772000, var6);
                            var40 = (int)(5144236508995812373L ^ var6 ^ 198776476694029078L);
                            var7 = (var6 ^ 667036399 ^ -1338810601) + -1338810601;
                            var8 -= 3;
                            break;
                        case 667036399:
                            var40 = Integer.rotateRight(-604913722 ^ var6, 14) - -1499211723;
                            var4 = id_6464(var1 * var1 + var2 * var2 + var3 * var3);
                            if (var4 <= Float.intBitsToFloat(Integer.reverse(1933100641) ^ -1095586855)) {
                                var40 = (int)(5487954277611546993L ^ var6 ^ -4621443575685237373L);
                                var7 = (var6 ^ 1666974748 ^ -1338810601) + -1338810601 ^ 273760962 ^ 273760962;
                                var40 = (int)(7417304821862476183L ^ var6 ^ -2040271932803686386L);
                                var7 = (var6 ^ -752645849 ^ -1338810601) + -1338810601 + 926727515 - 926727515;
                                var8++;
                            } else {
                                var40 = (int)(8683250956944700438L ^ var6 ^ -4032291532558345005L);
                                var7 = (var6 ^ -1552454315 ^ -1338810601) + -1338810601 ^ 43656392 ^ 43656392;
                                var40 = (int)(-84927101512233663L ^ var6 ^ 8354275909974642805L);
                                var7 = (var6 ^ 971293915 ^ -1338810601) + -1338810601;
                            }
                            break;
                        case 971293915:
                            var40 = Integer.rotateRight(-1116961881 ^ var6, 10) - -192835468;
                            var5 = new Vector3f(var1 / var4, var2 / var4, var3 / var4);

                            try {
                                var8--;
                                if ((-6982000104530609485L ^ var6 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var7 = (var6 ^ -1940307607 ^ -1338810601) + -1338810601 + 1716511906 - 1716511906;
                            } catch (NoSuchElementException var13) {
                                var7 = (var6 ^ -1940307607 ^ -1338810601) + -1338810601 + -1934876268 - -1934876268;
                            }
                            break;
                        case 1296165526:
                            var40 = (Integer.rotateRight(-90023629 ^ var6, 18) + 1577479272) * -90023629;
                            var40 = (int)(-2993665067876445405L ^ var6 ^ 5153936320550142265L);
                            var7 = (int)((var6 ^ 667036399 ^ -1338810601) + -1338810601 ^ 7552924013540489735L ^ 7552924013540489735L);
                            break;
                        case 1467421670:
                            var40 = Integer.rotateLeft(832034401 ^ var6, 9) + 96507130;
                            var40 = (int)(-926201811154179249L ^ var6 ^ 993187866294635419L);
                            var7 = Integer.reverse(Integer.reverse((var6 ^ 667036399 ^ -1338810601) + -1338810601));
                            var40 = (Integer.rotateLeft(-2110711043 ^ var6, 3) - -934288418) * -2110711043;
                            var40 = (int)(4648757977771469647L ^ var6 ^ -7714522013226160938L);
                            var8 += 5;
                            break;
                        case 1491839811:
                            var40 = Integer.rotateLeft(-1590007384 ^ var6, 7) + -1972344173;
                            var40 = (int)(4309199618446610188L ^ var6 ^ 5260586133225462347L);
                            var7 = Integer.reverse(Integer.reverse((var6 ^ 667036399 ^ -1338810601) + -1338810601));
                            break;
                        default:
                            var40 = (Integer.rotateLeft(253049597 ^ var6, 4) - -672152610) * 253049597;
                            var40 = (int)(-3627767421800748209L ^ var6 ^ -3102835994798836066L);
                            var7 = Integer.reverse(Integer.reverse((var6 ^ 667036399 ^ -1338810601) + -1338810601));
                    }
                } else {
                    var40 = Integer.rotateRight(1662121710 ^ var6, 15) - 59409933;
                    var7 = (int)((var6 ^ 1873307943 ^ -1338810601) + -1338810601 ^ -9011087419003304778L ^ -9011087419003304778L);
                    var40 = Integer.rotateLeft(-1930665115 ^ var6, 4) - 352168054;
                    var40 = (int)(5647176761278262095L ^ var6 ^ 7476119529894523244L);

                    try {
                        var8 -= 4;
                        if ((7420006542455919437L ^ var6 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var7 = Integer.reverse(Integer.reverse((var6 ^ 667036399 ^ -1338810601) + -1338810601));
                    } catch (ArithmeticException var9) {
                        var7 = (var6 ^ 667036399 ^ -1338810601) + -1338810601 + -1144487458 - -1144487458;
                    }

                    var8++;
                }
            } else {
                int var75 = (Integer.rotateLeft(304619960 ^ var6, 5) + 926528643) * 304619961;
                var7 = Integer.reverse(Integer.reverse((var6 ^ -1644319326 ^ -1338810601) + -1338810601));
                var75 = (Integer.rotateLeft(-575898639 ^ var6, 14) + -599744150) * -575898639;
                var75 = (int)(2242464737295395663L ^ var6 ^ 6262399430318199788L);
                var7 = (int)((var6 ^ -2007046054 ^ -1338810601) + -1338810601 ^ 4551355752669863999L ^ 4551355752669863999L);
                var75 = Integer.rotateLeft(-727772723 ^ var6, 13) - -1012873458;
                var75 = (int)(1598144480967715663L ^ var6 ^ -9038580303673065078L);
                var7 = (int)((var6 ^ 667036399 ^ -1338810601) + -1338810601 ^ -8548145553472744563L ^ -8548145553472744563L);
                var8 += 2;
            }
        }
    }

    private static boolean id_6452(class_1657 var0) {
        int var1 = 1812986620;
        var1 = Integer.rotateLeft(var1 * 886049993, 9) ^ -1092309408;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1938939099;
        if ((var2 ^ var1) != 1938939099) {
            int var10000 = (530458151 ^ var1) - -1339015904;
        }

        return var0.method_7325();
    }

    private static class_2561 id_6460(class_1657 var0) {
        int var1 = 730705322;
        var1 = Integer.rotateLeft(var1 * -1383945939, 6) ^ -1770926076;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -2096004040;
        if ((var2 ^ var1) != -2096004040) {
            int var10000 = (-1466160750 ^ var1) - 2009092000;
        }

        return var0.method_5477();
    }

    private static int id_6458(Color var0) {
        int var1 = id_4306.id_6445(-166744916);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -657986357;
        if ((var2 ^ var1) != -657986357) {
            int var10000 = Integer.rotateRight(784875623 ^ var1, 8) - -1365414988;
        }

        return var0.getAlpha();
    }

    private static Moondlc id_6459() {
        int var0 = -1025747017;
        var0 = Integer.rotateLeft(var0 * 881722483, 8) ^ 307552634;
        int var1 = var0 ^ -1105420606;
        if ((var1 ^ var0) != -1105420606) {
            int var10000 = (2093009269 ^ var0) + -1852687414;
        }

        return Moondlc.getInstance();
    }

    private static Cls_349 id_6461(Cls_208 var0) {
        int var1 = id_4306.id_6445(-82621369);
        int var2 = var1 ^ -1222491659;
        if ((var2 ^ var1) != -1222491659) {
            int var10000 = (Integer.rotateRight(1278283186 ^ var1, 12) + 1045317577) * 1278283187;
        }

        return var0.id_0337();
    }

    private static int id_6457(Color var0) {
        int var1 = 1257869548;
        var1 = Integer.rotateLeft(var1 * 719176145, 25) ^ -208320487;
        int var2 = var1 ^ -604804788;
        if ((var2 ^ var1) != -604804788) {
            int var10000 = (-1861551712 ^ var1) - 1409756007;
        }

        return var0.getBlue();
    }

    private static Cls_769 id_5451(Moondlc var0) {
        int var1 = 1855757233;
        var1 = Integer.rotateLeft(var1 * 963475199, 27) ^ -1758056715;
        int var2 = var1 ^ 1991418027;
        if ((var2 ^ var1) != 1991418027) {
            int var10000 = (405682970 ^ var1) + -1541007448;
        }

        return var0.getFriendManager();
    }

    private static String[] id_6448(String var0) {
        int var1 = -917229121;
        var1 = Integer.rotateLeft(var1 * -1340380119, 17) ^ 658118384;
        int var2 = var1 ^ 1669643608;
        if ((var2 ^ var1) != 1669643608) {
            int var10000 = (-1429173017 ^ var1) + 2033382465;
        }

        return var0.split("\b\u000e", -1);
    }

    private static String[] nnu4uv9f0(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static boolean id_6450(Cls_769 var0, String var1) {
        int var2 = id_4306.id_6445(1414505422);
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -625150950;
        if ((var3 ^ var2) != -625150950) {
            int var10000 = (Integer.rotateLeft(-1896654892 ^ var2, 4) - 1406484967) * -1896654891;
        }

        return var0.id_0177(var1);
    }

    private static float id_6464(float var0) {
        int var1 = 2118565860;
        var1 = Integer.rotateLeft(var1 * 792463187, 10) ^ 1158836688;
        int var2 = var1 ^ 1305884061;
        if ((var2 ^ var1) != 1305884061) {
            int var10000 = (865110649 ^ var1) - 1720691162;
        }

        return class_3532.method_15355(var0);
    }

    private static boolean id_6451(Cls_214 var0) {
        int var1 = id_4306.id_6445(2020737444);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -362089349;
        if ((var2 ^ var1) != -362089349) {
            int var10000 = (Integer.rotateRight(-1843857953 ^ var1, 5) - -1251777220) * -1843857953;
        }

        return var0.id_0179();
    }
}
