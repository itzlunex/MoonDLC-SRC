package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.UUID;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_2960;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_746;
import net.minecraft.class_7833;
import org.joml.Vector2f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Arrows", category = ModuleCategory.Cls_213, desc = "Arrows pointing to players")
public class ArrowsModule extends ModuleBase {
    private static ArrowsModule id_1270;
    private final Cls_366 id_1271 = new Cls_366(this, "Radius")
        .id_0154(Float.intBitsToFloat(Integer.rotateLeft(-688429064 ^ -723179528, 5)))
        .id_0155(Float.intBitsToFloat(-1947887032 ^ -926574008))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(320965991 - -795505305));
    private final Cls_366 Cls_693 = new Cls_366(this, "Size")
        .id_0154(Float.intBitsToFloat(-1831656174 ^ -739039982))
        .id_0155(Float.intBitsToFloat(Integer.reverse(435694597) ^ -499376232))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(-1354167523 - 1839794973));
    private final Cls_214 id_1272 = new Cls_214(this, "Dynamic").id_0305(true);
    private final Cls_214 id_1273 = new Cls_214(this, "Name").id_0305(false);
    private final Cls_214 Cls_318 = new Cls_214(this, "Distance").id_0305(false);
    private final Cls_208 NoClipModule = new Cls_208(this, "Neut".concat("ral color"))
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(-1784819242 - 1377751510),
                Float.intBitsToFloat(-564530356 ^ -1658391732),
                Float.intBitsToFloat(-60135178 ^ -1089115914),
                Float.intBitsToFloat(-831981032 + 1964377576)
            )
        );
    private final Cls_208 id_1209 = new Cls_208(this, "Frie".concat("nd color"))
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(-1001724394 - -2121341418),
                Float.intBitsToFloat(Integer.rotateLeft(-1290417210 ^ -1091974201, 30)),
                Float.intBitsToFloat(Integer.rotateLeft(260044851 ^ 668989495, 28)),
                Float.intBitsToFloat(Integer.reverse(233656589) ^ -202000464)
            )
        );
    private final Cls_208 id_1274 = new Cls_208(this, "Target color")
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(Integer.reverse(-342588760) ^ 1446914519),
                Float.intBitsToFloat(974361412 + 143682748),
                Float.intBitsToFloat(-2119016759 ^ -1021944119),
                Float.intBitsToFloat(-715675950 + 1848072494)
            )
        );
    private float UpwardPearlModule = this.id_1271.id_0175();
    private final Map<Object, Float> id_1275 = new HashMap<>();
    private static class_2960 id_1276 = Moondlc.id("textures/images/pointers/arrow_gps.png");
    private static class_2960 id_1277 = Moondlc.id("textures/images/pointers/triangle.png");
    private final Cls_255<Cls_021> id_1278 = this::id_1279;
    private static final int id_1280 = -1402892554;
    private static final int id_1281 = 1411271707;
    private static final int id_1282 = -1380819320;
    private static final int id_1283 = 1136473971;
    private static final int go5y6j756 = 1633608456;
    private static final int xh8ewht7 = 1446260498;

    public ArrowsModule() {
        id_1270 = this;
    }



    private float id_1284(UUID var1, float var2) {
        int var7 = -359586097;
        var7 = Integer.rotateLeft(var7 * -1794365721, 18) ^ 1564839514;
        var7 = System.identityHashCode(this) ^ var7;
        int var8 = var7 ^ 639189372;
        if ((var8 ^ var7) != 639189372) {
            int var10000 = (-863475789 ^ var7) + 1890987154;
        }

        float var3 = id_1285(this.id_1275.getOrDefault(var1, var2));
        float var4 = class_3532.method_15393(var2 - var3);
        float var5 = Float.intBitsToFloat(1694466672 + -660319078);
        float var6 = var3 + var4 * var5;
        this.id_1275.put(var1, id_1286(var6));
        return var6;
    }

    public static ArrowsModule id_1287() {
        int var0 = id_1288.id_1289(-848295917);
        int var1 = var0 ^ 1377160044;
        if ((var1 ^ var0) != 1377160044) {
            int var10000 = (Integer.rotateRight(-1620720769 ^ var0, 6) - 1370508188) * -1620720769;
        }

        return id_1270;
    }

    private static CallSite id_1290(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -2085647226;
            var15 = Integer.rotateLeft(var15 * -607290617, 16) ^ 571175716;
            var15 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 15);
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            int var16 = var15 ^ 1753770651;
            if ((var16 ^ var15) != 1753770651) {
                int var10000 = (-349706723 ^ var15) + 1850962352;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_1282 ^ var1.hashCode() ^ var5 + id_1283 ^ var8 * -107162235 ^ id_1282, 5) ^ id_1283);
            }

            String[] var9 = id_1291(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[1], var11);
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

    private void id_1292(Cls_721 var1, class_1657 var2, double var3, double var5, Cls_349 var7) {
        int var8 = mc.method_22683().method_4486();
        int var9 = mc.method_22683().method_4502();
        class_4587 var10 = var1.method_51448();
        float var11 = var8 / 2.0F;
        float var12 = var9 / 2.0F;
        float var13 = class_3532.method_15393(this.Cls_225(new Vector2f((float)var3, (float)var5)) - mc.field_1724.method_36454());
        float var14 = this.id_1284(var2.method_5667(), var13);
        var10.method_22903();
        var10.method_46416(var11, var12, 0.0F);
        var10.method_22907(class_7833.field_40718.rotationDegrees(var14));
        var10.method_46416(-var11, -var12, 0.0F);
        boolean var15 = Moondlc.getInstance().getFriendManager().id_0177(var2.method_5477().getString());
        class_1309 var16 = Cls_052.id_1118();
        boolean var17 = var16 == var2;
        Cls_349 var18 = var15 ? this.id_1209.id_0337() : (var17 ? this.id_1274.id_0337() : var7);
        this.id_1293(var1, var11, var12 - this.UpwardPearlModule, this.Cls_693.id_0175(), var18, false);
        var10.method_22909();
        String var19 = this.id_1273.id_0179() ? var2.method_5477().getString() : "";
        String var20 = this.Cls_318.id_0179() ? String.format("%.1fm", mc.field_1724.method_5739(var2)) : "";
        if (!var19.isEmpty() || !var20.isEmpty()) {
            float var21 = (float)Math.toRadians(var14);
            float var22 = var11 + (float)Math.sin(var21) * (this.UpwardPearlModule + 14.0F);
            float var23 = var12 - (float)Math.cos(var21) * (this.UpwardPearlModule + 14.0F);
            if (!var19.isEmpty() && !var20.isEmpty()) {
                var1.drawCenteredText(Cls_295.id_1294.id_1295(5.5F), var19, var22, var23 - 5.5F, var18);
                var1.drawCenteredText(Cls_295.id_1294.id_1295(5.5F), var20, var22, var23 + 1.5F, var18);
            } else {
                String var24 = !var19.isEmpty() ? var19 : var20;
                var1.drawCenteredText(Cls_295.id_1294.id_1295(5.5F), var24, var22, var23 - 2.5F, var18);
            }
        }
    }

    private float Cls_225(Vector2f var1) {
        double var2 = 0.0;
        double var4 = 0.0;
        float var6 = 0.0F;
        int var9 = 0;
        int var7 = -564377270;
        var7 = Integer.rotateLeft(var7 * -671286061, 18) ^ 243266422;
        var7 = System.identityHashCode(this) ^ var7;
        var7 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var7, 26);
        int var8 = Integer.rotateLeft(var7 ^ 1902250036, 8) + -2045744222 - -2045744222;

        while (true) {
            var9 = Integer.rotateRight(var8, 8) ^ var7;
            switch (var9 & 7) {
                case 0:
                    if (var9 == -53643144) {
                        int var79 = Integer.rotateRight(-1283889406 ^ var7, 9) + -1072621447;
                        var8 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var7 ^ 1902250036, 8)));
                        var79 = Integer.rotateLeft(1710295169 ^ var7, 15) + 1552787162;
                        var79 = (int)(-6394083718883644593L ^ var7 ^ -5762211574761069738L);
                        continue;
                    }
                    break;
                case 1:
                    if (var9 == 313488825) {
                        int var74 = Integer.rotateRight(-1975598010 ^ var7, 4) - -1040751691;
                        var8 = Integer.rotateLeft(var7 ^ -2007596871, 8);
                        var74 = Integer.rotateRight(733451842 ^ var7, 8) + 1335415097;
                        var8 = Integer.rotateLeft(var7 ^ 1902250036, 8);
                        var74 = Integer.rotateRight(1420397451 ^ var7, 13) + 1155892496;
                        var9++;
                        continue;
                    }

                    if (var9 == 2034369353) {
                        int var70 = (Integer.rotateRight(1394865727 ^ var7, 13) - 364409052) * 1394865727;
                        var8 = Integer.rotateLeft(var7 ^ -1033198931, 8);
                        var70 = (Integer.rotateLeft(1889608408 ^ var7, 17) + -1478437021) * 1889608409;
                        var70 = (int)(-8175904271055615361L ^ var7 ^ 5311134778183430339L);
                        var8 = Integer.rotateLeft(var7 ^ -1085218535, 8) + -838881614 - -838881614;
                        var70 = (int)(3767156331851952497L ^ var7 ^ -4899293522957056674L);
                        var8 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var7 ^ 1902250036, 8)));
                        continue;
                    }

                    int var65 = (Integer.rotateRight(-1178847269 ^ var7, 10) + -2111282496) * -1178847269;
                    if (var9 == -637072767) {
                        var65 = Integer.rotateRight(524328554 ^ var7, 6) + -852439535;
                        var8 = Integer.rotateLeft(var7 ^ 1973819192, 8) ^ -671906587 ^ -671906587;
                        var65 = (Integer.rotateLeft(-345153475 ^ var7, 16) - -2036578658) * -345153475;
                        var65 = (int)(3017356775425108815L ^ var7 ^ 7021255967530155630L);
                        var8 = Integer.rotateLeft(var7 ^ 1407820678, 8) + 116666233 - 116666233;
                        var65 = (Integer.rotateLeft(-396607724 ^ var7, 16) - 663306919) * -396607723;
                        var8 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var7 ^ 1902250036, 8)));
                        var9 += 3;
                        continue;
                    }
                    break;
                case 2:
                    if (var9 == -1728856430) {
                        int var63 = Integer.rotateLeft(-1293550644 ^ var7, 9) - -1372119825;
                        var8 = Integer.rotateLeft(var7 ^ 1054143934, 8) ^ -1743310089 ^ -1743310089;
                        var63 = (Integer.rotateRight(-302872137 ^ var7, 16) - -725857180) * -302872137;
                        var8 = Integer.rotateLeft(var7 ^ 1902250036, 8) + -1788694068 - -1788694068;
                        continue;
                    }

                    if (var9 == 1361013202) {
                        return var6;
                    }
                case 3:
                case 5:
                default:
                    break;
                case 4:
                    if (var9 == -1032549532) {
                        int var60 = Integer.rotateLeft(856308329 ^ var7, 9) + 848998898;
                        var60 = (int)(-1028909425687729329L ^ var7 ^ -3037533800201957728L);
                        var2 = var1.x - id_1296(mc.field_1724);
                        var4 = var1.y - mc.field_1724.method_23321();
                        var6 = (float)(-(Math.atan2(var2, var4) * id_1297(-6477164116277150987L ^ -1850741600770622707L)));
                        var60 = (int)(-7009334073223694671L ^ var7 ^ 5974172620743282850L);
                        var8 = Integer.rotateLeft(var7 ^ 1361013202, 8) + -1807594873 - -1807594873;
                        continue;
                    }

                    if (var9 == 19316276) {
                        int var57 = Integer.rotateRight(-645081690 ^ var7, 14) - 1550548565;
                        var8 = Integer.rotateLeft(var7 ^ -751643614, 8) ^ -460185256 ^ -460185256;
                        var57 = (Integer.rotateLeft(1843603444 ^ var7, 16) - 1390376391) * 1843603445;
                        var57 = (int)(9189205523409179282L ^ var7 ^ -4176647703548964132L);
                        var8 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var7 ^ 1902250036, 8)));
                        var9 -= 5;
                        continue;
                    }

                    int var52 = (Integer.rotateLeft(-1549888167 ^ var7, 7) + -728648446) * -1549888167;
                    var52 = (int)(7002036822005312335L ^ var7 ^ -8378802958263292023L);
                    if (var9 == 1902250036) {
                        var52 = Integer.rotateLeft(1620353093 ^ var7, 15) - -1235417194;
                        var52 = (int)(-6762701881223091377L ^ var7 ^ -2197612469697320547L);
                        if (mc.field_1724 != null) {
                            try {
                                var9 += 5;
                                if ((-4265223317384766055L ^ var7 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var8 = Integer.rotateLeft(var7 ^ -1032549532, 8) ^ -1036629002 ^ -1036629002;
                            } catch (IllegalArgumentException var13) {
                                var8 = Integer.rotateLeft(var7 ^ -1032549532, 8);
                            }

                            var9 += 4;
                        } else {
                            var52 = (int)(2809248338248075010L ^ var7 ^ 1550719279436128297L);
                            var8 = (int)(Integer.rotateLeft(var7 ^ 542649606, 8) ^ -1032736657300397567L ^ -1032736657300397567L);
                            var9--;
                        }
                        continue;
                    }
                    break;
                case 6:
                    if (var9 > -402528362) {
                        if (var9 == 542649606) {
                            int var45 = Integer.rotateLeft(-1046111795 ^ var7, 11) - 2003517198;
                            var45 = (int)(222708211178072911L ^ var7 ^ -7885658799066207233L);
                            var6 = 0.0F;

                            try {
                                var8 = Integer.rotateLeft(var7 ^ 1361013202, 8) ^ 1112679981 ^ 1112679981;
                            } catch (NoSuchElementException var14) {
                                var8 = Integer.rotateLeft(var7 ^ 1361013202, 8) ^ 410575340 ^ 410575340;
                            }

                            var9 += 5;
                            continue;
                        }

                        if (var9 == 1712244222) {
                            int var43 = (Integer.rotateRight(-2026362922 ^ var7, 3) - 1680503333) * -2026362921;
                            var8 = Integer.rotateLeft(var7 ^ -1911102636, 8) + -91436426 - -91436426;
                            var43 = (Integer.rotateRight(-1793116202 ^ var7, 5) - 321217061) * -1793116201;

                            try {
                                if ((1985013112899651531L ^ var7 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var8 = Integer.rotateLeft(var7 ^ 1902250036, 8) + 1328433683 - 1328433683;
                            } catch (NoSuchElementException var12) {
                                var8 = (int)(Integer.rotateLeft(var7 ^ 1902250036, 8) ^ -2420434946285768967L ^ -2420434946285768967L);
                            }

                            var9 -= 5;
                            continue;
                        }

                        int var42 = (Integer.rotateLeft(1447888784 ^ var7, 13) + 2008123819) * 1447888785;
                    } else {
                        if (var9 == -1363761946) {
                            int var49 = (Integer.rotateLeft(-1992612135 ^ var7, 4) + -1568189566) * -1992612135;
                            var49 = (int)(5443032138156141391L ^ var7 ^ -1389216336584295742L);
                            var8 = Integer.rotateLeft(var7 ^ -865987164, 8) ^ 1116590440 ^ 1116590440;
                            var49 = Integer.rotateLeft(630099240 ^ var7, 7) + -1868515565;

                            try {
                                if ((4447373568316258121L ^ var7 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var8 = Integer.rotateLeft(var7 ^ 1902250036, 8) + 1704051760 - 1704051760;
                            } catch (IllegalArgumentException var10) {
                                var8 = Integer.rotateLeft(var7 ^ 1902250036, 8) + -1236663879 - -1236663879;
                            }
                            continue;
                        }

                        if (var9 == -402528362) {
                            int var47 = Integer.rotateRight(-1563027509 ^ var7, 7) + -1135968048;
                            var8 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var7 ^ -1168163544, 8)));
                            var47 = Integer.rotateLeft(-1624642392 ^ var7, 6) + 1248937875;

                            try {
                                var9 += 3;
                                var8 = (int)(Integer.rotateLeft(var7 ^ 1902250036, 8) ^ -6536483954751009109L ^ -6536483954751009109L);
                            } catch (UnsupportedOperationException var11) {
                                var8 = Integer.rotateLeft(var7 ^ 1902250036, 8);
                            }

                            var9 += 5;
                            continue;
                        }
                    }
                    break;
                case 7:
                    if (var9 == -283142177) {
                        int var10000 = (Integer.rotateRight(1677845311 ^ var7, 15) - 546841564) * 1677845311;
                        var8 = Integer.rotateLeft(var7 ^ 1289027, 8) + -1265837199 - -1265837199;
                        var10000 = (Integer.rotateRight(1498999219 ^ var7, 14) + -702419992) * 1498999219;
                        var8 = Integer.rotateLeft(var7 ^ 1902250036, 8) + 1459745137 - 1459745137;
                        var9 += 3;
                        continue;
                    }
            }

            int var77 = (Integer.rotateLeft(2096253617 ^ var7, 18) + 632597162) * 2096253617;
            var77 = (int)(-4737535517378942129L ^ var7 ^ 3776412436009636176L);
            var8 = Integer.rotateLeft(var7 ^ 1902250036, 8) ^ 1128281575 ^ 1128281575;
        }
    }

    private void id_1279(Cls_021 var1) {
        int var8 = 317751320;
        var8 = Integer.rotateLeft(var8 * -158203177, 4) ^ 257229269;
        var8 = System.identityHashCode(this) ^ var8;
        var8 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var8;
        int var9 = var8 ^ -351928076;
        if ((var9 ^ var8) != -351928076) {
            int var10000 = (-101285652 ^ var8) + -686446428;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (mc.field_1724 != null && mc.field_1687 != null) {
            float var2 = this.id_1271.id_0175();
            if (this.id_1272.id_0179()) {
                if (mc.field_1755 != null) {
                    var2 += Float.intBitsToFloat(1812880247 ^ 785537911);
                } else if (mc.field_1724.method_5624()) {
                    var2 += Float.intBitsToFloat(Integer.rotateLeft(-1411383111 ^ -1410842951, 11));
                } else if (mc.field_1724.method_18798().method_37268() > Double.longBitsToDouble(-6186631772661848221L ^ -7677290035562295649L)) {
                    var2 += Float.intBitsToFloat(Integer.reverse(-1786759402) ^ 698089897);
                }
            }

            int var3 = mc.method_22683().method_4486();
            int var4 = mc.method_22683().method_4502();
            float var5 = Math.min(var3, var4) / 2.0F - this.Cls_693.id_0175() / 2.0F - Float.intBitsToFloat(-1700422885 + -1501928219);
            var2 = Math.min(var2, var5);
            this.UpwardPearlModule = this.UpwardPearlModule + (var2 - this.UpwardPearlModule) * Float.intBitsToFloat(949854307 - -86977642);

            for (class_1657 var7 : mc.field_1687.method_18456()) {
                if (!var7.equals(mc.field_1724)) {
                    this.id_1292(var1.id_0821(), var7, var7.method_23317(), var7.method_23321(), this.NoClipModule.id_0337());
                }
            }
        }
    }

    public void id_1293(Cls_721 var1, float var2, float var3, float var4, Cls_349 var5, boolean var6) {
        float var7 = var4 + 8.0F;
        class_2960 var8 = var6 ? id_1277 : id_1276;
        Cls_097.id_1298(var1.method_51448(), var8, var2 - var7 / 2.0F, var3, var7, var7, var5);
    }

    private static float id_1285(Float var0) {
        int var1 = 559244784;
        var1 = Integer.rotateLeft(var1 * -108674503, 28) ^ 249852756;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1426997571;
        if ((var2 ^ var1) != -1426997571) {
            int var10000 = (-1952130227 ^ var1) + -105351987;
        }

        return var0;
    }

    private static double id_1296(class_746 var0) {
        int var1 = 493727470;
        var1 = Integer.rotateLeft(var1 * 1703103329, 13) ^ 1614506486;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -324218793;
        if ((var2 ^ var1) != -324218793) {
            int var10000 = (-238977351 ^ var1) - -553647624;
        }

        return var0.method_23317();
    }

    private static String id_1299(String var0, int var1, int var2, int var3) {
        int var6 = -1174592789;
        var6 = Integer.rotateLeft(var6 * 1487153107, 14) ^ -2039603770;
        var6 = var2 ^ var6;
        int var7 = var6 ^ 1503434598;
        if ((var7 ^ var6) != 1503434598) {
            int var10000 = (-530467443 ^ var6) + 817576246;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 1959881066 ^ var2 - var5) + id_1281, 9) ^ id_1280 + var5 * -956007245);
        }

        return new String(var4);
    }

    private static String[] id_1291(String var0) {
        int var5 = 922439313;
        var5 = Integer.rotateLeft(var5 * 1281442325, 21) ^ -1981618899;
        int var6 = var5 ^ -793280822;
        if ((var6 ^ var5) != -793280822) {
            int var10000 = (-431214501 ^ var5) + -1576742353;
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

    private static Float id_1286(float var0) {
        int var1 = id_1288.id_1289(-308162287);
        int var2 = var1 ^ -1036270480;
        if ((var2 ^ var1) != -1036270480) {
            int var10000 = Integer.rotateLeft(798627169 ^ var1, 8) + -939117062;
            var10000 = (int)(-1357629283172553905L ^ var1 ^ -8374299358635985024L);
        }

        return var0;
    }

    private static CallSite o5kufvwybcn(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ go5y6j756 ^ var1.hashCode()) + var5 + xh8ewht7 + var8 ^ go5y6j756, 22) + xh8ewht7);
            }

            String[] var9 = ivabyl0y3z5eq(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[1], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[2], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[2], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] ivabyl0y3z5eq(String var0) {
        return var0.split("\u0003\u0010", -1);
    }

    private static double id_1297(long var0) {
        int var2 = -327536687;
        var2 = Integer.rotateLeft(var2 * 1241569329, 9) ^ -490289816;
        var2 = (int)var0 ^ var2;
        int var3 = var2 ^ 218240331;
        if ((var3 ^ var2) != 218240331) {
            int var10000 = (-512214374 ^ var2) + -312261784;
        }

        return Double.longBitsToDouble(var0);
    }
}
