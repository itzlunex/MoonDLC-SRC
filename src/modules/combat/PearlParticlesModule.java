package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.class_4534;
import com.mojang.blaze3d.platform.GlStateManager.class_4535;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_10142;
import net.minecraft.class_1297;
import net.minecraft.class_1684;
import net.minecraft.class_243;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_4587;
import net.minecraft.class_7833;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Pearl Particles", category = ModuleCategory.id_2772, desc = "Creates a particle trail behind ender pearls")
public class PearlParticlesModule extends ModuleBase {
    private final Cls_208 id_1013 = new Cls_208(this, "Color")
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(Integer.rotateLeft(-385415277 ^ -381290605, 8)),
                Float.intBitsToFloat(-2141784181 ^ -1016727669),
                Float.intBitsToFloat(Integer.reverse(1713091625) ^ -682436506),
                Float.intBitsToFloat(1803870312 + -671473768)
            )
        )
        .id_1014(false);
    private final Cls_366 id_1015 = new Cls_366(this, "Spawn Rate")
        .id_0154(1.0F)
        .id_0155(Float.intBitsToFloat(-321712573 - -1414328765))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(-696929173 ^ -152718229, 1)));
    private final Cls_366 id_1016 = new Cls_366(this, "Size")
        .id_0154(Float.intBitsToFloat(Integer.reverse(1081792623) ^ -883453233))
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(1606094744 ^ 1605685144, 10)))
        .id_0156(Float.intBitsToFloat(908719627 ^ 168435969))
        .id_0157(Float.intBitsToFloat(Integer.reverse(-87536982) ^ 1808501445));
    public final Cls_366 id_1017 = new Cls_366(this, "Lifetime")
        .id_0154(Float.intBitsToFloat(-1830764290 ^ -1377779458))
        .id_0155(Float.intBitsToFloat(1455950610 - 378014482))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(1820415824 ^ -1964559922, 25)))
        .id_0157(Float.intBitsToFloat(139653356 ^ 928182508));
    private final Cls_366 id_1018 = new Cls_366(this, "Spread")
        .id_0154(Float.intBitsToFloat(-1500798085 + -1785187441))
        .id_0155(Float.intBitsToFloat(Integer.reverse(1277166926) ^ 1290586367))
        .id_0156(Float.intBitsToFloat(-187877196 ^ -923865154))
        .id_0157(Float.intBitsToFloat(Integer.reverse(585717502) ^ 1093032841));
    private final Cls_366 id_1019 = new Cls_366(this, "Gravity")
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(-1345767618 - 1926460591))
        .id_0156(Float.intBitsToFloat(843360824 ^ 147306583))
        .id_0157(Float.intBitsToFloat(-1871361538 ^ -1401529455));
    private final Cls_366 id_1020 = new Cls_366(this, "Fade Speed")
        .id_0154(Float.intBitsToFloat(Integer.reverse(-482221426) ^ 1339956061))
        .id_0155(2.0F)
        .id_0156(Float.intBitsToFloat(1532589162 ^ 1721088167))
        .id_0157(2.0F);
    private final Cls_214 id_1021 = new Cls_214(this, "Color An".concat("imation")).id_0305(false);
    private final Map<Object, Object> id_1022 = new HashMap<>();
    private final List<Cls_233> id_1023 = new ArrayList<>();
    private final class_2960 id_1024 = Moondlc.id("images/partic".concat("les/bloom.png"));
    private final Cls_255<Cls_024> id_1025 = this::id_1026;
    private final Cls_255<Cls_657> id_1027 = this::id_1028;
    private static final int id_1029 = -1867075831;
    private static final int id_1030 = 1067595100;
    private static final int id_1031 = 1539958020;
    private static final int id_1032 = 462723683;
    private static final int kdcebbhs97 = 1433366544;
    private static final int rm7xfu1 = 1849552086;



    @Override
    public void nt() {
        int var1 = Cls_495.id_1033(-553927252);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1752896060;
        if ((var2 ^ var1) != -1752896060) {
            int var10000 = Integer.rotateLeft(1233080424 ^ var1, 12) + -355968045;
        }

        this.id_1022.clear();
        this.id_1023.clear();
    }

    @Override
    public void nc() {
        int var3 = 0;
        int var1 = 731231694;
        var1 = Integer.rotateLeft(var1 * 235599667, 19) ^ 1667374228;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = (var1 ^ -517601086 ^ 847046282) + 847046282 + -507535911 - -507535911;

        while (true) {
            var3 = var2 - 847046282 ^ 847046282 ^ var1;
            switch (var3 & 7) {
                case 0:
                    if (var3 == -1254677936) {
                        int var63 = (Integer.rotateLeft(736395325 ^ var1, 8) - 1426663070) * 736395325;
                        var63 = (int)(-1633067236672083121L ^ var1 ^ -6813802087752106115L);
                        var2 = (var1 ^ -1613419745 ^ 847046282) + 847046282 ^ -608202153 ^ -608202153;
                        var63 = Integer.rotateLeft(1995976200 ^ var1, 17) + 1818964531;
                        var63 = (int)(-1844091373012829277L ^ var1 ^ 875273762723881217L);
                        var2 = (var1 ^ -517601086 ^ 847046282) + 847046282 + 1334337337 - 1334337337;
                        var3++;
                        continue;
                    }

                    if (var3 == 239784336) {
                        int var62 = Integer.rotateRight(230442050 ^ var1, 4) + -1372986567;
                        var2 = (int)((var1 ^ -517601086 ^ 847046282) + 847046282 ^ -4596410630939012916L ^ -4596410630939012916L);
                        var3 += 3;
                        continue;
                    }

                    int var55 = (Integer.rotateRight(-396329125 ^ var1, 16) + 671943488) * -396329125;
                    if (var3 == 1529287440) {
                        var55 = Integer.rotateLeft(1840359712 ^ var1, 16) + 1289820699;
                        var2 = Integer.reverse(Integer.reverse((var1 ^ 1744369868 ^ 847046282) + 847046282));
                        var55 = (Integer.rotateLeft(1642250037 ^ var1, 15) - -556611930) * 1642250037;
                        var55 = (int)(-6678819520664769713L ^ var1 ^ -2350734857027916943L);
                        var55 = (int)(-2422421045861456166L ^ var1 ^ 6105101317017047314L);
                        var2 = (int)((var1 ^ -1236774438 ^ 847046282) + 847046282 ^ 4620064199815521142L ^ 4620064199815521142L);
                        var55 = (int)(4557798499607940000L ^ var1 ^ -1847512330533350576L);
                        var2 = (var1 ^ -517601086 ^ 847046282) + 847046282 ^ 677013464 ^ 677013464;
                        var3 += 2;
                        continue;
                    }
                    break;
                case 1:
                    if (var3 == 925446673) {
                        int var53 = (Integer.rotateRight(103417654 ^ var1, 3) - -1015775547) * 103417655;
                        var2 = (var1 ^ -106202992 ^ 847046282) + 847046282 + 1523217166 - 1523217166;
                        var53 = Integer.rotateLeft(1652954400 ^ var1, 15) + -224776677;
                        var2 = (var1 ^ -517601086 ^ 847046282) + 847046282 + 869400412 - 869400412;
                        var3 += 2;
                        continue;
                    }

                    if (var3 == -613770759) {
                        int var52 = (Integer.rotateLeft(-656834928 ^ var1, 14) + 1186198187) * -656834927;
                        var2 = (var1 ^ -517601086 ^ 847046282) + 847046282;
                        continue;
                    }

                    int var48 = Integer.rotateLeft(-814378651 ^ var1, 12) - 597310070;
                    var48 = (int)(992831890716420943L ^ var1 ^ -8953011910753012129L);
                    if (var3 == 2124709841) {
                        var48 = Integer.rotateLeft(1852945060 ^ var1, 16) - 1679966487;
                        var2 = (var1 ^ -976553950 ^ 847046282) + 847046282 ^ -444640886 ^ -444640886;
                        var48 = Integer.rotateRight(1587937411 ^ var1, 14) + 2054663960;
                        var2 = (int)((var1 ^ -517601086 ^ 847046282) + 847046282 ^ -3722461597452021341L ^ -3722461597452021341L);
                        var3 += 5;
                        continue;
                    }
                    break;
                case 2:
                    if (var3 == 785447282) {
                        int var46 = Integer.rotateLeft(-1958213655 ^ var1, 4) + -501836686;
                        var46 = (int)(5330759837612829519L ^ var1 ^ -5847779967681085916L);
                        this.id_1022.clear();
                        this.id_1023.clear();
                        return;
                    }

                    if (var3 == -517601086) {
                        int var42 = (Integer.rotateLeft(-148383715 ^ var1, 17) - -231683394) * -148383715;
                        var42 = (int)(3861122136019364687L ^ var1 ^ 1238634045986424571L);
                        if (!Cls_834.id_0021()) {
                            var2 = (var1 ^ 51960849 ^ 847046282) + 847046282;
                            var42 = Integer.rotateLeft(-1974319775 ^ var1, 4) + -1001126406;
                            var42 = (int)(5251455946551782223L ^ var1 ^ 3154915687432535056L);
                            var2 = (var1 ^ -675486882 ^ 847046282) + 847046282 + 201217129 - 201217129;
                            var3 += 4;
                        } else {
                            try {
                                var3--;
                                if ((1699262104382995835L ^ var1 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var2 = (var1 ^ 785447282 ^ 847046282) + 847046282 ^ -113951632 ^ -113951632;
                            } catch (IllegalArgumentException var5) {
                                var2 = Integer.reverse(Integer.reverse((var1 ^ 785447282 ^ 847046282) + 847046282));
                            }

                            var3 -= 2;
                        }
                        continue;
                    }

                    int var41 = Integer.rotateRight(-977984409 ^ var1, 11) - -179501132;
                    break;
                case 3:
                    if (var3 == 87656611) {
                        int var39 = (Integer.rotateLeft(45294333 ^ var1, 3) - 1477368798) * 45294333;
                        var39 = (int)(-4611249786520802481L ^ var1 ^ -1949914490191991342L);

                        try {
                            if ((-294937982585854229L ^ var1 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var2 = Integer.reverse(Integer.reverse((var1 ^ -517601086 ^ 847046282) + 847046282));
                        } catch (IllegalArgumentException var4) {
                            var2 = (int)((var1 ^ -517601086 ^ 847046282) + 847046282 ^ -3730700543678926858L ^ -3730700543678926858L);
                        }

                        var3 -= 4;
                        continue;
                    }
                    break;
                case 4:
                    if (var3 == 434857764) {
                        int var36 = (Integer.rotateRight(-1038040042 ^ var1, 11) - -2041225755) * -1038040041;
                        var2 = (var1 ^ 1265017175 ^ 847046282) + 847046282;
                        var36 = Integer.rotateRight(-32537530 ^ var1, 18) - -935418955;
                        var36 = (int)(7443785486835656391L ^ var1 ^ -4927797072932281526L);
                        var2 = (var1 ^ -517601086 ^ 847046282) + 847046282 ^ -1073623182 ^ -1073623182;
                        continue;
                    }
                    break;
                case 6:
                    if (var3 == 1424796974) {
                        int var33 = (Integer.rotateRight(-1436659629 ^ var1, 8) + -1513531064) * -1436659629;
                        var2 = (var1 ^ -2141302315 ^ 847046282) + 847046282 + -1994431729 - -1994431729;
                        var33 = (Integer.rotateLeft(173215061 ^ var1, 4) - 1147944070) * 173215061;
                        var33 = (int)(-3971713728623875249L ^ var1 ^ -4926793843883885550L);
                        var2 = (var1 ^ -517601086 ^ 847046282) + 847046282 + 1251595860 - 1251595860;
                        var3 -= 3;
                        continue;
                    }

                    if (var3 == -675486882) {
                        int var32 = Integer.rotateLeft(370136196 ^ var1, 5) - -1337435337;
                        id_1034();
                        throw null;
                    }

                    int var10000 = Integer.rotateRight(280144994 ^ var1, 5) + 167804697;
                    if (var3 == 1900758222) {
                        var10000 = (Integer.rotateLeft(1463819609 ^ var1, 13) + -1792987902) * 1463819609;
                        var10000 = (int)(-7641848374947943601L ^ var1 ^ -7225881453656504780L);
                        var2 = (var1 ^ 327989559 ^ 847046282) + 847046282 + -534569485 - -534569485;
                        var10000 = (Integer.rotateLeft(-15629232 ^ var1, 18) + -411261717) * -15629231;
                        var10000 = (int)(8853033829222316764L ^ var1 ^ 7766934934670760041L);
                        var2 = Integer.reverse(Integer.reverse((var1 ^ -517601086 ^ 847046282) + 847046282));
                        var3 += 2;
                        continue;
                    }
            }

            int var56 = Integer.rotateLeft(678973736 ^ var1, 8) + -353406189;
            var2 = (var1 ^ -517601086 ^ 847046282) + 847046282 ^ -2042416921 ^ -2042416921;
        }
    }

    private void id_1035(class_243 var1) {
        try {
            int var7 = 58817318;
            var7 = Integer.rotateLeft(var7 * 1154819443, 12) ^ -1348735872;
            var7 = Integer.rotateLeft(System.identityHashCode(this) ^ var7, 2);
            var7 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var7, 14);
            int var8 = var7 ^ -765442863;
            if ((var8 ^ var7) != -765442863) {
                int var10000 = (-773767177 ^ var7) - 1624591844;
            }

            if ((372 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var9) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            id_1036();
        }

        ThreadLocalRandom var2 = ThreadLocalRandom.current();
        int var3 = Math.round(this.id_1015.id_0175());
        float var4 = this.id_1018.id_0175();
        float var5 = this.id_1019.id_0175();

        for (int var6 = 0; var6 < var3; var6++) {
            this.id_1023
                .add(
                    new Cls_233(
                        this,
                        var1,
                        var2.nextFloat(-var4, var4),
                        var2.nextFloat(
                            -var4 * Float.intBitsToFloat(638552997 - -410023003), var4 * Float.intBitsToFloat(Integer.reverse(465265870) ^ 1302781400)
                        ),
                        var2.nextFloat(-var4, var4),
                        var5,
                        this.id_1023.size()
                    )
                );
        }
    }

    private static void id_1034() {
        int var0 = 725998144;
        var0 = Integer.rotateLeft(var0 * 1984681837, 18) ^ 1713856381;
        int var1 = var0 ^ -1178478646;
        if ((var1 ^ var0) != -1178478646) {
            int var10000 = (-1836839542 ^ var0) + -439796560;
        }

        Cls_834.id_0022();
    }

    private static CallSite ip8mdu12mej8c(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ kdcebbhs97 ^ var1.hashCode() ^ var5 + rm7xfu1 ^ var8 * -1180383233 ^ kdcebbhs97, 3) ^ rm7xfu1
                );
            }

            String[] var9 = jjk1iy4wx3xhx(new String(var7));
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
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] jjk1iy4wx3xhx(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite id_1037(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 613237087;
            var15 = Integer.rotateLeft(var15 * -963812267, 12) ^ -2142569379;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = (var3 != null ? System.identityHashCode(var3) : 0) ^ var15;
            int var16 = var15 ^ 989039730;
            if ((var16 ^ var15) != 989039730) {
                int var10000 = (511626541 ^ var15) + 631346359;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_1031 ^ var1.hashCode() ^ var5 + id_1032 ^ var8 * 1344077033 ^ id_1031, 19) ^ id_1032);
            }

            String[] var9 = id_1038(new String(var7));
            int var10 = Integer.parseInt(var9[0]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[2], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[2], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private void id_1026(Cls_024 var1) {
        int var2 = 773983265;
        var2 = Integer.rotateLeft(var2 * 2108885637, 27) ^ 764748601;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 12);
        int var3 = var2 ^ 586372451;
        if ((var3 ^ var2) != 586372451) {
            int var10000 = (215046466 ^ var2) + -675141332;
        }

        this.id_1039();
    }

    private void id_1039() {
        if (mc.field_1724 != null && mc.field_1687 != null) {
            this.id_1022.entrySet().removeIf(PearlParticlesModule::Cls_396);

            for (class_1297 var2 : mc.field_1687.method_18112()) {
                if (var2 instanceof class_1684 var3) {
                    class_243 var4 = var3.method_19538();
                    if (this.id_1022.containsKey(var3.method_5628())) {
                        this.id_1035(var4);
                    }

                    this.id_1022.put(var3.method_5628(), var4);
                }
            }

            Iterator var5 = this.id_1023.iterator();

            while (var5.hasNext()) {
                if (((Cls_233)var5.next()).Cls_449()) {
                    var5.remove();
                }
            }
        } else {
            this.id_1022.clear();
            this.id_1023.clear();
        }
    }

    private void id_1028(Cls_657 var1) {
        int var2 = Cls_495.id_1033(-1594356604);
        var2 = System.identityHashCode(this) ^ var2;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -334874409;
        if ((var3 ^ var2) != -334874409) {
            int var10000 = (Integer.rotateRight(1290941523 ^ var2, 12) + 1437726024) * 1290941523;
        }

        this.id_1040(var1);
    }

    private void id_1040(Cls_657 var1) {
        if (!this.id_1023.isEmpty()) {
            class_243 var2 = mc.field_1773.method_19418().method_19326();
            float var3 = var1.id_0333();
            RenderSystem.enableBlend();
            RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE);
            RenderSystem.enableDepthTest();
            RenderSystem.depthMask(false);
            RenderSystem.disableCull();
            RenderSystem.setShader(class_10142.field_53880);
            RenderSystem.setShaderTexture(0, this.id_1024);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);

            try {
                for (Cls_233 var5 : this.id_1023) {
                    this.id_1041(var1.id_0335(), var5, var2, var3);
                }
            } finally {
                RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
                RenderSystem.setShaderTexture(0, 0);
                RenderSystem.depthMask(true);
                RenderSystem.defaultBlendFunc();
                RenderSystem.enableDepthTest();
                RenderSystem.enableCull();
                RenderSystem.disableBlend();
            }
        }
    }

    private double id_1042(double var1, double var3, float var5) {
        try {
            int var6 = 168112665;
            var6 = Integer.rotateLeft(var6 * 1758407217, 5) ^ 1210548850;
            var6 = Integer.rotateRight(System.identityHashCode(this) ^ var6, 3);
            var6 = Integer.rotateLeft(Float.floatToIntBits(var5) ^ var6, 24);
            int var7 = var6 ^ 1596571819;
            if ((var7 ^ var6) != 1596571819) {
                int var10000 = (1429009074 ^ var6) - 659535882;
            }

            if ((660 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return var1 + (var3 - var1) * var5;
        }
    }

    private void id_1041(class_4587 var1, Cls_233 var2, class_243 var3, float var4) {
        double var5 = this.id_1042(var2.id_1043, var2.id_1044, var4) - var3.field_1352;
        double var7 = this.id_1042(var2.id_1045, var2.id_1046, var4) - var3.field_1351;
        double var9 = this.id_1042(var2.id_1047, var2.id_1048, var4) - var3.field_1350;
        float var11 = var2.id_1049();
        float var12 = (float)Math.pow(Math.max(0.0, 1.0 - var11), this.id_1020.id_0175());
        if (!(var12 <= 0.001F)) {
            Color var13 = this.id_1050(var2.id_1051, var12);
            float var14 = this.id_1016.id_0175();
            float var15 = var14 / 2.0F;
            var1.method_22903();
            var1.method_22904(var5, var7, var9);
            var1.method_22907(class_7833.field_40716.rotationDegrees(-mc.field_1773.method_19418().method_19330()));
            var1.method_22907(class_7833.field_40714.rotationDegrees(mc.field_1773.method_19418().method_19329()));
            Matrix4f var16 = var1.method_23760().method_23761();
            class_287 var17 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
            var17.method_22918(var16, -var15, var15, 0.0F)
                .method_22913(0.0F, 1.0F)
                .method_1336(var13.getRed(), var13.getGreen(), var13.getBlue(), var13.getAlpha());
            var17.method_22918(var16, var15, var15, 0.0F)
                .method_22913(1.0F, 1.0F)
                .method_1336(var13.getRed(), var13.getGreen(), var13.getBlue(), var13.getAlpha());
            var17.method_22918(var16, var15, -var15, 0.0F)
                .method_22913(1.0F, 0.0F)
                .method_1336(var13.getRed(), var13.getGreen(), var13.getBlue(), var13.getAlpha());
            var17.method_22918(var16, -var15, -var15, 0.0F)
                .method_22913(0.0F, 0.0F)
                .method_1336(var13.getRed(), var13.getGreen(), var13.getBlue(), var13.getAlpha());
            class_286.method_43433(var17.method_60800());
            var1.method_22909();
        }
    }

    private Color id_1050(int var1, float var2) {
        int var5 = 951234965;
        var5 = Integer.rotateLeft(var5 * 1559039351, 17) ^ 840382137;
        var5 = var1 ^ var5;
        int var6 = var5 ^ 19747701;
        if ((var6 ^ var5) != 19747701) {
            int var10000 = (966779616 ^ var5) - -1049324544;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        Color var3;
        if (this.id_1021.id_0179()) {
            var3 = Color.getHSBColor(
                (float)(
                        (id_1052() / (8849478586986353029L ^ 8849478586986353033L) + var1 * (-2574258192620288700L ^ -2574258192620288684L))
                            % (2135593420752945457L ^ 2135593420752945241L)
                    )
                    / id_1053(Integer.reverse(1252906086) ^ 631223634),
                Float.intBitsToFloat(Cls_791(432823918 ^ 2141960200, 11)),
                1.0F
            );
        } else {
            Cls_349 var4 = this.id_1013.id_0337();
            var3 = new Color(Math.round(var4.id_0349()), id_1054(var4.id_0325()), Math.round(var4.id_0352()), Math.round(id_1055(var4)));
        }

        return new Color(var3.getRed(), var3.getGreen(), var3.getBlue(), Math.max(0, Math.min(-358241341 ^ -358241476, Math.round(var3.getAlpha() * var2))));
    }

    private static boolean Cls_396(Entry var0) {
        return !(mc.field_1687.method_8469((Integer)var0.getKey()) instanceof class_1684);
    }

    private static String[] id_1038(String var0) {
        int var1 = 404622781;
        var1 = Integer.rotateLeft(var1 * -2026667921, 27) ^ -647550393;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 17);
        int var2 = var1 ^ -1447369388;
        if ((var2 ^ var1) != -1447369388) {
            int var10000 = (-1314592535 ^ var1) + -2077875487;
        }

        return var0.split("\u0005\u001b", -1);
    }

    private static float id_1053(int var0) {
        int var1 = 2082646315;
        var1 = Integer.rotateLeft(var1 * -1835178985, 22) ^ -952306172;
        int var2 = var1 ^ 1385757006;
        if ((var2 ^ var1) != 1385757006) {
            int var10000 = (783962213 ^ var1) + 1061408072;
        }

        return Float.intBitsToFloat(var0);
    }

    private static String id_0652(String var0, int var1, int var2, int var3) {
        int var6 = Cls_495.id_1033(-1224719898);
        var6 = Integer.rotateLeft(var1 ^ var6, 12);
        var6 = Integer.rotateLeft(var2 ^ var6, 21);
        int var7 = var6 ^ 560762777;
        if ((var7 ^ var6) != 560762777) {
            int var10000 = (Integer.rotateRight(-1771254145 ^ var6, 5) - 998940828) * -1771254145;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -685391641 ^ var2 - var5) + id_1030, 12) ^ id_1029 + var5 * -348497277);
        }

        return new String(var4);
    }

    private static float id_1055(Cls_349 var0) {
        int var1 = 868691415;
        var1 = Integer.rotateLeft(var1 * -1722191919, 8) ^ -1540647915;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 312359376;
        if ((var2 ^ var1) != 312359376) {
            int var10000 = (559485959 ^ var1) + 2060150569;
        }

        return var0.id_0326();
    }

    private static long id_1052() {
        int var0 = -1435127469;
        var0 = Integer.rotateLeft(var0 * -1581617387, 13) ^ 1587202720;
        int var1 = var0 ^ 962851234;
        if ((var1 ^ var0) != 962851234) {
            int var10000 = (-1827258127 ^ var0) - -2138621302;
        }

        return System.currentTimeMillis();
    }

    private static int id_1054(float var0) {
        int var1 = Cls_495.id_1033(-1060635123);
        int var2 = var1 ^ 710393838;
        if ((var2 ^ var1) != 710393838) {
            int var10000 = Integer.rotateRight(-359644701 ^ var1, 16) + 1809160632;
        }

        return Math.round(var0);
    }

    private static int Cls_791(int var0, int var1) {
        int var2 = Cls_495.id_1033(679017021);
        var2 = var0 ^ var2;
        var2 = var1 ^ var2;
        int var3 = var2 ^ 1251360644;
        if ((var3 ^ var2) != 1251360644) {
            int var10000 = (Integer.rotateLeft(1659815353 ^ var2, 15) + -12087134) * 1659815353;
            var10000 = (int)(-6891515114435581105L ^ var2 ^ 3060340095257734505L);
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static void id_1036() {
        int var0 = -172704432;
        var0 = Integer.rotateLeft(var0 * -1165551495, 19) ^ 49245162;
        int var1 = var0 ^ 1240496106;
        if ((var1 ^ var0) != 1240496106) {
            int var10000 = (-1136342342 ^ var0) + 1502749915;
        }

        Cls_834.id_0022();
    }
}
