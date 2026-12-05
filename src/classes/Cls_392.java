package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.Map.Entry;
import java.util.stream.Stream;
import net.minecraft.class_1074;
import net.minecraft.class_124;
import net.minecraft.class_1291;
import net.minecraft.class_1293;
import net.minecraft.class_1297;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1541;
import net.minecraft.class_1542;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1887;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_268;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_640;
import net.minecraft.class_6880;
import net.minecraft.class_9288;
import net.minecraft.class_9304;
import net.minecraft.class_9334;
import org.joml.Vector2f;
import us.movy.moondlc.mixin.client.accessor.IDrawContextAccessor;

public class Cls_392 implements Cls_595 {
    private static final float id_6772 = 7.1F;
    private static final float id_6773 = 6.8F;
    private static final float id_6100 = 6.8F;
    private static final float Cls_795 = 6.1F;
    private static final float id_6642 = 5.4F;
    private static final float id_6774 = 12.0F;
    private static final float id_6775 = 4.0F;
    private static final float Cls_665 = 4.0F;
    private static final float id_6776 = 8.0F;
    private static final float id_6777 = 4.0F;
    private static final float id_6778 = 0.8F;
    private static final float id_2355 = 12.8F;
    private static final float id_5147 = 2.5F;
    private static final float id_6779 = 3.5F;
    private static final float id_6780 = 3.5F;
    private static final float id_6781 = 125.0F;
    private static final float id_4342 = 47.0F;
    private static final float id_4030 = 16.0F;
    private static final float id_1801 = 13.0F;
    private static final float id_6782 = 11.0F;
    private static final float id_6783 = 0.5F;
    private static final int id_6784 = 27;
    private static Map<Object, Object> id_5106 = new java.util.concurrent.ConcurrentHashMap<>();
    private static Set<String> id_6785 = java.util.concurrent.ConcurrentHashMap.newKeySet();
    private final NametagsModule id_6786;
    private final List id_6787 = new ArrayList();
    private final List id_6788 = new ArrayList();
    private final List id_6789 = new ArrayList();
    private static final int id_6790 = 1006663791;
    private static final int id_6791 = -2074244034;
    private static final int id_5516 = -1105773141;
    private static final int id_6792 = 81948576;
    private static final int hiobxku1 = 908361223;
    private static final int dyz870qqjr = -1061452516;

    public Cls_392(NametagsModule var1) {
        this.id_6786 = var1;
    }



    private static double id_6793(class_1309 var0) {
        return -mc.field_1724.method_5739(var0);
    }

    private void id_3461(class_332 var1, float var2, List<class_1541> var3) {
        var3.sort(Comparator.comparingDouble(Cls_392::id_6794));

        for (class_1541 var5 : var3) {
            Cls_827 var6 = this.id_6795(var5, var2);
            if (var6 != null) {
                float var7 = this.id_6796(var5);
                float var8 = var6.top().x;
                float var9 = var6.top().y - 12.0F - 2.0F + this.id_6786.id_6797();
                int var10 = Math.max(0, var5.method_6969());
                String var11 = "TNT [" + var10 / 20.0F + "s]";
                float var12 = Cls_121.id_1879.id_1795(var11, 7.1F) + 8.0F;
                var1.method_51448().method_22903();
                var1.method_51448().method_46416(var8, var9, 0.0F);
                var1.method_51448().method_22905(var7, var7, 1.0F);
                this.id_6798(var1, -var12 / 2.0F, 0.0F, var12, 12.0F, false);
                Cls_121.id_1879.id_1789(var1.method_51448(), var11, -var12 / 2.0F + 4.0F, 2.1F, 7.1F, this.id_6786.Cls_744(), 0.0F);
                var1.method_51448().method_22909();
            }
        }
    }

    private static boolean id_6799() {
        int var0 = id_6800.id_6801(-888916236);
        int var1 = var0 ^ -398854449;
        if ((var1 ^ var0) != -398854449) {
            int var10000 = (Integer.rotateRight(591249467 ^ var0, 7) + 1222108768) * 591249467;
        }

        return Cls_834.id_0021();
    }

    private List id_6802(class_1657 var1) {
        ArrayList var2 = new ArrayList();

        for (class_1293 var4 : var1.method_6026()) {
            String var5 = class_1074.method_4662(((class_1291)var4.method_5579().comp_349()).method_5567(), new Object[0]);
            int var6 = var4.method_5578() + 1;
            int var7 = var4.method_5584() / 20;
            var2.add(var5 + " " + var6 + " | " + var7 / 60 + ":" + String.format("%02d", var7 % 60));
        }

        return var2;
    }

    private List Cls_018(class_1657 var1) {
        int var3 = id_6800.id_6801(-1972439514);
        var3 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var3, 2);
        int var4 = var3 ^ -481885232;
        if ((var4 ^ var3) != -481885232) {
            int var10000 = (Integer.rotateRight(1764357622 ^ var3, 16) - -1066244091) * 1764357623;
        }

        ArrayList var2 = new ArrayList();
        if (!this.id_6786.id_2108()) {
            return var2;
        }

        this.id_6803(var2, var1.method_6047());
        this.id_6803(var2, var1.method_6079());
        return var2;
    }

    private List id_6804(Cls_748 var1) {
        try {
            int var5 = 1892639160;
            var5 = Integer.rotateLeft(var5 * 1785693141, 7) ^ 949529755;
            var5 = System.identityHashCode(this) ^ var5;
            var5 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var5, 11);
            int var6 = var5 ^ 504293441;
            if ((var6 ^ var5) != 504293441) {
                int var10000 = (1858177529 ^ var5) - 228334561;
            }

            if ((874 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var7) {
            throw null;
        }

        if (!id_6799()) {
            id_6805();
            throw null;
        }

        if (this.id_6786.id_6806() && var1.id_6807.size() == 1) {
            class_1799 var2 = ((class_1542)var1.id_6807.get(0)).method_6983();
            class_9288 var3 = (class_9288)var2.method_57824(class_9334.field_49622);
            if (var3 == null) {
                return List.of();
            }

            List var4 = id_6808(var3).toList();
            return var4.isEmpty() ? Cls_527() : var4;
        } else {
            return id_6165();
        }
    }

    private void id_6809(class_332 var1, List var2, float var3, float var4, boolean var5) {
        for (int var6 = 0; var6 < var2.size(); var6++) {
            class_1799 var7 = (class_1799)var2.get(var6);
            float var8 = var3 + var6 * 16.3F;
            this.Cls_318(var1, var7, var8, var4, 0.8F);
            if (this.id_6786.id_3442()) {
                List var9 = this.id_6810(var7);
                if (!var9.isEmpty()) {
                    float var10 = var5 ? var4 - this.id_6811(var9.size()) - 1.0F : var4 + 12.8F + 1.0F;
                    this.id_6812(var1, var9, var8 + 6.4F, var10);
                }
            }
        }
    }

    private float id_6813(List<String> var1) {
        try {
            int var5 = -2017140391;
            var5 = Integer.rotateLeft(var5 * 1731279845, 16) ^ -508628588;
            var5 = Integer.rotateRight(System.identityHashCode(this) ^ var5, 24);
            var5 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var5, 4);
            int var6 = var5 ^ 61717969;
            if ((var6 ^ var5) != 61717969) {
                int var10000 = (-2073469816 ^ var5) + 1763567304;
            }

            if ((797 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var7) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        float var2 = 0.0F;

        for (String var4 : var1) {
            var2 = Math.max(var2, Cls_121.id_1890.id_1795(var4, Float.intBitsToFloat(Integer.rotateLeft(-1072080758 ^ -159433190, 26))));
        }

        return var2;
    }

    private Cls_630 id_6814(class_1657 var1) {
        try {
            int var6 = -2084017374;
            var6 = Integer.rotateLeft(var6 * -495980415, 21) ^ -2069881276;
            var6 = Integer.rotateRight(System.identityHashCode(this) ^ var6, 12);
            var6 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var6;
            int var7 = var6 ^ -1559310544;
            if ((var7 ^ var6) != -1559310544) {
                int var10000 = (549889042 ^ var6) - -45528069;
            }

            if ((551 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        ArrayList var2 = new ArrayList();
        boolean var3 = id_1755(this.id_6786, var1);
        String var4 = id_6815(this, var1);
        if (this.id_6786.id_6816()) {
            var2.add(new id_6817(var4, Cls_121.id_1879, Float.intBitsToFloat(1435516886 ^ 359861477), var3 ? id_6818() : id_6819()));
        }

        if (this.id_6786.id_6820()) {
            id_6821(this, var2, var1);
        }

        if (this.id_6786.id_1524()) {
            this.id_6822(var2);
            var2.add(
                new id_6817(
                    String.format("%.1fm", mc.field_1724.method_5739(var1)), Cls_121.id_1890, Float.intBitsToFloat(Integer.reverse(615385218) ^ 30010558), Cls_217.id_1880()
                )
            );
        }

        if (this.id_6786.id_5996()) {
            int var5 = id_6823(this, var1);
            if (var5 >= 0) {
                this.id_6822(var2);
                var2.add(new id_6817(var5 + " ms", Cls_121.id_1890, Float.intBitsToFloat(1489810606 ^ 404041012), Cls_217.id_1880()));
            }
        }

        if (id_5405(this.id_6786)) {
            String var9 = this.id_5826(var1);
            if (!var9.isBlank()) {
                this.id_6822(var2);
                var2.add(new id_6817(var9, Cls_121.id_1890, Float.intBitsToFloat(Integer.rotateLeft(729494058 ^ -407379924, 21)), this.id_6786.Cls_744()));
            }
        }

        if (var2.isEmpty()) {
            var2.add(new id_6817(var4, Cls_121.id_1879, Float.intBitsToFloat(Integer.rotateLeft(2032180700 ^ 524845498, 11)), id_6824()));
        }

        return new Cls_630(var2, this.id_6825(var2));
    }

    private static ProtectModule id_4927() {
        int var0 = 663836065;
        var0 = Integer.rotateLeft(var0 * 280932547, 12) ^ 2143018958;
        int var1 = var0 ^ -1059219538;
        if ((var1 ^ var0) != -1059219538) {
            int var10000 = (-414399985 ^ var0) + 558461922;
        }

        return ProtectModule.id_1095();
    }

    private String id_6826(String var1, int var2) {
        int var10 = -1269887317;
        var10 = Integer.rotateLeft(var10 * 2051608241, 20) ^ 2139566474;
        var10 = System.identityHashCode(this) ^ var10;
        var10 = Integer.rotateLeft(var2 ^ var10, 27);
        int var11 = var10 ^ -1719838562;
        if ((var11 ^ var10) != -1719838562) {
            int var10000 = (758273589 ^ var10) + -1324086755;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        String var3 = var1.toLowerCase();
        if (var3.contains("protection")) {
            return "Prot " + var2;
        }

        if (var3.contains("sharpness")) {
            return "Shr " + var2;
        }

        if (var3.contains("efficiency")) {
            return "Eff " + var2;
        }

        if (var3.contains("unbreaking")) {
            return "Unb " + var2;
        }

        if (var3.contains("power")) {
            return "Pow " + var2;
        }

        if (var3.contains("thorns")) {
            return "Thr " + var2;
        }

        if (var3.contains("mending")) {
            return "Mend " + var2;
        }

        if (var3.contains("fire aspect")) {
            return "Fire " + var2;
        }

        if (var3.contains("knockback")) {
            return "Kb " + var2;
        }

        String[] var4 = var1.split("\\s+");
        StringBuilder var5 = new StringBuilder();

        for (String var9 : var4) {
            if (!var9.isEmpty()) {
                var5.append(Character.toUpperCase(var9.charAt(0)));
            }

            if (var5.length() >= 3) {
                break;
            }
        }

        if (var5.isEmpty()) {
            var5.append(var1, 0, Math.min(3, var1.length()));
        }

        return var5 + " " + var2;
    }

    private Color Cls_338(class_1309 var1) {
        float var2 = 0.0F;
        float var3 = 0.0F;
        int var4 = 0;
        int var5 = 0;
        Color var6 = null;
        int var9 = 0;
        int var7 = 284121523;
        var7 = Integer.rotateLeft(var7 * -1644409601, 6) ^ 157963558;
        var7 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var7;
        int var8 = (int)(Integer.reverse(var7 ^ -364494709 ^ 620719380) ^ -1572665760837069788L ^ -1572665760837069788L);

        while (true) {
            switch (Integer.reverse(var8) ^ var7 ^ 620719380) {
                case -2081043536:
                    int var67 = (Integer.rotateRight(660432190 ^ var7, 7) - -928194115) * 660432191;

                    try {
                        var9++;
                        if ((8405769178245164145L ^ var7 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var8 = (int)(Integer.reverse(var7 ^ -364494709 ^ 620719380) ^ 6007433385385978982L ^ 6007433385385978982L);
                    } catch (UnsupportedOperationException var13) {
                        var8 = Integer.reverse(var7 ^ -364494709 ^ 620719380);
                    }

                    var9 -= 4;
                    break;
                case -2072358261:
                    int var65 = Integer.rotateRight(960745899 ^ var7, 10) + -208403728;
                    var8 = Integer.reverse(Integer.reverse(Integer.reverse(var7 ^ -1013602984 ^ 620719380)));
                    var65 = Integer.rotateLeft(-803357620 ^ var7, 13) - 938962031;

                    try {
                        if ((-3072684711134208733L ^ var7 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var8 = Integer.reverse(Integer.reverse(Integer.reverse(var7 ^ -364494709 ^ 620719380)));
                    } catch (ArithmeticException var12) {
                        var8 = Integer.reverse(var7 ^ -364494709 ^ 620719380) ^ -2126680137 ^ -2126680137;
                    }

                    var9 -= 5;
                    break;
                case -1700802537:
                    int var62 = (Integer.rotateLeft(-1462260939 ^ var7, 8) - 1987795622) * -1462260939;
                    var62 = (int)(7666539473254280015L ^ var7 ^ -621352600117610213L);
                    var8 = Integer.reverse(var7 ^ -157293165 ^ 620719380);
                    var62 = (Integer.rotateRight(1037330866 ^ var7, 10) + -2129237047) * 1037330867;
                    var8 = (int)(Integer.reverse(var7 ^ -364494709 ^ 620719380) ^ 1667831541118120379L ^ 1667831541118120379L);
                    var9 += 5;
                    break;
                case -1130013678:
                    int var59 = (Integer.rotateLeft(1735091829 ^ var7, 15) - -1973483674) * 1735091829;
                    var59 = (int)(-6495940775273764017L ^ var7 ^ 7917472293376812642L);
                    var8 = Integer.reverse(Integer.reverse(Integer.reverse(var7 ^ -414500150 ^ 620719380)));
                    var59 = (Integer.rotateRight(-1454733953 ^ var7, 8) - -2073835108) * -1454733953;

                    try {
                        var9 -= 3;
                        if ((226678316449735391L ^ var7 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var8 = Integer.reverse(var7 ^ -364494709 ^ 620719380) + -855147368 - -855147368;
                    } catch (IllegalStateException var14) {
                        var8 = Integer.reverse(var7 ^ -364494709 ^ 620719380) ^ 1420201287 ^ 1420201287;
                    }
                    break;
                case -879800906:
                    int var57 = (Integer.rotateRight(981612126 ^ var7, 10) - 438449309) * 981612127;
                    var8 = Integer.reverse(var7 ^ 893411949 ^ 620719380);
                    var57 = Integer.rotateLeft(1489375616 ^ var7, 14) + -1000751685;
                    var8 = Integer.reverse(Integer.reverse(Integer.reverse(var7 ^ -364494709 ^ 620719380)));
                    var9--;
                    break;
                case -364494709:
                    int var54 = Integer.rotateRight(-365997021 ^ var7, 16) + 1612238712;
                    if (Cls_834.id_0021()) {
                        try {
                            var9 -= 2;
                            if ((-8804358418503257171L ^ var7 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var8 = Integer.reverse(var7 ^ -313305141 ^ 620719380);
                        } catch (ArithmeticException var15) {
                            var8 = Integer.reverse(Integer.reverse(Integer.reverse(var7 ^ -313305141 ^ 620719380)));
                        }

                        var9 += 4;
                    } else {
                        var54 = (int)(-6598643498153550182L ^ var7 ^ 3176980060122047752L);
                        var8 = Integer.reverse(var7 ^ -1281565908 ^ 620719380) ^ 1912640328 ^ 1912640328;
                        var54 = (int)(7352739600620854018L ^ var7 ^ -6477472194084249147L);
                        var8 = Integer.reverse(Integer.reverse(Integer.reverse(var7 ^ -171647412 ^ 620719380)));
                    }
                    break;
                case -339768218:
                    int var52 = (Integer.rotateRight(-1891205481 ^ var7, 4) - 1575416708) * -1891205481;
                    var8 = Integer.reverse(var7 ^ -1600876683 ^ 620719380) + 261454699 - 261454699;
                    var52 = (Integer.rotateRight(-1892801645 ^ var7, 4) + 1525935624) * -1892801645;

                    try {
                        if ((3030775852210159991L ^ var7 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var8 = Integer.reverse(Integer.reverse(Integer.reverse(var7 ^ -364494709 ^ 620719380)));
                    } catch (ArithmeticException var10) {
                        var8 = Integer.reverse(var7 ^ -364494709 ^ 620719380);
                    }

                    var9 -= 5;
                    break;
                case -337769720:
                    int var48 = Integer.rotateRight(-1653078362 ^ var7, 6) - 367422805;
                    var8 = Integer.reverse(var7 ^ -1947214239 ^ 620719380);
                    var48 = Integer.rotateRight(1139297643 ^ var7, 11) + 1031733040;
                    var48 = (int)(-9085800711258990240L ^ var7 ^ 9059094446022766080L);
                    var8 = Integer.reverse(Integer.reverse(Integer.reverse(var7 ^ 418144854 ^ 620719380)));
                    var48 = (int)(-5307254046324818541L ^ var7 ^ 5499023409922752864L);
                    var8 = Integer.reverse(var7 ^ -364494709 ^ 620719380);
                    break;
                case -313305141:
                    int var45 = (Integer.rotateLeft(921598488 ^ var7, 9) + -1421973469) * 921598489;
                    var2 = Math.max(1.0F, var1.method_6063());
                    var3 = class_3532.method_15363(var1.method_6032() / var2, 0.0F, 1.0F);
                    var4 = Math.round(Float.intBitsToFloat(-1584159531 ^ -487807787) * (1.0F - var3));
                    var5 = Math.round(
                        Float.intBitsToFloat(-38573988 ^ -1086101412) + Float.intBitsToFloat(Integer.rotateLeft(1149121068 ^ 1421865516, 2)) * var3
                    );
                    var6 = new Color(var4, var5, -135071004 ^ -135071060, Integer.reverse(1370380150) ^ 1860859253);
                    var8 = Integer.reverse(var7 ^ 1382405935 ^ 620719380);
                    var45 = Integer.rotateLeft(120388265 ^ var7, 3) + -489686606;
                    var45 = (int)(-4206832006617306289L ^ var7 ^ 6077751845595916013L);
                    var8 = Integer.reverse(var7 ^ 462593560 ^ 620719380);
                    var9 += 5;
                    break;
                case -171647412:
                    int var43 = (Integer.rotateLeft(-986183843 ^ var7, 11) - -433683586) * -986183843;
                    var43 = (int)(543432935501785935L ^ var7 ^ -5786981372711558460L);
                    Cls_834.id_0022();
                    throw null;
                case 123203560:
                    int var40 = (Integer.rotateRight(-224904806 ^ var7, 17) + 1691130081) * -224904805;
                    var40 = (int)(6811139308912716008L ^ var7 ^ -915829063502327587L);
                    var8 = Integer.reverse(var7 ^ 1678998579 ^ 620719380) ^ -1925981687 ^ -1925981687;
                    var40 = (int)(6594857935340057239L ^ var7 ^ -5349426934687655206L);
                    var8 = Integer.reverse(Integer.reverse(Integer.reverse(var7 ^ -364494709 ^ 620719380)));
                    var9 += 5;
                    break;
                case 462593560:
                    return var6;
                case 1472812042:
                    int var38 = (Integer.rotateLeft(-1005404911 ^ var7, 11) + -1029536694) * -1005404911;
                    var38 = (int)(477402640869026639L ^ var7 ^ -2654727831875379055L);

                    try {
                        var9++;
                        if ((4298504666597492991L ^ var7 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var8 = Integer.reverse(Integer.reverse(Integer.reverse(var7 ^ -364494709 ^ 620719380)));
                    } catch (UnsupportedOperationException var11) {
                        var8 = Integer.reverse(var7 ^ -364494709 ^ 620719380) + 349703286 - 349703286;
                    }
                    break;
                case 1594605731:
                    int var36 = (Integer.rotateRight(1864066963 ^ var7, 16) + 2024745480) * 1864066963;
                    var8 = Integer.reverse(var7 ^ 1697695730 ^ 620719380);
                    var36 = Integer.rotateLeft(674914880 ^ var7, 8) + -479230725;
                    var8 = (int)(Integer.reverse(var7 ^ -364494709 ^ 620719380) ^ 1729232196511800574L ^ 1729232196511800574L);
                    break;
                case 1766684117:
                    int var34 = Integer.rotateLeft(649169184 ^ var7, 7) + -1277347301;
                    var8 = Integer.reverse(var7 ^ 1158025540 ^ 620719380) + 110003551 - 110003551;
                    var34 = (Integer.rotateLeft(-1194175952 ^ var7, 10) + 1708495627) * -1194175951;
                    var8 = Integer.reverse(var7 ^ -364494709 ^ 620719380) + 629642629 - 629642629;
                    var9++;
                    break;
                default:
                    int var10000 = (Integer.rotateRight(-56253609 ^ var7, 18) - -1670617404) * -56253609;
                    var8 = Integer.reverse(var7 ^ -364494709 ^ 620719380) ^ 1140901214 ^ 1140901214;
            }
        }
    }

    private float id_6827(int var1) {
        int var2 = -30094466;
        var2 = Integer.rotateLeft(var2 * 539777927, 18) ^ -1299778209;
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 12);
        int var3 = var2 ^ -1482238810;
        if ((var3 ^ var2) != -1482238810) {
            int var10000 = (1502748632 ^ var2) - 1513292184;
        }

        return var1 * Float.intBitsToFloat(-956533490 - -2052085695) + Math.max(0, var1 - 1) * Float.intBitsToFloat(-1380000018 + -1834933998);
    }

    private static Color id_6638(Cls_392 var0, class_1309 var1) {
        int var2 = -1949543635;
        var2 = Integer.rotateLeft(var2 * -1584481491, 16) ^ -725431179;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -1605075988;
        if ((var3 ^ var2) != -1605075988) {
            int var10000 = (731392193 ^ var2) + -1922290932;
        }

        return var0.Cls_338(var1);
    }

    private static List id_6165() {
        int var0 = 1215937248;
        var0 = Integer.rotateLeft(var0 * -112753521, 14) ^ -1914089079;
        int var1 = var0 ^ -1540187943;
        if ((var1 ^ var0) != -1540187943) {
            int var10000 = (-330620359 ^ var0) + 1317141641;
        }

        return List.of();
    }

    private List id_6828(class_1657 var1) {
        int var3 = id_6800.id_6801(-471831083);
        var3 = System.identityHashCode(this) ^ var3;
        int var4 = var3 ^ 2108943153;
        if ((var4 ^ var3) != 2108943153) {
            int var10000 = Integer.rotateLeft(-1638693148 ^ var3, 6) - 813364439;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        ArrayList var2 = new ArrayList();
        if (!this.id_6786.id_6829()) {
            return var2;
        }

        this.id_6803(var2, var1.method_6118(class_1304.field_6169));
        this.id_6803(var2, var1.method_6118(class_1304.field_6174));
        this.id_6803(var2, var1.method_6118(class_1304.field_6172));
        this.id_6803(var2, var1.method_6118(class_1304.field_6166));
        return var2;
    }

    private void Cls_318(class_332 var1, class_1799 var2, float var3, float var4, float var5) {
        var1.method_51448().method_22903();
        var1.method_51448().method_46416(var3, var4, 0.0F);
        var1.method_51448().method_22905(var5, var5, 1.0F);
        var1.method_51427(var2, 0, 0);
        var1.method_51431(mc.field_1772, var2, 0, 0);
        ((IDrawContextAccessor)var1).callDrawItemBar(var2, 0, 0);
        ((IDrawContextAccessor)var1).callDrawCooldownProgress(var2, 0, 0);
        var1.method_51448().method_22909();
    }

    public void id_6830(class_332 var1, float var2) {
        if (mc.field_1687 != null && mc.field_1724 != null) {
            boolean var3 = this.id_6786.id_6831.id_0524("TNT");
            boolean var4 = this.id_6786.id_6832();
            this.id_6833(var3, var4);
            Cls_602.id_1060();

            try {
                this.id_6834(var1, var2, this.id_6787);
                if (var3) {
                    this.id_3461(var1, var2, this.id_6788);
                }

                if (var4) {
                    this.id_6835(var1, this.id_6789);
                }
            } finally {
                Cls_602.id_1061();
            }
        }
    }

    private void id_6836(class_332 var1, List<id_6817> var2, float var3, float var4) {
        float var5 = var3;

        for (id_6817 var7 : var2) {
            var7.id_6837.id_1789(var1.method_51448(), var7.id_6838, var5, var4, var7.id_6839, var7.id_3490, 0.0F);
            var5 += var7.id_6837.id_1795(var7.id_6838, var7.id_6839);
        }
    }

    private void id_6812(class_332 var1, List var2, float var3, float var4) {
        this.id_6785(var1, var2, var3, var4, true);
    }

    private static int id_6840(class_1799 var0) {
        int var1 = 115653880;
        var1 = Integer.rotateLeft(var1 * 1660023145, 12) ^ 146455304;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -191281716;
        if ((var2 ^ var1) != -191281716) {
            int var10000 = (-226625228 ^ var1) + 1262354103;
        }

        return var0.method_7947();
    }

    private boolean id_6841(String var1) {
        try {
            int var4 = -1184085629;
            var4 = Integer.rotateLeft(var4 * 299623613, 16) ^ -744086764;
            var4 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var4, 12);
            int var5 = var4 ^ 78189173;
            if ((var5 ^ var4) != 78189173) {
                int var10000 = (-1111139338 ^ var4) + -460587292;
            }

            if ((357 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var6) {
            throw null;
        }

        for (String var3 : id_6785) {
            if (var1.contains(var3)) {
                return true;
            }
        }

        return false;
    }

    private static void id_5108(Cls_392 var0, List var1) {
        int var2 = 1295966043;
        var2 = Integer.rotateLeft(var2 * -1403331063, 16) ^ 36355778;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 11);
        int var3 = var2 ^ 1862791082;
        if ((var3 ^ var2) != 1862791082) {
            int var10000 = (574173425 ^ var2) + -264590608;
        }

        var0.id_6822(var1);
    }

    private static String id_6815(Cls_392 var0, class_1657 var1) {
        int var2 = 169618616;
        var2 = Integer.rotateLeft(var2 * 529977423, 14) ^ 1153766684;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 194821471;
        if ((var3 ^ var2) != 194821471) {
            int var10000 = (25203175 ^ var2) + -779813291;
        }

        return var0.id_6842(var1);
    }

    private static float Cls_202(class_1309 var0) {
        int var1 = -1652827267;
        var1 = Integer.rotateLeft(var1 * 451562091, 8) ^ -823799195;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 2132081615;
        if ((var2 ^ var1) != 2132081615) {
            int var10000 = (-496033614 ^ var1) + 1185647556;
        }

        return var0.method_6067();
    }

    private static boolean id_5405(NametagsModule var0) {
        int var1 = -2008519875;
        var1 = Integer.rotateLeft(var1 * 743050435, 26) ^ -142487021;
        int var2 = var1 ^ -1365804995;
        if ((var2 ^ var1) != -1365804995) {
            int var10000 = (652153600 ^ var1) + -79669669;
        }

        return var0.id_6843();
    }

    private static boolean id_3617(String var0) {
        int var1 = 933699806;
        var1 = Integer.rotateLeft(var1 * -93689927, 14) ^ -566063300;
        int var2 = var1 ^ -1787612634;
        if ((var2 ^ var1) != -1787612634) {
            int var10000 = (-1563159816 ^ var1) + -1134136146;
        }

        return var0.isBlank();
    }

    private static CallSite xxoitqwmc1big(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ hiobxku1 ^ var1.hashCode() ^ var5 + dyz870qqjr ^ var8 * 198255533 ^ hiobxku1, 14) ^ dyz870qqjr
                );
            }

            String[] var9 = rsvfid451v(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[0], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[0], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private Cls_748 id_1071(List<class_1542> var1) {
        double var2 = 0.0;
        double var4 = 0.0;
        double var6 = 0.0;

        for (class_1542 var9 : var1) {
            var2 += var9.method_23317();
            var4 += var9.method_23318() + var9.method_5829().method_17940() + 0.5;
            var6 += var9.method_23321();
        }

        int var12 = var1.size();
        class_243 var13 = new class_243(var2 / var12, var4 / var12, var6 / var12);
        double var10 = mc.field_1724 != null ? mc.field_1724.method_19538().method_1022(var13) : 0.0;
        return new Cls_748(var1, var13, var10);
    }

    private void id_6844(class_332 var1, List<String> var2, float var3, float var4) {
        float var5 = var4;

        for (String var7 : var2) {
            float var8 = Cls_121.id_1890.id_1795(var7, 5.4F);
            Cls_121.id_1890.id_1789(var1.method_51448(), var7, var3 - var8, var5, 5.4F, Cls_217.id_1880(), 0.0F);
            var5 += 6.2000003F;
        }
    }

    private void id_6785(class_332 var1, List<String> var2, float var3, float var4, boolean var5) {
        float var6 = var4;

        for (String var8 : var2) {
            float var9 = Cls_121.id_1890.id_1795(var8, 5.4F);
            float var10 = var5 ? var3 - var9 / 2.0F : var3;
            Cls_121.id_1890.id_1789(var1.method_51448(), var8, var10, var6, 5.4F, Cls_217.id_1880(), 0.0F);
            var6 += 6.2000003F;
        }
    }

    private List id_6845(class_1309 var1) {
        int var4 = 1818898748;
        var4 = Integer.rotateLeft(var4 * 1206840517, 8) ^ 504668212;
        var4 = System.identityHashCode(this) ^ var4;
        int var5 = var4 ^ 1034507191;
        if ((var5 ^ var4) != 1034507191) {
            int var10000 = (1371759243 ^ var4) + -1333583102;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        ArrayList var2 = new ArrayList();
        String var3 = this.id_6846(class_124.method_539(var1.method_5476().getString()));
        if ((var3 == null || id_3617(var3)) && this.id_6786.id_6816()) {
            var3 = id_6847(var1).getString();
        }

        if (Cls_029(this.id_6786) && var3 != null && !var3.isBlank()) {
            var2.add(new id_6817(var3, Cls_121.id_1879, Float.intBitsToFloat(315911667 - -772719936), Cls_217.id_1880()));
        }

        if (id_6848(this.id_6786)) {
            if (!var2.isEmpty()) {
                var2.add(new id_6817(" [", Cls_121.id_1890, Float.intBitsToFloat(1603000848 - 514998390), id_6849()));
            } else {
                var2.add(
                    new id_6817(
                        id_6850("㨉", id_6851(1362723959) ^ 784750195, 908460536 ^ -730668533, Integer.reverse(-1736455975) ^ -576468608),
                        Cls_121.id_1890,
                        Float.intBitsToFloat(-1156541579 + -2050423259),
                        Cls_217.id_1872()
                    )
                );
            }

            var2.add(
                new id_6817(
                    String.valueOf(Math.max(0, id_6852(var1.method_6032()))),
                    Cls_121.id_1879,
                    Float.intBitsToFloat(Integer.reverse(-181902893) ^ -1956672203),
                    this.Cls_338(var1)
                )
            );
            if (this.id_6786.id_0476() && var1.method_6067() > 0.0F) {
                var2.add(
                    new id_6817(
                        "+" + Math.round(Cls_202(var1)),
                        Cls_121.id_1890,
                        Float.intBitsToFloat(-890632326 + 1978634784),
                        new Color(-295486479 ^ -295486706, 1922219110 - 1922218911, Integer.rotateLeft(1025432331 ^ -1256269045, 7), -2012077135 ^ -2012077234)
                    )
                );
            }

            var2.add(new id_6817("]", Cls_121.id_1890, Float.intBitsToFloat(345212635 - -742789823), id_6853()));
        }

        return var2;
    }

    private void id_6835(class_332 var1, List var2) {
        List<Cls_748> var3 = this.id_6854(var2);
        var3.sort(Comparator.comparingDouble(Cls_392::id_6855));

        for (Cls_748 var5 : var3) {
            Vector2f var6 = Cls_602.FlameHandsModule(var5.id_6856);
            if (var6.x != 3.4028235E38F && var6.y != 3.4028235E38F) {
                float var7 = class_3532.method_15363(1.0F - (float)var5.id_6857 / 20.0F, 0.5F, 1.0F) * this.id_6786.id_6858();
                List<String> var8 = this.id_6859(var5);
                if (!var8.isEmpty()) {
                    float var9 = this.id_6813(var8) + 8.0F;
                    float var10 = 8.0F + var8.size() * 8.0F;
                    List var11 = this.id_6804(var5);
                    var1.method_51448().method_22903();
                    var1.method_51448().method_46416(var6.x, var6.y + this.id_6786.id_6797(), 0.0F);
                    var1.method_51448().method_22905(var7, var7, 1.0F);
                    float var12 = 0.0F;
                    if (!var11.isEmpty()) {
                        var12 = 52.0F;
                        this.id_6860(var1, var11, -62.5F, -var12);
                    }

                    if (this.id_6786.Cls_402()) {
                        this.id_6861(var1, -var9 / 2.0F, 0.0F, var9, var10);
                    }

                    float var13 = 4.0F;

                    for (String var15 : var8) {
                        float var16 = Cls_121.id_1890.id_1795(var15, 6.8F);
                        Cls_121.id_1890.id_1789(var1.method_51448(), var15, -var16 / 2.0F, var13, 6.8F, Cls_217.id_1880(), 0.0F);
                        var13 += 8.0F;
                    }

                    var1.method_51448().method_22909();
                }
            }
        }
    }

    private static double id_6855(Cls_748 var0) {
        return -var0.id_6857;
    }

    private void id_6861(class_332 var1, float var2, float var3, float var4, float var5) {
        if (this.id_6786.id_6862.id_0195()) {
            Cls_058.id_1193.id_6863(var1.method_51448(), var2, var3, var4, var5, 4.0F, new Color(0, 0, 0, 130), 0.85F);
        }

        Cls_058.id_1192.id_1790(var1.method_51448(), var2, var3, var4, var5, 4.0F, this.id_6786.id_6864());
    }

    private List<Cls_748> id_6854(List<class_1542> var1) {
        if (!this.id_6786.id_6865()) {
            ArrayList var11 = new ArrayList();

            for (class_1542 var13 : var1) {
                var11.add(this.id_1071(List.of(var13)));
            }

            return var11;
        } else {
            ArrayList var2 = new ArrayList();
            HashSet var3 = new HashSet();

            for (class_1542 var5 : var1) {
                if (var3.add(var5.method_5628())) {
                    ArrayList var6 = new ArrayList();
                    ArrayDeque var7 = new ArrayDeque();
                    var7.add(var5);
                    var6.add(var5);

                    while (!var7.isEmpty()) {
                        class_1542 var8 = (class_1542)var7.poll();

                        for (class_1542 var10 : var1) {
                            if (!var3.contains(var10.method_5628()) && var8.method_5858(var10) <= 1.0) {
                                var3.add(var10.method_5628());
                                var6.add(var10);
                                var7.add(var10);
                            }
                        }
                    }

                    var2.add(this.id_1071(var6));
                }
            }

            return var2;
        }
    }

    private void id_6866(class_332 var1, class_1657 var2, float var3, float var4) {
        float var5 = var4;

        for (class_1293 var7 : var2.method_6026()) {
            String var8 = class_1074.method_4662(((class_1291)var7.method_5579().comp_349()).method_5567(), new Object[0]);
            int var9 = var7.method_5578() + 1;
            int var10 = var7.method_5584() / 20;
            String var11 = var8 + " " + var9 + " | " + var10 / 60 + ":" + String.format("%02d", var10 % 60);
            float var12 = Cls_121.id_1890.id_1795(var11, 6.1F);
            Cls_121.id_1890.id_1789(var1.method_51448(), var11, var3 - var12 / 2.0F, var5, 6.1F, Cls_217.id_1880(), 0.0F);
            var5 += 7.5F;
        }
    }

    private void id_6834(class_332 var1, float var2, List<class_1309> var3) {
        var3.sort(Comparator.comparingDouble(Cls_392::id_6793));

        for (class_1309 var5 : var3) {
            Cls_827 var6 = this.id_6795(var5, var2);
            if (var6 != null) {
                if (var5 instanceof class_1657 var7) {
                    this.id_6867(var1, var7, var6);
                } else {
                    this.id_6868(var1, var5, var6);
                }
            }
        }
    }

    private void id_6833(boolean var1, boolean var2) {
        this.id_6787.clear();
        this.id_6788.clear();
        this.id_6789.clear();

        for (class_1297 var4 : mc.field_1687.method_18112()) {
            if (var4 instanceof class_1309 var5 && this.id_6786.id_6869(var5)) {
                this.id_6787.add(var5);
            }

            if (var1 && var4 instanceof class_1541 var6 && this.id_6786.id_6870(var6)) {
                this.id_6788.add(var6);
            }

            if (var2 && var4 instanceof class_1542 var7 && var7.method_5805()) {
                this.id_6789.add(var7);
            }
        }
    }

    private Cls_827 id_6795(class_1297 var1, float var2) {
        int var40 = id_6800.id_6801(-510660166);
        var40 = System.identityHashCode(this) ^ var40;
        var40 = Integer.rotateLeft(Float.floatToIntBits(var2) ^ var40, 17);
        int var41 = var40 ^ -1733451799;
        if ((var41 ^ var40) != -1733451799) {
            int var10000 = (Integer.rotateRight(2032299603 ^ var40, 18) + -1349977272) * 2032299603;
        }

        double var3 = class_3532.method_16436(var2, var1.field_6014, var1.method_23317());
        double var5 = class_3532.method_16436(var2, var1.field_6036, var1.method_23318());
        double var7 = class_3532.method_16436(var2, var1.field_5969, var1.method_23321());
        double var9 = var3 - var1.method_23317();
        double var11 = var5 - var1.method_23318();
        double var13 = var7 - var1.method_23321();
        class_238 var15 = var1.method_5829().method_989(var9, var11, var13).method_1014(Double.longBitsToDouble(4291575957058421955L ^ 300271648093573304L));
        float var16 = Float.intBitsToFloat(-292809424 + -1863062833);
        float var17 = Float.intBitsToFloat(97390064 - -2041704975);
        float var18 = Float.intBitsToFloat(1639726136 ^ -1631337529);
        float var19 = Float.intBitsToFloat(1866767042 + -1875155651);
        int var20 = 0;
        double[] var21 = new double[]{var15.field_1323, var15.field_1320};
        double[] var22 = new double[]{var15.field_1322, var15.field_1325};
        double[] var23 = new double[]{var15.field_1321, var15.field_1324};

        for (double var27 : var21) {
            for (double var32 : var22) {
                for (double var37 : var23) {
                    Vector2f var39 = Cls_602.id_1059(var27, var32, var37);
                    if (var39.x != Float.intBitsToFloat(Integer.reverse(-1207726065) ^ -1888075806)
                        && var39.y != Float.intBitsToFloat(-1743906303 ^ -411965954)) {
                        var16 = Math.min(var16, var39.x);
                        var17 = Math.min(var17, var39.y);
                        var18 = Math.max(var18, var39.x);
                        var19 = Math.max(var19, var39.y);
                        var20++;
                    }
                }
            }
        }

        if (var20 == 0) {
            return null;
        }

        Vector2f var42 = new Vector2f((var16 + var18) * Float.intBitsToFloat(-1609239237 + -1628763451), var17);
        Vector2f var43 = new Vector2f((var16 + var18) * Float.intBitsToFloat(1194740714 - 137776106), var19);
        return new Cls_827(var42, var43, var16, var17, var18, var19);
    }

    private void id_6868(class_332 var1, class_1309 var2, Cls_827 var3) {
        float var4 = this.id_6796(var2);
        float var5 = var3.top().x;
        float var6 = var3.top().y - 12.0F - 2.0F + this.id_6786.id_6797();
        List var7 = this.id_6845(var2);
        if (!var7.isEmpty()) {
            float var8 = this.id_6825(var7) + 8.0F;
            var1.method_51448().method_22903();
            var1.method_51448().method_46416(var5, var6, 0.0F);
            var1.method_51448().method_22905(var4, var4, 1.0F);
            this.id_6798(var1, -var8 / 2.0F, 0.0F, var8, 12.0F, false);
            this.id_6836(var1, var7, -var8 / 2.0F + 4.0F, 2.1F);
            var1.method_51448().method_22909();
        }
    }

    private void id_6860(class_332 var1, List var2, float var3, float var4) {
        this.id_6861(var1, var3, var4, 125.0F, 47.0F);
        float var5 = var3 + 4.0F;
        float var6 = var4 + 4.0F;
        float var7 = 117.0F;
        float var8 = 39.0F;
        Cls_058.id_1192.id_1790(var1.method_51448(), var5, var6, var7, var8, 2.5F, new Color(0, 0, 0, 75));
        Color var9 = new Color(0, 0, 0, 45);

        for (int var10 = 1; var10 < 9; var10++) {
            float var11 = var5 + var10 * 13.0F;
            Cls_058.id_1192.id_1790(var1.method_51448(), var11, var6, 0.75F, var8, 0.0F, var9);
        }

        for (int var16 = 1; var16 < 3; var16++) {
            float var18 = var6 + var16 * 13.0F;
            Cls_058.id_1192.id_1790(var1.method_51448(), var5, var18, var7, 0.75F, 0.0F, var9);
        }

        for (int var17 = 0; var17 < Math.min(var2.size(), 27); var17++) {
            class_1799 var19 = (class_1799)var2.get(var17);
            if (!var19.method_7960()) {
                int var12 = var17 % 9;
                int var13 = var17 / 9;
                float var14 = var5 + var12 * 13.0F;
                float var15 = var6 + var13 * 13.0F;
                this.Cls_318(var1, var19, var14 + 2.5F, var15 + 2.5F, 0.5F);
            }
        }
    }

    private float id_6825(List<id_6817> var1) {
        int var5 = 146827622;
        var5 = Integer.rotateLeft(var5 * -1889117439, 9) ^ -1671153029;
        int var6 = var5 ^ 643690429;
        if ((var6 ^ var5) != 643690429) {
            int var10000 = (782075611 ^ var5) + -1706739170;
        }

        float var2 = 0.0F;

        for (id_6817 var4 : var1) {
            var2 += var4.id_6837.id_1795(var4.id_6838, var4.id_6839);
        }

        return var2;
    }

    private void id_6867(class_332 var1, class_1657 var2, Cls_827 var3) {
        float var4 = this.id_6796(var2);
        float var5 = var3.top().x;
        float var6 = var3.top().y - 12.0F - 2.0F + this.id_6786.id_6797();
        Cls_630 var7 = this.id_6814(var2);
        float var8 = var7.width() + 8.0F;
        var1.method_51448().method_22903();
        var1.method_51448().method_46416(var5, var6, 0.0F);
        var1.method_51448().method_22905(var4, var4, 1.0F);
        List var9 = this.id_6828(var2);
        if (!var9.isEmpty()) {
            float var10 = this.id_6827(var9.size());
            this.id_6809(var1, var9, -var10 / 2.0F, -14.8F, true);
        }

        this.id_6798(var1, -var8 / 2.0F, 0.0F, var8, 12.0F, this.id_6786.id_6871(var2));
        this.id_6836(var1, var7.segments(), -var8 / 2.0F + 4.0F, 2.1F);
        float var13 = 14.0F;
        List var11 = this.Cls_018(var2);
        if (!var11.isEmpty()) {
            float var12 = this.id_6827(var11.size());
            this.id_6809(var1, var11, -var12 / 2.0F, var13, false);
            var13 += 14.8F;
        }

        if (this.id_6786.id_6872()) {
            this.id_6866(var1, var2, 0.0F, var13);
        }

        var1.method_51448().method_22909();
    }

    private float id_6796(class_1297 var1) {
        int var3 = -965240313;
        var3 = Integer.rotateLeft(var3 * -505534903, 13) ^ -2144204263;
        var3 = System.identityHashCode(this) ^ var3;
        var3 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var3, 27);
        int var4 = var3 ^ -945895791;
        if ((var4 ^ var3) != -945895791) {
            int var10000 = (32070806 ^ var3) - -1574226376;
        }

        float var2 = mc.field_1724.method_5739(var1);
        return class_3532.method_15363(
                1.0F - var2 / Float.intBitsToFloat(Integer.rotateLeft(902418577 ^ 1040044177, 3)),
                Float.intBitsToFloat(Integer.reverse(1631627608) ^ 630522502),
                1.0F
            )
            * this.id_6786.id_6858();
    }

    private List<String> id_6859(Cls_748 var1) {
        ArrayList var2 = new ArrayList();
        if (var1.id_6807.size() == 1) {
            class_1799 var5 = ((class_1542)var1.id_6807.get(0)).method_6983();
            var2.add(this.id_3522(var5));
            return var2;
        }

        for (class_1542 var4 : var1.id_6807) {
            var2.add(this.id_3522(var4.method_6983()));
        }

        return var2;
    }

    private void id_6798(class_332 var1, float var2, float var3, float var4, float var5, boolean var6) {
        Color var7 = var6 ? this.id_6786.id_6873() : this.id_6786.id_6864();
        if (this.id_6786.id_6862.id_0195()) {
            Cls_058.id_1193.id_6863(var1.method_51448(), var2, var3, var4, var5, 4.0F, new Color(0, 0, 0, Math.min(145, var7.getAlpha())), 0.85F);
        }

        Cls_058.id_1192.id_1790(var1.method_51448(), var2, var3, var4, var5, 4.0F, var7);
    }

    private String id_3522(class_1799 var1) {
        int var3 = -2070314954;
        var3 = Integer.rotateLeft(var3 * 1089343579, 27) ^ -933180154;
        var3 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var3, 19);
        int var4 = var3 ^ -479234062;
        if ((var4 ^ var3) != -479234062) {
            int var10000 = (1744238532 ^ var3) + 745935624;
        }

        String var2 = class_124.method_539(var1.method_7964().getString());
        if (var2 == null || var2.isBlank()) {
            var2 = var1.method_7909().toString();
        }

        if (id_6840(var1) > 1) {
            var2 = var2 + " x" + var1.method_7947();
        }

        return var2;
    }

    private static CallSite id_5990(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -993835627;
            var15 = Integer.rotateLeft(var15 * 1980407985, 14) ^ -1159325628;
            var15 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 12);
            var15 = Integer.rotateRight((var3 != null ? System.identityHashCode(var3) : 0) ^ var15, 17);
            int var16 = var15 ^ 1254418106;
            if ((var16 ^ var15) != 1254418106) {
                int var10000 = (-1912102097 ^ var15) + -160693327;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_5516 ^ var1.hashCode()) + var5 + id_6792 + var8 ^ id_5516, 24) + id_6792);
            }

            String[] var9 = id_6874(new String(var7));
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

    private void id_6875(List var1, class_1657 var2) {
        int var5 = 0;
        int var3 = -402266504;
        var3 = Integer.rotateLeft(var3 * 134487205, 8) ^ 576048144;
        var3 = System.identityHashCode(this) ^ var3;
        var3 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var3;
        int var4 = Integer.reverse(Integer.reverse(var3 ^ -693607085));

        while (true) {
            var5 = var4 ^ var3;
            if (var5 > -355364787) {
                if (var5 > 849817590) {
                    if (var5 > 1366610071) {
                        if (var5 == 1555446955) {
                            int var62 = (Integer.rotateRight(437106835 ^ var3, 6) + 738654472) * 437106835;

                            try {
                                var5 += 4;
                                if ((8318778583750163239L ^ var3 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var4 = var3 ^ -693607085 ^ -367898550 ^ -367898550;
                            } catch (NoSuchElementException var7) {
                                var4 = var3 ^ -693607085 ^ -641736415 ^ -641736415;
                            }

                            var5 += 2;
                            continue;
                        }

                        if (var5 == 1657585889) {
                            int var61 = Integer.rotateLeft(1894186112 ^ var3, 17) + -1336528197;
                            id_5108(this, var1);

                            try {
                                var5 += 2;
                                if ((-574437500757337807L ^ var3 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var4 = Integer.reverse(Integer.reverse(var3 ^ -813949219));
                            } catch (ArithmeticException var16) {
                                var4 = (int)(var3 ^ -813949219 ^ 6619800827742602182L ^ 6619800827742602182L);
                            }
                            continue;
                        }

                        if (var5 == 2096681567) {
                            int var10000 = Integer.rotateLeft(-1619730583 ^ var3, 6) + 1401203954;
                            var10000 = (int)(6757212897175464783L ^ var3 ^ 2294728158604760669L);
                            var4 = Integer.reverse(Integer.reverse(var3 ^ 19561948));
                            var10000 = (Integer.rotateRight(-1951489514 ^ var3, 4) - -293388315) * -1951489513;

                            try {
                                var5 += 3;
                                if ((-8360853899486176469L ^ var3 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var4 = var3 ^ -693607085;
                            } catch (IllegalArgumentException var6) {
                                var4 = (int)(var3 ^ -693607085 ^ 8017320922778703706L ^ 8017320922778703706L);
                            }

                            var5 += 2;
                            continue;
                        }
                    } else {
                        if (var5 == 946396145) {
                            int var70 = (Integer.rotateRight(-503307117 ^ var3, 15) + 1650593032) * -503307117;

                            try {
                                var5 -= 3;
                                if ((8891524982035696497L ^ var3 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var4 = (int)(var3 ^ -693607085 ^ -6635859801196457868L ^ -6635859801196457868L);
                            } catch (NoSuchElementException var10) {
                                var4 = (var3 ^ -693607085) + -638389781 - -638389781;
                            }

                            var5 += 5;
                            continue;
                        }

                        if (var5 == 1347064071) {
                            int var68 = (Integer.rotateRight(-1293920649 ^ var3, 9) - -1383589980) * -1293920649;
                            var4 = (var3 ^ 1791205593) + -1974807981 - -1974807981;
                            var68 = Integer.rotateRight(517120679 ^ var3, 6) - -1075883660;
                            var4 = var3 ^ -693607085;
                            var5++;
                            continue;
                        }

                        int var63 = Integer.rotateRight(-1740054873 ^ var3, 6) - 1966118260;
                        if (var5 == 1366610071) {
                            var63 = (Integer.rotateRight(-949263946 ^ var3, 11) - 710833221) * -949263945;
                            var4 = (var3 ^ -1169998270) + -261415443 - -261415443;
                            var63 = (Integer.rotateLeft(-1282830215 ^ var3, 9) + -1039786526) * -1282830215;
                            var63 = (int)(8159183612358749007L ^ var3 ^ -9081364500133097561L);
                            var4 = var3 ^ 1116673842 ^ -1028135075 ^ -1028135075;
                            var63 = Integer.rotateRight(265161422 ^ var3, 4) - -296686035;
                            var4 = (var3 ^ -693607085) + -840374859 - -840374859;
                            var5 += 3;
                            continue;
                        }
                    }
                } else if (var5 > 13953996) {
                    if (var5 == 356481671) {
                        int var76 = Integer.rotateRight(-703286557 ^ var3, 13) + -253802312;
                        var4 = var3 ^ -2142447059 ^ 1122621049 ^ 1122621049;
                        var76 = (Integer.rotateRight(520202718 ^ var3, 6) - -980340451) * 520202719;

                        try {
                            var5 -= 3;
                            if ((-7375857878386919217L ^ var3 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var4 = (var3 ^ -693607085) + -569393145 - -569393145;
                        } catch (ArithmeticException var9) {
                            var4 = Integer.reverse(Integer.reverse(var3 ^ -693607085));
                        }

                        var5 -= 5;
                        continue;
                    }

                    if (var5 == 668777311) {
                        int var72 = Integer.rotateLeft(109008773 ^ var3, 3) - -842450858;
                        var72 = (int)(-4265478702712427697L ^ var3 ^ 1008950464990422090L);
                        var4 = (var3 ^ -693607085) + -1394002271 - -1394002271;
                        var72 = (Integer.rotateLeft(-315650851 ^ var3, 16) - -1121997314) * -315650851;
                        var72 = (int)(3430936837262469967L ^ var3 ^ -5138463026370186517L);
                        var5--;
                        continue;
                    }

                    if (var5 == 849817590) {
                        int var71 = Integer.rotateLeft(597230540 ^ var3, 7) - 1407522031;
                        var1.add(
                            new id_6817(
                                " +" + Math.round(id_4871(var2)),
                                Cls_121.id_1890,
                                Float.intBitsToFloat(1151891862 ^ 74571788),
                                new Color(
                                    -661837494 + 661837749,
                                    Integer.reverse(-1818577728) ^ 53303566,
                                    1065722843 - 1065722775,
                                    Integer.reverse(-524386966) ^ 1455324664
                                )
                            )
                        );

                        try {
                            var5 -= 2;
                            if ((2371033031148199629L ^ var3 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var4 = Integer.reverse(Integer.reverse(var3 ^ -355364787));
                        } catch (NoSuchElementException var14) {
                            var4 = var3 ^ -355364787;
                        }

                        var5++;
                        continue;
                    }
                } else {
                    if (var5 == 132196) {
                        int var79 = (Integer.rotateRight(2100607730 ^ var3, 18) + 767574665) * 2100607731;
                        var4 = Integer.reverse(Integer.reverse(var3 ^ -1538862418));
                        var79 = (Integer.rotateLeft(1377376893 ^ var3, 13) - -177744802) * 1377376893;
                        var79 = (int)(-8022120123591234737L ^ var3 ^ -7642464419188274042L);

                        try {
                            var5 += 2;
                            if ((7499365803135191379L ^ var3 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var4 = var3 ^ -693607085;
                        } catch (ArithmeticException var8) {
                            var4 = (int)(var3 ^ -693607085 ^ 2547392423187131568L ^ 2547392423187131568L);
                        }

                        var5 -= 2;
                        continue;
                    }

                    if (var5 == 13953996) {
                        int var78 = Integer.rotateLeft(755331200 ^ var3, 8) + 2013675195;

                        try {
                            var5--;
                            if ((-6571156381354566563L ^ var3 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var4 = var3 ^ -693607085 ^ -652635665 ^ -652635665;
                        } catch (UnsupportedOperationException var12) {
                            var4 = (int)(var3 ^ -693607085 ^ -5378012346084155500L ^ -5378012346084155500L);
                        }

                        var5--;
                        continue;
                    }
                }
            } else if (var5 > -1037053343) {
                if (var5 > -735182409) {
                    if (var5 == -693607085) {
                        int var88 = Integer.rotateRight(840832263 ^ var3, 9) - 369240852;
                        if (!Cls_834.id_0021()) {
                            var88 = (int)(-223142670552018878L ^ var3 ^ -8887840995356290017L);
                            var4 = (int)(var3 ^ -1623873586 ^ 624748079160181429L ^ 624748079160181429L);
                            var88 = (int)(-7976184722260073665L ^ var3 ^ 3599116242127458124L);
                            var4 = Integer.reverse(Integer.reverse(var3 ^ -1952858564));
                            var5 -= 3;
                        } else {
                            var4 = (int)(var3 ^ 1267592918 ^ -7224176992375160973L ^ -7224176992375160973L);
                            var88 = (Integer.rotateRight(-1923929193 ^ var3, 4) - 560981636) * -1923929193;
                            var4 = var3 ^ -1037053343 ^ -1233938438 ^ -1233938438;
                            var5 += 4;
                        }
                        continue;
                    }

                    if (var5 == -395230422) {
                        int var84 = (Integer.rotateLeft(-1381218755 ^ var3, 8) - 205136030) * -1381218755;
                        var84 = (int)(8007092274877229903L ^ var3 ^ 3274261077557867500L);
                        var84 = (int)(-737569525730502689L ^ var3 ^ -4780034512227121578L);
                        var4 = (var3 ^ 1572514509) + 847699406 - 847699406;
                        var84 = (int)(-510978559619747509L ^ var3 ^ -5036457323645608960L);
                        var4 = (int)(var3 ^ -693607085 ^ -7972373999038133626L ^ -7972373999038133626L);
                        var5++;
                        continue;
                    }

                    int var82 = Integer.rotateRight(575624747 ^ var3, 7) + 737742448;
                    if (var5 == -355364787) {
                        var82 = Integer.rotateLeft(-1545245852 ^ var3, 7) - -584736681;
                        return;
                    }
                } else {
                    if (var5 == -871689038) {
                        int var98 = (Integer.rotateRight(1648469310 ^ var3, 15) - -363814467) * 1648469311;

                        try {
                            var5 -= 5;
                            if ((7268600139902559955L ^ var3 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var4 = var3 ^ -693607085;
                        } catch (UnsupportedOperationException var11) {
                            var4 = (var3 ^ -693607085) + -178824258 - -178824258;
                        }

                        var5++;
                        continue;
                    }

                    if (var5 == -813949219) {
                        int var95 = Integer.rotateLeft(1581751657 ^ var3, 14) + 1862905586;
                        var95 = (int)(-7136741597960148145L ^ var3 ^ -7216874254401760197L);
                        var1.add(new id_6817(id_6876(Math.max(0, Math.round(var2.method_6032()))), Cls_121.id_1879, id_6877(-1145181385 ^ -77303123), id_6638(this, var2)));
                        var1.add(
                            new id_6817(
                                id_3643(
                                    "꽼\ue2b1㐧",
                                    Integer.rotateLeft(1446326929 ^ 1349985771, 24),
                                    Integer.reverse(-528372265) ^ 2067264028,
                                    id_6878(-834552887) ^ 1231157658
                                ),
                                Cls_121.id_1890,
                                Float.intBitsToFloat(-509948607 + 1597951065),
                                Cls_217.id_1872()
                            )
                        );
                        if (!this.id_6786.id_0476()) {
                            var4 = var3 ^ -1202941185 ^ 1662331773 ^ 1662331773;
                            var95 = (Integer.rotateRight(-771417294 ^ var3, 13) + 1929112137) * -771417293;
                            var4 = (var3 ^ -355364787) + 1043813116 - 1043813116;
                        } else {
                            try {
                                var5++;
                                if ((4998011586635468113L ^ var3 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var4 = (var3 ^ -1466717123) + 179916343 - 179916343;
                            } catch (IllegalArgumentException var15) {
                                var4 = (int)(var3 ^ -1466717123 ^ -2383032601209297912L ^ -2383032601209297912L);
                            }
                        }
                        continue;
                    }

                    if (var5 == -735182409) {
                        int var92 = Integer.rotateRight(-968027065 ^ var3, 11) - 129176532;
                        var4 = var3 ^ -590781657 ^ 800455850 ^ 800455850;
                        var92 = (Integer.rotateLeft(1021388020 ^ var3, 10) - 1671502023) * 1021388021;
                        var4 = Integer.reverse(Integer.reverse(var3 ^ -1007289080));
                        var92 = Integer.rotateLeft(884573704 ^ var3, 9) + 1725225523;
                        var4 = var3 ^ -693607085;
                        var5 -= 4;
                        continue;
                    }
                }
            } else if (var5 > -1952858564) {
                if (var5 == -1630809843) {
                    int var104 = Integer.rotateRight(-1105501626 ^ var3, 10) - 162432437;
                    var4 = var3 ^ -613669279 ^ 1054785437 ^ 1054785437;
                    var104 = Integer.rotateLeft(2062814369 ^ var3, 18) + -404019526;
                    var104 = (int)(-5168264730794202289L ^ var3 ^ -5167736423948165796L);
                    var104 = (int)(1653965867315787095L ^ var3 ^ -2372795265526955975L);
                    var4 = var3 ^ 1110400508;
                    var104 = (int)(-2781767852022053011L ^ var3 ^ -6579260373546033381L);
                    var4 = var3 ^ -693607085 ^ -1446512647 ^ -1446512647;
                    var5--;
                    continue;
                }

                if (var5 == -1466717123) {
                    int var102 = (Integer.rotateLeft(-1099757416 ^ var3, 10) + 340502947) * -1099757415;
                    if (var2.method_6067() > 0.0F) {
                        var4 = var3 ^ 849817590;
                        var5 += 3;
                    } else {
                        var102 = (int)(-1715028454768287833L ^ var3 ^ 7097352999959988L);
                        var4 = var3 ^ -355364787;
                    }
                    continue;
                }

                int var99 = Integer.rotateLeft(-263128000 ^ var3, 17) + 506211067;
                if (var5 == -1037053343) {
                    var99 = (Integer.rotateRight(-397484009 ^ var3, 16) - 636142084) * -397484009;
                    if (var1.isEmpty()) {
                        var99 = (int)(3256075928178763611L ^ var3 ^ 3669454189111670670L);
                        var4 = (var3 ^ -813949219) + 2042505209 - 2042505209;
                        var5 += 5;
                    } else {
                        try {
                            var4 = (int)(var3 ^ 1657585889 ^ 5478310526219862520L ^ 5478310526219862520L);
                        } catch (IllegalArgumentException var13) {
                            var4 = Integer.reverse(Integer.reverse(var3 ^ 1657585889));
                        }

                        var5 -= 4;
                    }
                    continue;
                }
            } else {
                if (var5 == -2145067836) {
                    int var114 = Integer.rotateRight(93149902 ^ var3, 3) - -1334075859;
                    if (var2.method_6067() > 0.0F) {
                        var114 = (int)(-4862403659807680127L ^ var3 ^ 8517592803333952731L);
                        var4 = var3 ^ -583458347;
                        var114 = (int)(-8223708178460147575L ^ var3 ^ -826445290890021266L);
                        var4 = (var3 ^ 849817590) + 893372489 - 893372489;
                    } else {
                        var114 = (int)(-8980795362772036646L ^ var3 ^ 6995953126269430634L);
                        var4 = (var3 ^ -355364787) + 217826599 - 217826599;
                        var5 += 5;
                    }
                    continue;
                }

                if (var5 == -1952858564) {
                    int var111 = Integer.rotateLeft(-460206139 ^ var3, 15) - -1308243946;
                    var111 = (int)(2748147916074183503L ^ var3 ^ 4503743775830040983L);
                    Cls_834.id_0022();
                    var111 = (int)(776863296936153922L ^ var3 ^ 1110741377540667486L);
                    var4 = (var3 ^ -1037053343) + 715245088 - 715245088;
                    var5 -= 3;
                    continue;
                }
            }

            int var109 = (Integer.rotateLeft(191658073 ^ var3, 4) + 1719677442) * 191658073;
            var109 = (int)(-3900444501602931889L ^ var3 ^ 5888600661246361196L);
            var4 = (var3 ^ -693607085) + 1967705115 - 1967705115;
        }
    }

    private void id_6822(List var1) {
        try {
            int var2 = -2059364905;
            var2 = Integer.rotateLeft(var2 * 110017989, 17) ^ -282690208;
            var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 23);
            var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 20);
            int var3 = var2 ^ 1286126714;
            if ((var3 ^ var2) != 1286126714) {
                int var10000 = (-907531859 ^ var2) - 621583935;
            }

            if ((754 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        if (!var1.isEmpty()) {
            var1.add(new id_6817(" | ", Cls_121.id_1890, Float.intBitsToFloat(Integer.rotateLeft(-5316803 ^ -1714925813, 18)), Cls_217.id_1872()));
        }
    }

    private String id_6842(class_1657 var1) {
        try {
            int var8 = -209607604;
            var8 = Integer.rotateLeft(var8 * 734610325, 6) ^ 768655400;
            var8 = Integer.rotateLeft(System.identityHashCode(this) ^ var8, 2);
            int var9 = var8 ^ -16886696;
            if ((var9 ^ var8) != -16886696) {
                int var10000 = (226488340 ^ var8) - -556773019;
            }

            if ((244 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var10) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        ProtectModule var2 = id_4927();
        class_268 var3 = var1.method_5781();
        String var4 = var3 != null ? class_124.method_539(var3.method_1144().getString()) : "";
        String var5 = var3 != null ? class_124.method_539(var3.method_1136().getString()) : "";
        String var6 = this.id_6786.id_6871(var1) ? var2.id_1100(var1.method_7334().getName()) : var1.method_7334().getName();
        StringBuilder var7 = new StringBuilder();
        if (var4 != null && !var4.isBlank()) {
            var7.append(var4.trim()).append((char)(Integer.reverse(1159512233) ^ -1794951038));
        }

        var7.append(var6);
        if (var5 != null && !var5.isBlank()) {
            var7.append((char)(616963876 ^ 616963844)).append(var5.trim());
        }

        return this.id_6846(var7.toString());
    }

    private String id_5826(class_1657 var1) {
        int var5 = -1871026415;
        var5 = Integer.rotateLeft(var5 * 1255146323, 4) ^ 1784571907;
        var5 = Integer.rotateRight(System.identityHashCode(this) ^ var5, 21);
        var5 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var5;
        int var6 = var5 ^ 1652553595;
        if ((var6 ^ var5) != 1652553595) {
            int var10000 = (-234516374 ^ var5) + -518178164;
        }

        class_1799 var2 = var1.method_6079();
        if (var2.method_7960()) {
            return "";
        }

        if (!var2.method_31574(class_1802.field_8288) && !var2.method_31574(class_1802.field_8575)) {
            return "";
        }

        class_2561 var3 = var2.method_65130();
        if (var3 == null) {
            return "";
        }

        String var4 = class_124.method_539(var3.getString());
        return var4 == null ? "" : var4;
    }

    private void id_6803(List var1, class_1799 var2) {
        int var5 = 0;
        int var3 = -967185377;
        var3 = Integer.rotateLeft(var3 * 1056508331, 9) ^ 53649270;
        var3 = System.identityHashCode(this) ^ var3;
        int var4 = -887052334 + var3;

        while (true) {
            var5 = var4 - var3;
            switch (var5 & 7) {
                case 0:
                    if (var5 == -249708736) {
                        int var72 = Integer.rotateLeft(670385193 ^ var3, 7) + -619651022;
                        var72 = (int)(-1925312943389086897L ^ var3 ^ 2979275301965031262L);
                        if (!var2.method_7960()) {
                            try {
                                var5 -= 5;
                                var4 = (int)(1698784262 + var3 ^ 8989952694730549205L ^ 8989952694730549205L);
                            } catch (UnsupportedOperationException var12) {
                                var4 = 1698784262 + var3 + 853512723 - 853512723;
                            }

                            var5 -= 4;
                        } else {
                            var4 = (int)(2135583989 + var3 ^ -7442484569134016335L ^ -7442484569134016335L);
                            var5++;
                        }
                        continue;
                    }
                    break;
                case 1:
                    if (var5 == 1052820345) {
                        int var70 = Integer.rotateRight(1506207754 ^ var3, 14) + -478955407;

                        try {
                            var5--;
                            var4 = -887052334 + var3 ^ 1746090449 ^ 1746090449;
                        } catch (IllegalStateException var7) {
                            var4 = -887052334 + var3;
                        }

                        var5 -= 5;
                        continue;
                    }
                    break;
                case 2:
                    if (var5 == -884352558) {
                        int var67 = (Integer.rotateLeft(805979445 ^ var3, 9) - -711196506) * 805979445;
                        var67 = (int)(-956756500555699377L ^ var3 ^ 3125642289854564512L);
                        var4 = 220395232 + var3;
                        var67 = (Integer.rotateLeft(248648628 ^ var3, 4) - -808582649) * 248648629;
                        var4 = -887052334 + var3 + -1779436308 - -1779436308;
                        var5 += 4;
                        continue;
                    }

                    if (var5 == -887052334) {
                        int var64 = Integer.rotateRight(-130696593 ^ var3, 18) - 316617388;
                        if (var2 == null) {
                            try {
                                var5++;
                                if ((2262158175473726799L ^ var3 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var4 = (int)(2135583989 + var3 ^ 6494364303514111437L ^ 6494364303514111437L);
                            } catch (NoSuchElementException var14) {
                                var4 = 2135583989 + var3;
                            }

                            var5 -= 3;
                        } else {
                            var4 = (int)(-862264906 + var3 ^ -4580778791913543165L ^ -4580778791913543165L);
                            var64 = Integer.rotateLeft(442383585 ^ var3, 6) + 902233722;
                            var64 = (int)(-2815714192754676913L ^ var3 ^ -2825864617715557368L);
                            var4 = -249708736 + var3;
                            var5 += 2;
                        }
                        continue;
                    }

                    int var62 = Integer.rotateRight(-1181116594 ^ var3, 10) - 2113335725;
                    if (var5 == -1625931646) {
                        var62 = Integer.rotateRight(-338404409 ^ var3, 16) - -1827357612;

                        try {
                            var5++;
                            if ((-4602058745429994761L ^ var3 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var4 = -887052334 + var3;
                        } catch (IllegalArgumentException var10) {
                            var4 = Integer.reverse(Integer.reverse(-887052334 + var3));
                        }

                        var5 -= 4;
                        continue;
                    }
                    break;
                case 3:
                    if (var5 == 1482057387) {
                        int var60 = Integer.rotateLeft(1124362212 ^ var3, 11) - 568734679;
                        var4 = -853950837 + var3;
                        var60 = (Integer.rotateRight(-2085206926 ^ var3, 3) + -143660791) * -2085206925;
                        var4 = -887052334 + var3 + -1168231370 - -1168231370;
                        var5 += 5;
                        continue;
                    }

                    if (var5 == -631730277) {
                        int var58 = (Integer.rotateRight(161274134 ^ var3, 4) - 777775333) * 161274135;
                        var4 = (int)(-2040105666 + var3 ^ 2670922434109839107L ^ 2670922434109839107L);
                        var58 = (Integer.rotateRight(1328023443 ^ var3, 12) + -1707701752) * 1328023443;

                        try {
                            var5 -= 2;
                            var4 = (int)(-887052334 + var3 ^ 4912350795025107696L ^ 4912350795025107696L);
                        } catch (NoSuchElementException var8) {
                            var4 = (int)(-887052334 + var3 ^ 3439506507219107248L ^ 3439506507219107248L);
                        }
                        continue;
                    }
                    break;
                case 4:
                    if (var5 == -63049548) {
                        int var54 = Integer.rotateLeft(-936441788 ^ var3, 12) - 1108320119;
                        var4 = Integer.reverse(Integer.reverse(-2098897319 + var3));
                        var54 = Integer.rotateLeft(400378345 ^ var3, 5) + -399928718;
                        var54 = (int)(-3066977922828670129L ^ var3 ^ 3663822445325321998L);
                        var4 = -887052334 + var3 ^ -1015321055 ^ -1015321055;
                        var54 = Integer.rotateRight(1534984175 ^ var3, 14) - 413113644;
                        var5 -= 5;
                        continue;
                    }
                    break;
                case 5:
                    if (var5 == 2135583989) {
                        int var53 = (Integer.rotateRight(836927739 ^ var3, 9) + 248200608) * 836927739;
                        return;
                    }

                    if (var5 == -1233768603) {
                        int var50 = (Integer.rotateLeft(-337284176 ^ var3, 16) + -1792630389) * -337284175;
                        var50 = (int)(6534156597766562043L ^ var3 ^ 354665062269524106L);
                        var4 = -462593984 + var3;
                        var50 = (int)(-4769387993297987989L ^ var3 ^ -8595240455683123634L);
                        var4 = -887052334 + var3 ^ -602603605 ^ -602603605;
                        continue;
                    }
                    break;
                case 6:
                    if (var5 == 1698784262) {
                        int var48 = (Integer.rotateLeft(1391097169 ^ var3, 13) + 247583754) * 1391097169;
                        var48 = (int)(-8045439476726174897L ^ var3 ^ 5451751497391443296L);
                        var1.add(var2);

                        try {
                            var5 -= 2;
                            if ((-4782302125561505545L ^ var3 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var4 = 2135583989 + var3 + 424992814 - 424992814;
                        } catch (UnsupportedOperationException var13) {
                            var4 = (int)(2135583989 + var3 ^ -6522246908600560267L ^ -6522246908600560267L);
                        }

                        var5 += 3;
                        continue;
                    }
                    break;
                case 7:
                    if (var5 == -725765689) {
                        int var45 = Integer.rotateLeft(1698458592 ^ var3, 15) + 1185853275;
                        var4 = -234817202 + var3 ^ -1105997071 ^ -1105997071;
                        var45 = Integer.rotateLeft(-1033804891 ^ var3, 11) - -1909936074;
                        var45 = (int)(59617273472936783L ^ var3 ^ 7368033138837662838L);

                        try {
                            var5 -= 3;
                            var4 = Integer.reverse(Integer.reverse(-887052334 + var3));
                        } catch (NoSuchElementException var9) {
                            var4 = -887052334 + var3 ^ 237907302 ^ 237907302;
                        }
                        continue;
                    }

                    if (var5 == -1051812705) {
                        int var42 = Integer.rotateLeft(-1736145491 ^ var3, 6) - 2087309102;
                        var42 = (int)(6500431010299439951L ^ var3 ^ -6174290940665456195L);
                        var4 = Integer.reverse(Integer.reverse(-887052334 + var3));
                        var42 = (Integer.rotateRight(1223635227 ^ var3, 12) + -648769152) * 1223635227;
                        var5 -= 4;
                        continue;
                    }

                    if (var5 == -1767913601) {
                        int var40 = Integer.rotateLeft(-1495746779 ^ var3, 7) - 949734582;
                        var40 = (int)(7235623342862297935L ^ var3 ^ -3512663560889473787L);

                        try {
                            var5 += 5;
                            var4 = -887052334 + var3 + 1193416571 - 1193416571;
                        } catch (IllegalStateException var11) {
                            var4 = -887052334 + var3;
                        }
                        continue;
                    }

                    if (var5 == 239276935) {
                        int var10000 = Integer.rotateRight(1410698539 ^ var3, 13) + 855226224;

                        try {
                            var5 += 2;
                            var4 = Integer.reverse(Integer.reverse(-887052334 + var3));
                        } catch (NoSuchElementException var6) {
                            var4 = -887052334 + var3 ^ 1236808089 ^ 1236808089;
                        }

                        var5 -= 2;
                        continue;
                    }
            }

            int var71 = Integer.rotateRight(1405207727 ^ var3, 13) - 685011052;
            var4 = -887052334 + var3 + -1921413802 - -1921413802;
        }
    }

    private void Cls_645(class_332 var1, List var2, float var3, float var4) {
        for (int var5 = 0; var5 < var2.size(); var5++) {
            class_1799 var6 = (class_1799)var2.get(var5);
            float var7 = var4 + var5 * 16.3F;
            this.Cls_318(var1, var6, var3, var7, 0.8F);
            if (this.id_6786.id_3442()) {
                List var8 = this.id_6810(var6);
                if (!var8.isEmpty()) {
                    this.id_6785(var1, var8, var3 + 12.8F + 6.0F, var7 + 1.0F, false);
                }
            }
        }
    }

    private List id_6810(class_1799 var1) {
        try {
            int var8 = 1923348017;
            var8 = Integer.rotateLeft(var8 * 1117741549, 27) ^ -411431207;
            var8 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var8, 9);
            int var9 = var8 ^ -863659767;
            if ((var9 ^ var8) != -863659767) {
                int var10000 = (-1104777416 ^ var8) - 919353018;
            }

            if ((258 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var10) {
            throw null;
        }

        class_9304 var2 = (class_9304)var1.method_57824(class_9334.field_49633);
        if (var2 != null && !var2.method_57543()) {
            ArrayList var3 = new ArrayList();

            for (class_6880 var5 : var2.method_57534()) {
                int var6 = var2.method_57536(var5);
                String var7 = ((class_1887)var5.comp_349()).comp_2686().getString();
                if (this.id_6841(var7)) {
                    var3.add(this.id_6826(var7, var6));
                }
            }

            return var3;
        } else {
            return List.of();
        }
    }

    private float id_6811(int var1) {
        int var2 = 1579816312;
        var2 = Integer.rotateLeft(var2 * 581518143, 15) ^ -37453820;
        int var3 = var2 ^ -945625640;
        if ((var3 ^ var2) != -945625640) {
            int var10000 = (-1719078752 ^ var2) - 1446479098;
        }

        return var1 * Float.intBitsToFloat(Integer.rotateLeft(-1084145875 ^ -1933485026, 9));
    }

    private int id_6879(class_1657 var1) {
        int var3 = 32741696;
        var3 = Integer.rotateLeft(var3 * 1716590701, 3) ^ -1713967163;
        var3 = Integer.rotateLeft(System.identityHashCode(this) ^ var3, 5);
        int var4 = var3 ^ -1067854194;
        if ((var4 ^ var3) != -1067854194) {
            int var10000 = (-1045803058 ^ var3) - 921509439;
        }

        if (mc.method_1562() == null) {
            return -1;
        }

        class_640 var2 = mc.method_1562().method_2871(var1.method_5667());
        return var2 != null ? var2.method_2959() : -1;
    }

    private float id_6880(int var1) {
        try {
            int var2 = 884957574;
            var2 = Integer.rotateLeft(var2 * -1735857837, 3) ^ 576901023;
            var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 5);
            var2 = Integer.rotateLeft(var1 ^ var2, 23);
            int var3 = var2 ^ 546591573;
            if ((var3 ^ var2) != 546591573) {
                int var10000 = (338375379 ^ var2) - -1024636545;
            }

            if ((913 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        return var1 * Float.intBitsToFloat(-255233357 + 1350785562) + Math.max(0, var1 - 1) * Float.intBitsToFloat(Integer.reverse(-334401508) ^ 2020509751);
    }

    private String id_6846(String var1) {
        try {
            int var5 = -2014737393;
            var5 = Integer.rotateLeft(var5 * -1419153903, 20) ^ -1833900998;
            var5 = System.identityHashCode(this) ^ var5;
            var5 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var5;
            int var6 = var5 ^ -2089366484;
            if ((var6 ^ var5) != -2089366484) {
                int var10000 = (77545507 ^ var5) - -1225832094;
            }

            if ((759 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var7) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        if (var1 == null) {
            return "";
        }

        String var2 = var1;

        for (Entry var4 : id_5106.entrySet()) {
            if (var2.contains((CharSequence)var4.getKey())) {
                var2 = var2.replace((CharSequence)var4.getKey(), (CharSequence)var4.getValue());
            }
        }

        String var8 = class_124.method_539(var2);
        return var8 == null ? var2 : var8;
    }

    private static Color id_6849() {
        int var0 = -1744878975;
        var0 = Integer.rotateLeft(var0 * 1032434319, 20) ^ -918894404;
        int var1 = var0 ^ 1717420409;
        if ((var1 ^ var0) != 1717420409) {
            int var10000 = (-241007624 ^ var0) - 1193394353;
        }

        return Cls_217.id_1872();
    }

    private static int id_6823(Cls_392 var0, class_1657 var1) {
        int var2 = id_6800.id_6801(-1136374611);
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 26);
        int var3 = var2 ^ -1575191565;
        if ((var3 ^ var2) != -1575191565) {
            int var10000 = (Integer.rotateRight(509097822 ^ var2, 6) - -1324592227) * 509097823;
        }

        return var0.id_6879(var1);
    }

    private static Color id_6818() {
        int var0 = 605077087;
        var0 = Integer.rotateLeft(var0 * 1603652815, 19) ^ 434869134;
        int var1 = var0 ^ -1887664424;
        if ((var1 ^ var0) != -1887664424) {
            int var10000 = (-1418971001 ^ var0) + 2081060126;
        }

        return Cls_217.id_4527();
    }

    private static void id_6821(Cls_392 var0, List var1, class_1657 var2) {
        int var3 = -186545961;
        var3 = Integer.rotateLeft(var3 * 1470743145, 24) ^ -379308657;
        var3 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var3, 23);
        var3 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var3;
        int var4 = var3 ^ -749403608;
        if ((var4 ^ var3) != -749403608) {
            int var10000 = (666143487 ^ var3) - -2039904553;
        }

        var0.id_6875(var1, var2);
    }

    private static String[] rsvfid451v(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static Color id_6824() {
        int var0 = -795820371;
        var0 = Integer.rotateLeft(var0 * -156634375, 7) ^ -1841210962;
        int var1 = var0 ^ -1482839155;
        if ((var1 ^ var0) != -1482839155) {
            int var10000 = (1997346080 ^ var0) + 10010215;
        }

        return Cls_217.id_1880();
    }

    private static int id_6852(float var0) {
        int var1 = -1281246905;
        var1 = Integer.rotateLeft(var1 * 716619059, 20) ^ 336570955;
        var1 = Float.floatToIntBits(var0) ^ var1;
        int var2 = var1 ^ -140603744;
        if ((var2 ^ var1) != -140603744) {
            int var10000 = (1144993767 ^ var1) - 1762376782;
        }

        return Math.round(var0);
    }

    private static boolean id_6848(NametagsModule var0) {
        int var1 = id_6800.id_6801(-157588912);
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 19);
        int var2 = var1 ^ -2088878832;
        if ((var2 ^ var1) != -2088878832) {
            int var10000 = Integer.rotateLeft(1977966400 ^ var1, 17) + 1260660731;
        }

        return var0.id_6820();
    }

    private static String id_6850(String var0, int var1, int var2, int var3) {
        int var4 = -1408955939;
        var4 = Integer.rotateLeft(var4 * -1255504755, 7) ^ -1402506194;
        var4 = var2 ^ var4;
        var4 = var3 ^ var4;
        int var5 = var4 ^ -1173412250;
        if ((var5 ^ var4) != -1173412250) {
            int var10000 = (369766331 ^ var4) + -589149388;
        }

        return id_3643(var0, var1, var2, var3);
    }

    private static int id_6851(int var0) {
        int var1 = -202214724;
        var1 = Integer.rotateLeft(var1 * -1375938947, 20) ^ -1908831965;
        var1 = Integer.rotateRight(var0 ^ var1, 7);
        int var2 = var1 ^ -1571289572;
        if ((var2 ^ var1) != -1571289572) {
            int var10000 = (1370125472 ^ var1) + 2087399987;
        }

        return Integer.reverse(var0);
    }

    private static void id_6805() {
        int var0 = -587951420;
        var0 = Integer.rotateLeft(var0 * -569997917, 20) ^ 869719503;
        int var1 = var0 ^ -835580454;
        if ((var1 ^ var0) != -835580454) {
            int var10000 = (315006750 ^ var0) - 645996833;
        }

        Cls_834.id_0022();
    }

    private static float id_6877(int var0) {
        int var1 = 1054789316;
        var1 = Integer.rotateLeft(var1 * -149737171, 12) ^ 272616063;
        var1 = Integer.rotateRight(var0 ^ var1, 5);
        int var2 = var1 ^ 1706581645;
        if ((var2 ^ var1) != 1706581645) {
            int var10000 = (1533448265 ^ var1) + 949711170;
        }

        return Float.intBitsToFloat(var0);
    }

    private static class_2561 id_6847(class_1309 var0) {
        int var1 = id_6800.id_6801(-1986451113);
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 7);
        int var2 = var1 ^ 1817976602;
        if ((var2 ^ var1) != 1817976602) {
            int var10000 = Integer.rotateLeft(-440060339 ^ var1, 15) - -683724146;
            var10000 = (int)(2843909297179781967L ^ var1 ^ -3634260750828444866L);
        }

        return var0.method_5477();
    }

    private static int id_6878(int var0) {
        int var1 = id_6800.id_6801(39976169);
        var1 = var0 ^ var1;
        int var2 = var1 ^ 1866353600;
        if ((var2 ^ var1) != 1866353600) {
            int var10000 = Integer.rotateLeft(1834989353 ^ var1, 16) + 1123339570;
            var10000 = (int)(-5769927973233431729L ^ var1 ^ -3505908161448447477L);
        }

        return Integer.reverse(var0);
    }

    private static String id_3643(String var0, int var1, int var2, int var3) {
        int var6 = -139388829;
        var6 = Integer.rotateLeft(var6 * 245865331, 28) ^ 1513244589;
        var6 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var6, 14);
        var6 = Integer.rotateLeft(var2 ^ var6, 3);
        int var7 = var6 ^ 338259000;
        if ((var7 ^ var6) != 338259000) {
            int var10000 = (-476548005 ^ var6) + -921774328;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ -2119005222 ^ var2 ^ var5 * 907521369 ^ id_6790, 14) ^ id_6791);
        }

        return new String(var4);
    }

    private static Stream id_6808(class_9288 var0) {
        int var1 = 1338075666;
        var1 = Integer.rotateLeft(var1 * -1476426089, 20) ^ -53262678;
        int var2 = var1 ^ -899083617;
        if ((var2 ^ var1) != -899083617) {
            int var10000 = (-2052556659 ^ var1) + 1996825917;
        }

        return var0.method_57489();
    }

    private static List Cls_527() {
        int var0 = -302603467;
        var0 = Integer.rotateLeft(var0 * -1579059213, 14) ^ -617424857;
        int var1 = var0 ^ 1345799307;
        if ((var1 ^ var0) != 1345799307) {
            int var10000 = (-1111365698 ^ var0) - -1125261341;
        }

        return List.of();
    }

    private static Color id_6819() {
        int var0 = id_6800.id_6801(1169954170);
        int var1 = var0 ^ 1501474128;
        if ((var1 ^ var0) != 1501474128) {
            int var10000 = Integer.rotateRight(482523178 ^ var0, 6) + 2146561105;
        }

        return Cls_217.id_1880();
    }

    private static String id_6881(String var0, int var1, int var2, int var3) {
        int var4 = 108272628;
        var4 = Integer.rotateLeft(var4 * -904239233, 12) ^ 1284791035;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = var1 ^ var4;
        int var5 = var4 ^ -1648482627;
        if ((var5 ^ var4) != -1648482627) {
            int var10000 = (-1681244855 ^ var4) + -2146436463;
        }

        return id_3643(var0, var1, var2, var3);
    }

    private static String id_6876(int var0) {
        int var1 = -1424020832;
        var1 = Integer.rotateLeft(var1 * -1672479815, 19) ^ 1920129994;
        int var2 = var1 ^ 3504490;
        if ((var2 ^ var1) != 3504490) {
            int var10000 = (-1423289398 ^ var1) - -1009055865;
        }

        return String.valueOf(var0);
    }

    private static String[] id_6874(String var0) {
        int var5 = -2106665341;
        var5 = Integer.rotateLeft(var5 * -478799787, 28) ^ -1581781365;
        int var6 = var5 ^ 374613928;
        if ((var6 ^ var5) != 374613928) {
            int var10000 = (-1808076501 ^ var5) + -654598186;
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

    private static boolean id_1755(NametagsModule var0, class_1657 var1) {
        int var2 = 303243474;
        var2 = Integer.rotateLeft(var2 * -537087675, 11) ^ -955968969;
        int var3 = var2 ^ 322407585;
        if ((var3 ^ var2) != 322407585) {
            int var10000 = (19180659 ^ var2) - 364545963;
        }

        return var0.id_6871(var1);
    }

    private static float id_4871(class_1657 var0) {
        int var1 = 1153178618;
        var1 = Integer.rotateLeft(var1 * 116731511, 14) ^ -918713722;
        int var2 = var1 ^ -2101251064;
        if ((var2 ^ var1) != -2101251064) {
            int var10000 = (-964857870 ^ var1) - -644021330;
        }

        return var0.method_6067();
    }

    private static Color id_6853() {
        int var0 = id_6800.id_6801(48051883);
        int var1 = var0 ^ 654614670;
        if ((var1 ^ var0) != 654614670) {
            int var10000 = Integer.rotateLeft(635016741 ^ var0, 7) - -1716073034;
            var10000 = (int)(-1771260352041522353L ^ var0 ^ -8268464767392783609L);
        }

        return Cls_217.id_1872();
    }

    private static boolean Cls_029(NametagsModule var0) {
        int var1 = -889010765;
        var1 = Integer.rotateLeft(var1 * -530172419, 5) ^ -1328125958;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1376572460;
        if ((var2 ^ var1) != 1376572460) {
            int var10000 = (-1727131233 ^ var1) - -1428258110;
        }

        return var0.id_6816();
    }

    private static double id_6794(class_1541 var0) {
        return -mc.field_1724.method_5739(var0);
    }
}
