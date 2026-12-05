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
import java.util.NoSuchElementException;
import net.minecraft.class_1297;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1429;
import net.minecraft.class_1541;
import net.minecraft.class_1657;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Nametags", category = ModuleCategory.Cls_213, desc = "Shows custom nametags for players and world entities")
public class NametagsModule extends ModuleBase {
    private static NametagsModule id_3831;
    public final Cls_019 id_6831 = new Cls_019(this, "Render For");
    public final Cls_658 id_10423 = new Cls_658(this.id_6831, "Players").id_0577();
    public final Cls_658 id_10424 = new Cls_658(this.id_6831, "Friends").id_0577();
    public final Cls_658 id_6579 = new Cls_658(this.id_6831, "Mobs");
    public final Cls_658 id_10425 = new Cls_658(this.id_6831, "Animals");
    public final Cls_658 Cls_675 = new Cls_658(this.id_6831, "TNT");
    public final Cls_019 id_6204 = new Cls_019(this, "Info To Render");
    public final Cls_658 id_9435 = new Cls_658(this.id_6204, "Name").id_0577();
    public final Cls_658 id_3750 = new Cls_658(this.id_6204, "Health").id_0577();
    public final Cls_658 id_10426 = new Cls_658(this.id_6204, "Absorption").id_0577();
    public final Cls_658 id_10427 = new Cls_658(this.id_6204, "Distance");
    public final Cls_658 id_10428 = new Cls_658(this.id_6204, "Ping");
    public final Cls_658 id_6610 = new Cls_658(this.id_6204, "Armor").id_0577();
    public final Cls_658 id_0165 = new Cls_658(this.id_6204, "Hand Items").id_0577();
    public final Cls_658 id_9282 = new Cls_658(this.id_6204, "Enchants").id_0577();
    public final Cls_658 id_9575 = new Cls_658(this.id_6204, "Effects");
    public final Cls_658 id_10429 = new Cls_658(this.id_6204, "Special Item").id_0577();
    public final Cls_366 id_10430 = new Cls_366(this, "Scale")
        .id_0154(Float.intBitsToFloat(Integer.reverse(-192930041) ^ -537604638))
        .id_0155(Float.intBitsToFloat(1069755851 - -1888821))
        .id_0156(Float.intBitsToFloat(Integer.reverse(-519472900) ^ 38952010))
        .id_0157(1.0F);
    public final Cls_366 id_10431 = new Cls_366(this, "Y Offset")
        .id_0154(Float.intBitsToFloat(Integer.reverse(1546428584) ^ -722127814))
        .id_0155(Float.intBitsToFloat(1517098791 - 407705383))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(-1933000123 ^ -1933033915, 14)))
        .id_0157(0.0F);
    public final Cls_214 id_6862 = new Cls_214(this, "Blur").id_0305(false);
    public final Cls_214 id_1393 = new Cls_214(this, "Item Ba".concat("ckgrounds"), NametagsModule::id_3184).id_0305(true);
    public final Cls_214 id_6317 = new Cls_214(this, "Item Gr".concat("ouping"), NametagsModule::id_0458).id_0305(true);
    public final Cls_214 id_10432 = new Cls_214(this, "Shulker".concat(" Preview"), NametagsModule::id_10433).id_0305(true);
    public final Cls_208 id_10434 = new Cls_208(this, "Fill Color")
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(-1678155985 - 1524195119),
                Float.intBitsToFloat(1030710697 ^ 2095539625),
                Float.intBitsToFloat(844856174 + 253002898),
                Float.intBitsToFloat(Integer.reverse(-1775433565) ^ -2043890583)
            )
        );
    public final Cls_208 id_7807 = new Cls_208(this, "Accent Color")
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(703308329 - -422469079),
                Float.intBitsToFloat(Integer.reverse(707243515) ^ -1663441836),
                Float.intBitsToFloat(-1141165699 - 2035626365),
                Float.intBitsToFloat(-604249484 - -1734679948)
            )
        );
    public final Cls_208 id_10435 = new Cls_208(this, "Friend Fill")
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(409926252 - -682689940),
                Float.intBitsToFloat(-379500821 ^ -1467922709),
                Float.intBitsToFloat(Integer.rotateLeft(-920790644 ^ -920660724, 13)),
                Float.intBitsToFloat(Integer.rotateLeft(-2146031574 ^ 1326852154, 26))
            )
        );
    private final Cls_392 id_9843 = new Cls_392(this);
    private final Cls_255<Cls_563> id_5492 = this::id_10436;
    private static final int id_10437 = -1290843375;
    private static final int id_9855 = -1806105188;
    private static final int id_0765 = -1793418241;
    private static final int id_10114 = 497522462;
    private static final int wokuwdtba8w29 = -1099776464;
    private static final int hwf4jr4j = 1674586513;

    public NametagsModule() {
        id_3831 = this;
    }



    public boolean id_3442() {
        int var1 = -983399259;
        var1 = Integer.rotateLeft(var1 * -1790599251, 26) ^ 1116383784;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1742746756;
        if ((var2 ^ var1) != -1742746756) {
            int var10000 = (1568493529 ^ var1) - 1035537012;
        }

        return this.id_6204.id_0524("Enchants");
    }

    private static boolean id_3466(Cls_019 var0, String var1) {
        int var2 = id_2470.id_10438(756106529);
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 20);
        int var3 = var2 ^ -2005417592;
        if ((var3 ^ var2) != -2005417592) {
            int var10000 = Integer.rotateLeft(-1520008023 ^ var2, 7) + 197636018;
            var10000 = (int)(7481651696781028175L ^ var2 ^ -6316154328927608199L);
        }

        return var0.id_0524(var1);
    }

    public float id_6797() {
        int var1 = -1558224922;
        var1 = Integer.rotateLeft(var1 * -1770656747, 22) ^ 2088097869;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 694681626;
        if ((var2 ^ var1) != 694681626) {
            int var10000 = (-1971888132 ^ var1) - -1390941899;
        }

        return this.id_10431.id_0175();
    }

    private static boolean id_10439(Cls_019 var0, String var1) {
        int var2 = 1106897380;
        var2 = Integer.rotateLeft(var2 * -1165136351, 25) ^ -1254180131;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ 795302289;
        if ((var3 ^ var2) != 795302289) {
            int var10000 = (1855893621 ^ var2) + 791896605;
        }

        return var0.id_0524(var1);
    }

    public Color Cls_744() {
        int var1 = id_2470.id_10438(1053429663);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 19);
        int var2 = var1 ^ 1388280098;
        if ((var2 ^ var1) != 1388280098) {
            int var10000 = (Integer.rotateLeft(1819637437 ^ var1, 16) - 647430174) * 1819637437;
            var10000 = (int)(-5852471145808991409L ^ var1 ^ 5508046492733599838L);
        }

        return new Color(id_10440(Cls_219(this.id_7807)), true);
    }

    private static float id_10194(Cls_366 var0) {
        int var1 = id_2470.id_10438(182259131);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -463913900;
        if ((var2 ^ var1) != -463913900) {
            int var10000 = Integer.rotateRight(-293326353 ^ var1, 16) - -429937876;
        }

        return var0.id_0175();
    }

    public boolean id_2108() {
        int var1 = id_2470.id_10438(-158205742);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 22);
        int var2 = var1 ^ -983246851;
        if ((var2 ^ var1) != -983246851) {
            int var10000 = Integer.rotateRight(871706415 ^ var1, 9) - 1326339564;
        }

        return this.id_6204.id_0524("Hand Items");
    }

    public boolean id_9458(class_1657 var1) {
        if (var1 != null && var1 != mc.field_1724 && var1.method_5805()) {
            if (((AntiBotModule)Moondlc.getInstance().getModuleManager().id_0006(AntiBotModule.class)).id_0007() && AntiBotModule.id_3137(var1)) {
                return false;
            }

            boolean var2 = this.id_6871(var1);
            return var2 ? this.id_6831.id_0524("Friends") : this.id_6831.id_0524("Players");
        } else {
            return false;
        }
    }

    private static String id_8089(String var0, int var1, int var2, int var3) {
        int var4 = 1493422230;
        var4 = Integer.rotateLeft(var4 * -1619729973, 22) ^ 1503332582;
        var4 = var1 ^ var4;
        var4 = var2 ^ var4;
        int var5 = var4 ^ -2124825785;
        if ((var5 ^ var4) != -2124825785) {
            int var10000 = (-665162799 ^ var4) + -478256289;
        }

        return id_9599(var0, var1, var2, var3);
    }

    private static CallSite id_10441(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1003526105;
            var15 = Integer.rotateLeft(var15 * 1853088859, 8) ^ 1747834861;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 18);
            int var16 = var15 ^ 1883766251;
            if ((var16 ^ var15) != 1883766251) {
                int var10000 = (-1268214324 ^ var15) - 1139957517;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_0765 ^ var1.hashCode() ^ var5 + id_10114 ^ var8 * 685104417 ^ id_0765, 21) ^ id_10114);
            }

            String[] var9 = id_10442(new String(var7));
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

    public static NametagsModule id_10443() {
        int var0 = -639863941;
        var0 = Integer.rotateLeft(var0 * 40653413, 15) ^ -2122433961;
        int var1 = var0 ^ 1050474638;
        if ((var1 ^ var0) != 1050474638) {
            int var10000 = (-415200267 ^ var0) + 1477453986;
        }

        return id_3831;
    }

    private static CallSite raw2ctgtn1(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ wokuwdtba8w29 ^ var1.hashCode() ^ var5 + hwf4jr4j ^ var8 * -1997777997 ^ wokuwdtba8w29, 7)
                        ^ hwf4jr4j
                );
            }

            String[] var9 = cybx9hfzb37(new String(var7));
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

    private static boolean id_0458() {
        int var0 = id_2470.id_10438(-1108789229);
        int var1 = var0 ^ -1349657383;
        if ((var1 ^ var0) != -1349657383) {
            int var10000 = Integer.rotateRight(308602058 ^ var0, 5) + 1049973681;
        }

        return true;
    }

    private static boolean id_3184() {
        int var0 = -1822873704;
        var0 = Integer.rotateLeft(var0 * 1524400739, 20) ^ -211573709;
        int var1 = var0 ^ 765999206;
        if ((var1 ^ var0) != 765999206) {
            int var10000 = (-1091493890 ^ var0) - 935240578;
        }

        return true;
    }

    private static boolean id_10433() {
        int var0 = 967270478;
        var0 = Integer.rotateLeft(var0 * -1626115029, 3) ^ -1184048567;
        int var1 = var0 ^ 565410468;
        if ((var1 ^ var0) != 565410468) {
            int var10000 = (403970794 ^ var0) + -244745320;
        }

        return true;
    }

    public boolean id_6869(class_1297 var1) {
        if (!(var1 instanceof class_1309 var2 && var1 != mc.field_1724 && var2.method_5805())) {
            return false;
        } else if (var1 instanceof class_1657 var3) {
            return this.id_9458(var3);
        } else {
            return var1 instanceof class_1429 ? this.id_6831.id_0524("Animals") : var1 instanceof class_1308 && this.id_6831.id_0524("Mobs");
        }
    }

    public boolean id_6870(class_1297 var1) {
        return var1 instanceof class_1541 && this.id_6831.id_0524("TNT");
    }

    public boolean id_6871(class_1657 var1) {
        int var2 = 526138986;
        var2 = Integer.rotateLeft(var2 * -1624019941, 8) ^ 473112187;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 5);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 688603323;
        if ((var3 ^ var2) != 688603323) {
            int var10000 = (911703761 ^ var2) - 1799824895;
        }

        return id_10444(Moondlc.getInstance()).id_0177(var1.method_7334().getName());
    }

    private void id_10436(Cls_563 var1) {
        int var4 = 0;
        int var2 = 939306529;
        var2 = Integer.rotateLeft(var2 * 825227695, 10) ^ 489825488;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = Integer.reverse(Integer.reverse(var2 - 491728492));

        while (true) {
            var4 = var2 - var3;
            if (var4 > -1014859295) {
                if (var4 > 491728492) {
                    if (var4 > 794271172) {
                        if (var4 == 1122995800) {
                            int var40 = (Integer.rotateRight(1312055898 ^ var2, 12) + 2092271649) * 1312055899;
                            var3 = (int)(var2 - 1943492826 ^ -3658646446308124056L ^ -3658646446308124056L);
                            var40 = (Integer.rotateRight(103950014 ^ var2, 3) - -999272387) * 103950015;

                            try {
                                var4 -= 2;
                                if ((-3211868278550989881L ^ var2 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var3 = Integer.reverse(Integer.reverse(var2 - 491728492));
                            } catch (IllegalStateException var5) {
                                var3 = var2 - 491728492;
                            }

                            var4 -= 2;
                            continue;
                        }

                        if (var4 == 1544897903) {
                            int var37 = (Integer.rotateLeft(1465212892 ^ var2, 13) - -1749796129) * 1465212893;
                            var37 = (int)(-4553768866714578708L ^ var2 ^ 8926029796769410122L);
                            var3 = var2 - 1108365517 + -1242808962 - -1242808962;
                            var37 = (int)(-2320771633634416191L ^ var2 ^ 1264742275920171588L);
                            var3 = var2 - 491728492;
                            var4++;
                            continue;
                        }

                        int var10000 = Integer.rotateRight(1107777198 ^ var2, 11) - 54599245;
                        if (var4 == 1748638952) {
                            var10000 = Integer.rotateRight(-909442942 ^ var2, 12) + 1945284345;
                            var3 = var2 - 491728492;
                            var4 += 3;
                            continue;
                        }
                    } else {
                        if (var4 == 553979882) {
                            int var45 = (Integer.rotateLeft(165303376 ^ var2, 4) + 902681835) * 165303377;

                            try {
                                var4 -= 3;
                                if ((1725802830031685683L ^ var2 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var3 = Integer.reverse(Integer.reverse(var2 - 491728492));
                            } catch (NoSuchElementException var9) {
                                var3 = (int)(var2 - 491728492 ^ 7891842693887914798L ^ 7891842693887914798L);
                            }

                            var4--;
                            continue;
                        }

                        if (var4 == 794271172) {
                            int var44 = (Integer.rotateLeft(-510762824 ^ var2, 15) + 1419466115) * -510762823;

                            try {
                                var3 = (int)(var2 - 491728492 ^ -5765391137767375135L ^ -5765391137767375135L);
                            } catch (IllegalArgumentException var7) {
                                var3 = var2 - 491728492 + -2057335300 - -2057335300;
                            }

                            var4 += 2;
                            continue;
                        }

                        int var42 = (Integer.rotateLeft(1151516281 ^ var2, 11) + 1410510818) * 1151516281;
                        var42 = (int)(-8786504988087751857L ^ var2 ^ -2452065848643771919L);
                    }
                } else if (var4 > -491827306) {
                    if (var4 == -208678955) {
                        int var50 = Integer.rotateLeft(2089636705 ^ var2, 18) + 427472890;
                        var50 = (int)(-4737789710723388593L ^ var2 ^ 560842302067102126L);
                        return;
                    }

                    if (var4 == 491728492) {
                        int var46 = (Integer.rotateLeft(1904489973 ^ var2, 17) - -1017108506) * 1904489973;
                        var46 = (int)(-5533063808214045873L ^ var2 ^ -3827915534805447748L);
                        if (!Cls_834.id_0021()) {
                            try {
                                var4 += 2;
                                if ((6847142272310219893L ^ var2 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var3 = Integer.reverse(Integer.reverse(var2 - -1070444635));
                            } catch (IllegalStateException var11) {
                                var3 = var2 - -1070444635 + 9761451 - 9761451;
                            }

                            var4--;
                        } else {
                            var3 = var2 - 350632696 + -193591504 - -193591504;
                            var46 = (Integer.rotateLeft(2037858969 ^ var2, 18) + -1177636926) * 2037858969;
                            var46 = (int)(-4916263228417971377L ^ var2 ^ 2609980132520680026L);
                            var3 = var2 - -1904548085;
                            var4++;
                        }
                        continue;
                    }
                } else {
                    if (var4 == -786562624) {
                        int var58 = (Integer.rotateRight(1580727634 ^ var2, 14) + 1831160873) * 1580727635;

                        try {
                            var3 = var2 - 491728492 + 582105633 - 582105633;
                        } catch (IllegalStateException var8) {
                            var3 = (int)(var2 - 491728492 ^ -6548216931410970749L ^ -6548216931410970749L);
                        }
                        continue;
                    }

                    if (var4 == -491827306) {
                        int var52 = (Integer.rotateLeft(-1622272999 ^ var2, 6) + 1322389058) * -1622272999;
                        var52 = (int)(6772492604108237647L ^ var2 ^ -8558946943358134744L);
                        var3 = var2 - 1806497439;
                        var52 = Integer.rotateLeft(252508393 ^ var2, 4) + -688929934;
                        var52 = (int)(-3621361581157979313L ^ var2 ^ 5825550266463172269L);
                        var3 = Integer.reverse(Integer.reverse(var2 - -2028400041));
                        var52 = (Integer.rotateLeft(184679377 ^ var2, 4) + 1503337866) * 184679377;
                        var52 = (int)(-3912689178485920945L ^ var2 ^ 6244385031808630455L);
                        var3 = var2 - 491728492 + 932172433 - 932172433;
                        continue;
                    }
                }
            } else if (var4 > -1798235675) {
                if (var4 > -1070444635) {
                    if (var4 == -1052723963) {
                        int var67 = (Integer.rotateRight(-56199681 ^ var2, 18) - -1668945636) * -56199681;
                        var3 = var2 - 423902201 + 1933819177 - 1933819177;
                        var67 = Integer.rotateRight(948281475 ^ var2, 10) + -594800872;
                        var3 = var2 - 491728492 + 1612917995 - 1612917995;
                        continue;
                    }

                    if (var4 == -1019617045) {
                        int var63 = Integer.rotateRight(2058728930 ^ var2, 18) + -530668135;
                        var3 = var2 - 1811276262;
                        var63 = Integer.rotateRight(-542576918 ^ var2, 14) + 433229201;
                        var3 = var2 - 491728492 ^ -1988120791 ^ -1988120791;
                        var63 = (Integer.rotateLeft(-574323659 ^ var2, 14) - -550919770) * -574323659;
                        var63 = (int)(2267045676943993679L ^ var2 ^ -6241844935075982531L);
                        continue;
                    }

                    int var59 = Integer.rotateRight(373734187 ^ var2, 5) + -1225897616;
                    if (var4 == -1014859295) {
                        var59 = (Integer.rotateLeft(1228758261 ^ var2, 12) - -489955098) * 1228758261;
                        var59 = (int)(-8390220639292298417L ^ var2 ^ 1792576800152926926L);
                        var3 = var2 - 491728492 ^ 55282963 ^ 55282963;
                        var59 = (Integer.rotateLeft(-2014055172 ^ var2, 3) - 2062043583) * -2014055171;
                        var4 -= 5;
                        continue;
                    }
                } else {
                    if (var4 == -1122646711) {
                        int var70 = Integer.rotateRight(749122919 ^ var2, 8) - 1821218484;

                        try {
                            var4 -= 4;
                            if ((-164852876134725211L ^ var2 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var3 = Integer.reverse(Integer.reverse(var2 - 491728492));
                        } catch (IllegalArgumentException var6) {
                            var3 = var2 - 491728492;
                        }
                        continue;
                    }

                    if (var4 == -1070444635) {
                        int var69 = (Integer.rotateRight(-1533868589 ^ var2, 7) + -232041528) * -1533868589;
                        Cls_834.id_0022();
                        throw null;
                    }
                }
            } else if (var4 > -1904548085) {
                if (var4 == -1825622917) {
                    int var73 = (Integer.rotateLeft(-1283820296 ^ var2, 9) + -1070479037) * -1283820295;
                    this.id_9843.id_6830(var1.id_2258(), var1.id_4535());
                    return;
                }

                if (var4 == -1798235675) {
                    int var71 = Integer.rotateLeft(-1290893747 ^ var2, 9) - -1289756018;
                    var71 = (int)(8195469884077173583L ^ var2 ^ -5940103760042176855L);

                    try {
                        var4++;
                        var3 = (int)(var2 - 491728492 ^ 2016468144954145351L ^ 2016468144954145351L);
                    } catch (IllegalStateException var10) {
                        var3 = Integer.reverse(Integer.reverse(var2 - 491728492));
                    }

                    var4++;
                    continue;
                }
            } else {
                if (var4 == -2044113499) {
                    int var77 = Integer.rotateRight(-1177893781 ^ var2, 10) + -2081724368;
                    var3 = var2 - -297639359 + 1152564500 - 1152564500;
                    var77 = Integer.rotateRight(64179531 ^ var2, 3) + 2062809936;
                    var3 = var2 - 491728492 + 1394630823 - 1394630823;
                    var77 = (Integer.rotateRight(60692982 ^ var2, 3) - 1954726917) * 60692983;
                    var4 -= 4;
                    continue;
                }

                if (var4 == -1904548085) {
                    int var76 = (Integer.rotateRight(281512562 ^ var2, 5) + 210199305) * 281512563;
                    if (!mc.field_1690.field_1842) {
                        var3 = var2 - -1825622917 ^ 258141648 ^ 258141648;
                        var4 -= 3;
                    } else {
                        try {
                            if ((8066892749661416843L ^ var2 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var3 = var2 - -208678955 + -389889835 - -389889835;
                        } catch (IllegalArgumentException var12) {
                            var3 = (int)(var2 - -208678955 ^ 6888001523950976469L ^ 6888001523950976469L);
                        }
                    }
                    continue;
                }

                int var74 = (Integer.rotateLeft(-639788588 ^ var2, 14) - 1714634727) * -639788587;
            }

            int var75 = Integer.rotateLeft(-861763060 ^ var2, 12) - -871606609;
            var3 = Integer.reverse(Integer.reverse(var2 - 491728492));
        }
    }

    public boolean id_6820() {
        boolean var1 = false;
        int var4 = 0;
        int var2 = 1058513399;
        var2 = Integer.rotateLeft(var2 * 167678331, 8) ^ 1633405095;
        int var3 = (int)(var2 ^ -133974905 ^ -370472987879888404L ^ -370472987879888404L);

        while (true) {
            var4 = var3 ^ var2;
            if (var4 > -259012033) {
                if (var4 > 541021169) {
                    if (var4 > 1433884731) {
                        if (var4 == 1473428166) {
                            int var33 = (Integer.rotateRight(473543570 ^ var2, 6) + 1868193257) * 473543571;
                            var3 = var2 ^ 835242220;
                            var33 = Integer.rotateRight(-94056277 ^ var2, 18) + 1452467184;
                            var3 = var2 ^ -133974905;
                            var33 = (Integer.rotateLeft(-1380609283 ^ var2, 8) - 224029662) * -1380609283;
                            var33 = (int)(8000430059046628175L ^ var2 ^ -8867443517832989729L);
                            var4 += 2;
                            continue;
                        }

                        if (var4 == 1747433511) {
                            int var10000 = (Integer.rotateLeft(1698865852 ^ var2, 15) - 1198478335) * 1698865853;
                            var3 = var2 ^ -133974905 ^ -1358913392 ^ -1358913392;
                            continue;
                        }
                    } else {
                        if (var4 == 843289245) {
                            int var40 = (Integer.rotateRight(-1571556173 ^ var2, 7) + -1400356632) * -1571556173;
                            var3 = (var2 ^ -315945705) + 1426430269 - 1426430269;
                            var40 = Integer.rotateLeft(1757369741 ^ var2, 16) - -1282868402;
                            var40 = (int)(-6193017178563482801L ^ var2 ^ 725223688466135498L);
                            var3 = (var2 ^ -670483740) + -56557723 - -56557723;
                            var40 = Integer.rotateLeft(-1370155892 ^ var2, 8) - 548084783;
                            var3 = var2 ^ -133974905;
                            continue;
                        }

                        if (var4 == 1433884731) {
                            int var39 = Integer.rotateRight(474117543 ^ var2, 6) - 1885986420;

                            try {
                                var4 -= 4;
                                if ((-4983883803406461591L ^ var2 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var3 = (var2 ^ -133974905) + 1065255029 - 1065255029;
                            } catch (IllegalArgumentException var5) {
                                var3 = var2 ^ -133974905 ^ 1545210374 ^ 1545210374;
                            }

                            var4 += 5;
                            continue;
                        }

                        int var37 = (Integer.rotateLeft(-760143275 ^ var2, 13) - -2016360570) * -760143275;
                        var37 = (int)(1153920308509731663L ^ var2 ^ -1900374894290825770L);
                    }
                } else if (var4 > 274110737) {
                    if (var4 == 511024573) {
                        return var1;
                    }

                    if (var4 == 541021169) {
                        int var45 = (Integer.rotateLeft(1483646205 ^ var2, 14) - -1178363426) * 1483646205;
                        var45 = (int)(-7287938276574041265L ^ var2 ^ -1661684114040252311L);
                        var3 = var2 ^ -576788539 ^ -1339450749 ^ -1339450749;
                        var45 = (Integer.rotateRight(147894366 ^ var2, 4) - 363002525) * 147894367;
                        var3 = (int)(var2 ^ 759003114 ^ -4588213480799939480L ^ -4588213480799939480L);
                        var45 = (Integer.rotateRight(-1587795626 ^ var2, 7) - -1903779675) * -1587795625;
                        var3 = var2 ^ -133974905 ^ 1563211226 ^ 1563211226;
                        var4--;
                        continue;
                    }

                    int var44 = Integer.rotateRight(-1983394141 ^ var2, 4) + -1282431752;
                } else {
                    if (var4 == -133974905) {
                        int var53 = (Integer.rotateLeft(951775484 ^ var2, 10) - -486486593) * 951775485;
                        if (Cls_834.id_0025()) {
                            try {
                                if ((2006517165325065661L ^ var2 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var3 = var2 ^ -758186012;
                            } catch (IllegalStateException var9) {
                                var3 = var2 ^ -758186012;
                            }

                            var4 -= 2;
                        } else {
                            var3 = Integer.reverse(Integer.reverse(var2 ^ -2053630396));
                            var4 += 4;
                        }
                        continue;
                    }

                    if (var4 == 274110737) {
                        int var50 = (Integer.rotateRight(975043890 ^ var2, 10) + 234833993) * 975043891;
                        var3 = (int)(var2 ^ 152305821 ^ -1713268769359354355L ^ -1713268769359354355L);
                        var50 = Integer.rotateRight(240866991 ^ var2, 4) - -1049813396;
                        var3 = var2 ^ -1096328720;
                        var50 = (Integer.rotateRight(1408191062 ^ var2, 13) - 777494437) * 1408191063;
                        var3 = var2 ^ -133974905 ^ 707221932 ^ 707221932;
                        var4 -= 5;
                        continue;
                    }

                    int var49 = Integer.rotateRight(2087863683 ^ var2, 18) + 372509208;
                }
            } else if (var4 > -1145002082) {
                if (var4 > -807579234) {
                    if (var4 == -758186012) {
                        int var57 = (Integer.rotateRight(1380545782 ^ var2, 13) - -79509243) * 1380545783;
                        throw null;
                    }

                    if (var4 == -259012033) {
                        int var54 = Integer.rotateLeft(200274313 ^ var2, 4) + 1986780882;
                        var54 = (int)(-3936885271884928177L ^ var2 ^ 4762700754403737451L);
                        var3 = (var2 ^ 926588642) + -1957111110 - -1957111110;
                        var54 = Integer.rotateRight(8080898 ^ var2, 3) + 323752313;

                        try {
                            if ((9194433875425081085L ^ var2 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var3 = var2 ^ -133974905 ^ 370041999 ^ 370041999;
                        } catch (IllegalArgumentException var6) {
                            var3 = var2 ^ -133974905;
                        }

                        var4 += 3;
                        continue;
                    }
                } else {
                    if (var4 == -1032915982) {
                        int var61 = Integer.rotateRight(1998537667 ^ var2, 17) + 1898370008;

                        try {
                            if ((4276028523073301715L ^ var2 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var3 = var2 ^ -133974905;
                        } catch (NoSuchElementException var8) {
                            var3 = var2 ^ -133974905;
                        }
                        continue;
                    }

                    if (var4 == -807579234) {
                        int var58 = Integer.rotateLeft(640598721 ^ var2, 7) + -1543031654;
                        var58 = (int)(-1973582706439296177L ^ var2 ^ 2632498130657502441L);
                        var3 = var2 ^ 1388142699;
                        var58 = (Integer.rotateRight(1596891890 ^ var2, 14) + -1962714487) * 1596891891;
                        var3 = (var2 ^ -133974905) + 724837988 - 724837988;
                        var4 -= 2;
                        continue;
                    }
                }
            } else {
                if (var4 == -2053630396) {
                    int var69 = (Integer.rotateRight(-441342370 ^ var2, 15) - -723467107) * -441342369;
                    var1 = id_2053(this.id_6204, "Health");
                    var3 = Integer.reverse(Integer.reverse(var2 ^ 511024573));
                    var69 = (Integer.rotateRight(427503839 ^ var2, 6) - 440961596) * 427503839;
                    var4 += 2;
                    continue;
                }

                if (var4 == -1701294772) {
                    int var65 = (Integer.rotateRight(-1207667625 ^ var2, 10) - 1290253764) * -1207667625;
                    var3 = (var2 ^ -255613556) + -626631881 - -626631881;
                    var65 = Integer.rotateRight(2057726147 ^ var2, 18) + -561754408;
                    var3 = Integer.reverse(Integer.reverse(var2 ^ -133974905));
                    var65 = Integer.rotateLeft(674468293 ^ var2, 8) - -493074922;
                    var65 = (int)(-1548886461786035377L ^ var2 ^ -9043083903300503341L);
                    var4 -= 4;
                    continue;
                }

                int var62 = Integer.rotateRight(-2092251282 ^ var2, 3) - -362035827;
                if (var4 == -1145002082) {
                    id_2470.id_10445(1606080512, var2);
                    var62 = (int)(-4499762634596647915L ^ var2 ^ -4755183113413579062L);

                    try {
                        var4 += 3;
                        if ((-8941652078720340407L ^ var2 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var3 = Integer.reverse(Integer.reverse(var2 ^ -133974905));
                    } catch (IllegalArgumentException var7) {
                        var3 = var2 ^ -133974905 ^ -807684530 ^ -807684530;
                    }
                    continue;
                }
            }

            int var63 = Integer.rotateRight(-27171157 ^ var2, 18) + -769061392;
            var3 = var2 ^ -133974905;
        }
    }

    public boolean id_6816() {
        int var1 = 1978994364;
        var1 = Integer.rotateLeft(var1 * 1679063277, 28) ^ 641685381;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -2075206481;
        if ((var2 ^ var1) != -2075206481) {
            int var10000 = (-239349229 ^ var1) - -1078123138;
        }

        return this.id_6204.id_0524(id_9599("ç‹ìžá†§æŸ³", id_10446(-304907079 ^ 51074884, 12), -2145137807 + -1333791412, -2010934672 ^ 349730762));
    }

    public boolean id_0476() {
        int var1 = -1577215709;
        var1 = Integer.rotateLeft(var1 * 2030556273, 11) ^ -1556091329;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 16);
        int var2 = var1 ^ -1587321769;
        if ((var2 ^ var1) != -1587321769) {
            int var10000 = (10419572 ^ var1) + 2045117664;
        }

        return id_7055(this.id_6204, id_9599("å·„\uec4bãº¯ä£¯é­…â–ªçŸºè™”í‚æ‹º", id_10447(-1419644322) ^ -195294854, 47021721 - -255803801, 1122666571 + 911379307));
    }

    public boolean id_1524() {
        int var3 = 0;
        int var1 = 887676205;
        var1 = Integer.rotateLeft(var1 * 1013116765, 14) ^ -1319310522;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 23);
        int var2 = 1142647198 + var1 ^ 1690336395 ^ 1690336395;

        while (true) {
            var3 = var2 - var1;
            switch (var3 & 7) {
                case 0:
                    if (var3 == -1214249536) {
                        int var68 = Integer.rotateRight(887527586 ^ var1, 9) + 1816795865;
                        var2 = 1142647198 + var1;
                        var3 += 5;
                        continue;
                    }
                case 1:
                default:
                    break;
                case 2:
                    if (var3 == -1362361454) {
                        int var64 = (Integer.rotateLeft(1657939124 ^ var1, 15) - -70250233) * 1657939125;
                        var2 = (int)(-1544474531 + var1 ^ 5814325827208261734L ^ 5814325827208261734L);
                        var64 = (Integer.rotateLeft(1768224848 ^ var1, 16) + -946360085) * 1768224849;

                        try {
                            var3 -= 2;
                            var2 = 1142647198 + var1;
                        } catch (NoSuchElementException var5) {
                            var2 = 1142647198 + var1;
                        }
                        continue;
                    }

                    if (var3 == -1169807110) {
                        int var60 = (Integer.rotateLeft(-896664679 ^ var1, 12) + -1953556798) * -896664679;
                        var60 = (int)(594287839367457615L ^ var1 ^ 6212859834417135023L);
                        var2 = -1345578826 + var1 + 147182455 - 147182455;
                        var60 = Integer.rotateLeft(-340835188 ^ var1, 16) - -1902711761;
                        var2 = 400577009 + var1 ^ -749319550 ^ -749319550;
                        var60 = (Integer.rotateLeft(-1357050028 ^ var1, 8) - 954366567) * -1357050027;
                        var2 = 1142647198 + var1;
                        continue;
                    }

                    int var59 = (Integer.rotateLeft(-878703112 ^ var1, 12) + -1396748221) * -878703111;
                    break;
                case 3:
                    if (var3 == -24594925) {
                        int var57 = Integer.rotateLeft(1867352077 ^ var1, 16) - 2126584014;
                        var57 = (int)(-5908962197818250417L ^ var1 ^ -5687902180909451729L);
                        throw null;
                    }

                    if (var3 == 1179214011) {
                        int var56 = (Integer.rotateRight(-955664006 ^ var1, 11) + 512431361) * -955664005;

                        try {
                            var3 += 4;
                            if ((7528058199102618751L ^ var1 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var2 = 1142647198 + var1;
                        } catch (NoSuchElementException var6) {
                            var2 = 1142647198 + var1;
                        }

                        var3 += 3;
                        continue;
                    }

                    int var55 = Integer.rotateLeft(1214097416 ^ var1, 12) + -944441293;
                    break;
                case 4:
                    if (var3 == -430984020) {
                        int var54 = (Integer.rotateLeft(291481168 ^ var1, 5) + 519226091) * 291481169;

                        try {
                            var3 += 4;
                            var2 = 1142647198 + var1;
                        } catch (UnsupportedOperationException var7) {
                            var2 = 1142647198 + var1 + 1003998295 - 1003998295;
                        }

                        var3--;
                        continue;
                    }

                    if (var3 == -53700404) {
                        int var50 = Integer.rotateLeft(2040637924 ^ var1, 18) - -1091489321;
                        var2 = -776165173 + var1;
                        var50 = (Integer.rotateRight(1132772575 ^ var1, 11) - 829455932) * 1132772575;
                        var50 = (int)(-538567467070149622L ^ var1 ^ -4464413219197133604L);
                        var2 = 1921341955 + var1 + 344792016 - 344792016;
                        var50 = (int)(3812916278316185168L ^ var1 ^ -7260292854410918907L);
                        var2 = 1142647198 + var1;
                        var3 -= 4;
                        continue;
                    }

                    if (var3 == 1473665972) {
                        int var48 = (Integer.rotateLeft(672921073 ^ var1, 8) + -541038742) * 672921073;
                        var48 = (int)(-1537596865370592433L ^ var1 ^ 5397708301862992003L);
                        return this.id_6204.id_0524("Distance");
                    }
                    break;
                case 5:
                    if (var3 == 1885381101) {
                        int var43 = (Integer.rotateLeft(-252797731 ^ var1, 17) - 826449406) * -252797731;
                        var43 = (int)(3628831338076105551L ^ var1 ^ -7444306035583891095L);
                        var2 = 992888709 + var1 + -625427901 - -625427901;
                        var43 = (Integer.rotateRight(-198349262 ^ var1, 17) + -1780615351) * -198349261;
                        var2 = -62719971 + var1;
                        var43 = (Integer.rotateLeft(-142206887 ^ var1, 17) + -40201726) * -142206887;
                        var43 = (int)(3833889724080384847L ^ var1 ^ -7946457394035701832L);
                        var2 = 1142647198 + var1;
                        continue;
                    }

                    if (var3 == 2106816197) {
                        int var40 = (Integer.rotateRight(-166531969 ^ var1, 17) - -794279268) * -166531969;
                        var2 = (int)(668129944 + var1 ^ 4281148861005390025L ^ 4281148861005390025L);
                        var40 = (Integer.rotateRight(-1158718625 ^ var1, 10) - -1487294532) * -1158718625;
                        var40 = (int)(-3655482535833191391L ^ var1 ^ -4507981479650511013L);
                        var2 = Integer.reverse(Integer.reverse(1142647198 + var1));
                        continue;
                    }
                    break;
                case 6:
                    if (var3 == -1017581882) {
                        int var37 = (Integer.rotateLeft(1424325912 ^ var1, 13) + 1277674787) * 1424325913;
                        var2 = Integer.reverse(Integer.reverse(403212392 + var1));
                        var37 = (Integer.rotateLeft(875262520 ^ var1, 9) + 1436578819) * 875262521;
                        var2 = (int)(1430639290 + var1 ^ 4992022664406176856L ^ 4992022664406176856L);
                        var37 = Integer.rotateRight(602301187 ^ var1, 7) + 1564712088;
                        var2 = Integer.reverse(Integer.reverse(1142647198 + var1));
                        var3++;
                        continue;
                    }

                    if (var3 == 1142647198) {
                        int var35 = Integer.rotateLeft(1526747624 ^ var1, 14) + 157780563;
                        if (!Cls_834.id_0025()) {
                            var2 = 1473665972 + var1 ^ 1353723250 ^ 1353723250;
                            var35 = (Integer.rotateLeft(1487607804 ^ var1, 14) - -1055553857) * 1487607805;
                            var3 -= 2;
                        } else {
                            try {
                                if ((3448478891856158413L ^ var1 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var2 = -24594925 + var1 + 327905121 - 327905121;
                            } catch (UnsupportedOperationException var8) {
                                var2 = -24594925 + var1 ^ -39922373 ^ -39922373;
                            }

                            var3--;
                        }
                        continue;
                    }
                    break;
                case 7:
                    if (var3 == 1194773591) {
                        int var33 = Integer.rotateRight(1703972066 ^ var1, 15) + 1356770969;
                        var2 = -285470542 + var1 + -1488682056 - -1488682056;
                        var33 = Integer.rotateRight(-10326814 ^ var1, 18) + -246886759;
                        var2 = Integer.reverse(Integer.reverse(1142647198 + var1));
                        var3 += 2;
                        continue;
                    }

                    if (var3 == 1077227791) {
                        int var10000 = Integer.rotateRight(1089470375 ^ var1, 11) - -512912268;

                        try {
                            var3 += 5;
                            if ((-4119249557849253749L ^ var1 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var2 = 1142647198 + var1;
                        } catch (UnsupportedOperationException var4) {
                            var2 = 1142647198 + var1;
                        }
                        continue;
                    }
            }

            int var66 = (Integer.rotateLeft(-1991586311 ^ var1, 4) + -1536389022) * -1991586311;
            var66 = (int)(5474235041201843023L ^ var1 ^ 4249290396883565089L);
            var2 = Integer.reverse(Integer.reverse(1142647198 + var1));
        }
    }

    public boolean id_6832() {
        int var1 = id_2470.id_10438(-1737108014);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 20);
        int var2 = var1 ^ -52921021;
        if ((var2 ^ var1) != -52921021) {
            int var10000 = (Integer.rotateLeft(1689102481 ^ var1, 15) + 895813834) * 1689102481;
            var10000 = (int)(-6476450402663077041L ^ var1 ^ -1141518357078941201L);
        }

        return this.id_6831.id_0524("Items");
    }

    public boolean id_6865() {
        return this.id_6317.id_0195();
    }

    public boolean id_6843() {
        try {
            int var1 = 1111038698;
            var1 = Integer.rotateLeft(var1 * 1139399409, 3) ^ 9940299;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ -33018096;
            if ((var2 ^ var1) != -33018096) {
                int var10000 = (-1137625606 ^ var1) + 1983992132;
            }

            if ((855 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        return id_3466(this.id_6204, "Speci".concat("al Item"));
    }

    public boolean id_6872() {
        int var1 = id_2470.id_10438(114643568);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 4);
        int var2 = var1 ^ 490351539;
        if ((var2 ^ var1) != 490351539) {
            int var10000 = Integer.rotateRight(468679107 ^ var1, 6) + 1717394904;
        }

        return this.id_6204.id_0524("Effects");
    }

    public boolean id_6829() {
        int var1 = 1817016728;
        var1 = Integer.rotateLeft(var1 * 1620809325, 22) ^ 2035650224;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1688158348;
        if ((var2 ^ var1) != -1688158348) {
            int var10000 = (-147994900 ^ var1) + 1232455623;
        }

        char var5 = id_10448(this.id_6204, id_9599("é‚ â„¿\uf3d5è–‹å˜¡", id_10449(1382175935) ^ -614364451, -23122773 ^ 294763520, Integer.rotateLeft(1125928716 ^ 1090227440, 3))) ? '\1' : '\0';
        if (Cls_834.id_0661() == 0) {
            var5 ^= '\u813E';
        }

        return var5 != 0;
    }

    public boolean Cls_402() {
        int var1 = -485954226;
        var1 = Integer.rotateLeft(var1 * 702293265, 23) ^ 43391365;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 18);
        int var2 = var1 ^ 1517806559;
        if ((var2 ^ var1) != 1517806559) {
            int var10000 = (-1182855535 ^ var1) + -1383915070;
        }

        return this.id_1393.id_0195();
    }

    public boolean id_5996() {
        int var1 = id_2470.id_10438(-578884761);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 950799543;
        if ((var2 ^ var1) != 950799543) {
            int var10000 = (Integer.rotateLeft(-439162928 ^ var1, 15) + -655904405) * -439162927;
        }

        return id_10439(this.id_6204, "Ping");
    }

    public List id_10450() {
        int var1 = -1160947230;
        var1 = Integer.rotateLeft(var1 * 1844868881, 14) ^ -1124053655;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 455434091;
        if ((var2 ^ var1) != 455434091) {
            int var10000 = (-1578629495 ^ var1) - -706103231;
        }

        return new ArrayList();
    }

    public float id_6858() {
        int var1 = -664795143;
        var1 = Integer.rotateLeft(var1 * 309971911, 25) ^ 1040580502;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -734927482;
        if ((var2 ^ var1) != -734927482) {
            int var10000 = (206692991 ^ var1) - 1083413185;
        }

        return id_10194(this.id_10430);
    }

    public Color id_6864() {
        int var3 = 0;
        int var1 = -176732841;
        var1 = Integer.rotateLeft(var1 * 2099679093, 16) ^ -440829727;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 22);
        int var2 = 454452828 * -686158615 + -1357164262 ^ var1;

        while (true) {
            switch (((var2 ^ var1) - -1357164262) * 1511492441) {
                case -1972179744:
                    int var54 = (Integer.rotateLeft(-529764171 ^ var1, 15) - 830424358) * -529764171;
                    var54 = (int)(2512690318484499279L ^ var1 ^ 4638851764651157612L);
                    var2 = (-1015459235 * -686158615 + -1357164262 ^ var1) + -905755327 - -905755327;
                    var54 = Integer.rotateLeft(-1074386207 ^ var1, 10) + 1127010426;
                    var54 = (int)(9026485634253253455L ^ var1 ^ -808251984653494440L);
                    var2 = -308360330 * -686158615 + -1357164262 ^ var1 ^ -75398277 ^ -75398277;
                    var54 = Integer.rotateRight(1165835911 ^ var1, 11) - 1854419348;
                    var2 = Integer.reverse(Integer.reverse(454452828 * -686158615 + -1357164262 ^ var1));
                    var3 -= 3;
                    break;
                case -1781789315:
                    int var51 = Integer.rotateRight(1083009454 ^ var1, 11) - -713200819;
                    var2 = (int)(-82026963 * -686158615 + -1357164262 ^ var1 ^ -4036628880433677485L ^ -4036628880433677485L);
                    var51 = (Integer.rotateLeft(1821834228 ^ var1, 16) - 715530695) * 1821834229;
                    var2 = 779284735 * -686158615 + -1357164262 ^ var1;
                    var51 = (Integer.rotateLeft(1526507732 ^ var1, 14) - 150343911) * 1526507733;
                    var2 = Integer.reverse(Integer.reverse(454452828 * -686158615 + -1357164262 ^ var1));
                    var3 += 2;
                    break;
                case -1759843188:
                    int var47 = (Integer.rotateLeft(-1155340424 ^ var1, 10) + -1382570301) * -1155340423;
                    var2 = (-121538572 * -686158615 + -1357164262 ^ var1) + -1261794195 - -1261794195;
                    var47 = Integer.rotateRight(1867461230 ^ var1, 16) - 2129967757;
                    var47 = (int)(-7499820416550083495L ^ var1 ^ 8021628012067062279L);
                    var2 = (int)(-503275330 * -686158615 + -1357164262 ^ var1 ^ 5605063109868571312L ^ 5605063109868571312L);
                    var47 = (int)(-5295653611234815019L ^ var1 ^ -2070937740718063403L);
                    var2 = (int)(454452828 * -686158615 + -1357164262 ^ var1 ^ 6240774712443914768L ^ 6240774712443914768L);
                    var3--;
                    break;
                case -1330782268:
                    int var46 = Integer.rotateRight(-229942073 ^ var1, 17) - 1534974804;
                    return new Color(this.id_10434.id_0337().Cls_623(), true);
                case -1023854060:
                    int var45 = Integer.rotateRight(-439100222 ^ var1, 15) + -653960519;

                    try {
                        var3 -= 4;
                        if ((-6083271304063029053L ^ var1 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var2 = 454452828 * -686158615 + -1357164262 ^ var1;
                    } catch (IllegalArgumentException var4) {
                        var2 = Integer.reverse(Integer.reverse(454452828 * -686158615 + -1357164262 ^ var1));
                    }

                    var3 += 2;
                    break;
                case -437351033:
                    int var43 = Integer.rotateRight(335961478 ^ var1, 5) - 1898115701;
                    var2 = -179909556 * -686158615 + -1357164262 ^ var1 ^ -629446492 ^ -629446492;
                    var43 = (Integer.rotateLeft(1266253492 ^ var1, 12) - 672397063) * 1266253493;
                    var2 = Integer.reverse(Integer.reverse(454452828 * -686158615 + -1357164262 ^ var1));
                    var3 += 2;
                    break;
                case -281130908:
                    int var40 = Integer.rotateRight(-498660406 ^ var1, 15) + 1794641073;
                    var2 = (int)(1819217023 * -686158615 + -1357164262 ^ var1 ^ -3846978393568372766L ^ -3846978393568372766L);
                    var40 = Integer.rotateRight(-197016146 ^ var1, 17) - -1739288755;
                    var2 = (454452828 * -686158615 + -1357164262 ^ var1) + -516337039 - -516337039;
                    var40 = (Integer.rotateLeft(-578138340 ^ var1, 14) - -669174881) * -578138339;
                    var3 -= 2;
                    break;
                case -164369275:
                    int var38 = (Integer.rotateLeft(-586160784 ^ var1, 14) + -917870645) * -586160783;
                    var2 = -813744566 * -686158615 + -1357164262 ^ var1;
                    var38 = Integer.rotateRight(-1013126289 ^ var1, 11) - -1268899412;
                    var2 = (int)(454452828 * -686158615 + -1357164262 ^ var1 ^ 2047286334628487614L ^ 2047286334628487614L);
                    var3 += 2;
                    break;
                case 325122364:
                    int var35 = Integer.rotateLeft(-511233400 ^ var1, 15) + 1404878259;
                    var2 = (232286040 * -686158615 + -1357164262 ^ var1) + 1663230077 - 1663230077;
                    var35 = Integer.rotateLeft(-1390447359 ^ var1, 8) + -80950694;
                    var35 = (int)(8047329160593730383L ^ var1 ^ 5406715501117797002L);

                    try {
                        var3 -= 2;
                        if ((6580967004050350879L ^ var1 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var2 = (454452828 * -686158615 + -1357164262 ^ var1) + -911262334 - -911262334;
                    } catch (IllegalArgumentException var5) {
                        var2 = (int)(454452828 * -686158615 + -1357164262 ^ var1 ^ 4293399227496202137L ^ 4293399227496202137L);
                    }

                    var3++;
                    break;
                case 454452828:
                    int var33 = Integer.rotateLeft(80276044 ^ var1, 3) - -1733165457;
                    if (!Cls_834.id_0021()) {
                        var2 = (int)(-412516080 * -686158615 + -1357164262 ^ var1 ^ -2408705534091014926L ^ -2408705534091014926L);
                        var33 = Integer.rotateLeft(1943301804 ^ var1, 17) - 186058255;
                        var2 = (int)(1958672812 * -686158615 + -1357164262 ^ var1 ^ 7162382084517599694L ^ 7162382084517599694L);
                        var3 += 5;
                    } else {
                        try {
                            var3--;
                            if ((-7665759154468561989L ^ var1 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var2 = (-1330782268 * -686158615 + -1357164262 ^ var1) + 1637834791 - 1637834791;
                        } catch (IllegalStateException var6) {
                            var2 = (-1330782268 * -686158615 + -1357164262 ^ var1) + 1246464462 - 1246464462;
                        }
                    }
                    break;
                case 1204250858:
                    int var30 = (Integer.rotateLeft(480738812 ^ var1, 6) - 2091245759) * 480738813;
                    var2 = (int)(-1992219852 * -686158615 + -1357164262 ^ var1 ^ -6219430787364323562L ^ -6219430787364323562L);
                    var30 = (Integer.rotateRight(816264890 ^ var1, 9) + -392347711) * 816264891;
                    var2 = 46681747 * -686158615 + -1357164262 ^ var1 ^ -1018368193 ^ -1018368193;
                    var30 = Integer.rotateRight(225618698 ^ var1, 4) + -1522510479;
                    var2 = 454452828 * -686158615 + -1357164262 ^ var1 ^ -2050028925 ^ -2050028925;
                    var3 -= 2;
                    break;
                case 1673869967:
                    int var26 = Integer.rotateLeft(827627373 ^ var1, 9) - -40110738;
                    var26 = (int)(-871946461421180081L ^ var1 ^ -8083817182670599651L);
                    var2 = 627313104 * -686158615 + -1357164262 ^ var1;
                    var26 = (Integer.rotateRight(-1504883425 ^ var1, 7) - 666498556) * -1504883425;
                    var2 = Integer.reverse(Integer.reverse(262384125 * -686158615 + -1357164262 ^ var1));
                    var26 = Integer.rotateRight(-1824652561 ^ var1, 5) - -656410068;
                    var2 = (int)(454452828 * -686158615 + -1357164262 ^ var1 ^ 9174721928120900416L ^ 9174721928120900416L);
                    var3 += 2;
                    break;
                case 1958672812:
                    int var24 = (Integer.rotateRight(-965610562 ^ var1, 11) - 204088125) * -965610561;
                    Cls_834.id_0022();
                    var2 = (int)(-1330782268 * -686158615 + -1357164262 ^ var1 ^ 4716196664074149207L ^ 4716196664074149207L);
                    var24 = (Integer.rotateRight(1408672731 ^ var1, 13) + 792426176) * 1408672731;
                    var3--;
                    break;
                default:
                    int var10000 = Integer.rotateLeft(-2130503104 ^ var1, 3) + -1547842309;
                    var2 = (454452828 * -686158615 + -1357164262 ^ var1) + 1003449950 - 1003449950;
            }
        }
    }

    public boolean id_6806() {
        int var1 = 1204224982;
        var1 = Integer.rotateLeft(var1 * 449157857, 5) ^ 889663048;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -938360150;
        if ((var2 ^ var1) != -938360150) {
            int var10000 = (-1881751172 ^ var1) + -537240974;
        }

        return this.id_10432.id_0195();
    }

    public Color id_6873() {
        int var1 = 2047749250;
        var1 = Integer.rotateLeft(var1 * -535645167, 13) ^ -1632152268;
        int var2 = var1 ^ 461938713;
        if ((var2 ^ var1) != 461938713) {
            int var10000 = (1636207771 ^ var1) - 652316199;
        }

        return new Color(id_6238(this.id_10435.id_0337()), true);
    }

    private static int id_6238(Cls_349 var0) {
        int var1 = -1148709174;
        var1 = Integer.rotateLeft(var1 * 1612203289, 3) ^ 230349853;
        int var2 = var1 ^ -1913814273;
        if ((var2 ^ var1) != -1913814273) {
            int var10000 = (912626741 ^ var1) + 2041103237;
        }

        return var0.Cls_623();
    }

    private static Cls_769 id_10444(Moondlc var0) {
        int var1 = -186940608;
        var1 = Integer.rotateLeft(var1 * -2047476639, 11) ^ 1373616590;
        int var2 = var1 ^ -740417724;
        if ((var2 ^ var1) != -740417724) {
            int var10000 = (654679044 ^ var1) + -1020552953;
        }

        return var0.getFriendManager();
    }

    private static boolean id_7055(Cls_019 var0, String var1) {
        int var2 = id_2470.id_10438(356938291);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -1307587681;
        if ((var3 ^ var2) != -1307587681) {
            int var10000 = Integer.rotateLeft(-1488340564 ^ var2, 7) - 1179327247;
        }

        return var0.id_0524(var1);
    }

    private static boolean id_10448(Cls_019 var0, String var1) {
        int var2 = 238118030;
        var2 = Integer.rotateLeft(var2 * 883033345, 9) ^ 164582500;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ -690172164;
        if ((var3 ^ var2) != -690172164) {
            int var10000 = (-655512974 ^ var2) - -673595389;
        }

        return var0.id_0524(var1);
    }

    private static String id_9599(String var0, int var1, int var2, int var3) {
        int var6 = 1795806031;
        var6 = Integer.rotateLeft(var6 * 1964523021, 13) ^ 1871332044;
        var6 = Integer.rotateRight(var2 ^ var6, 11);
        int var7 = var6 ^ 661624603;
        if ((var7 ^ var6) != 661624603) {
            int var10000 = (1281770580 ^ var6) - -256235343;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 1076581636 ^ var2 ^ var5 * 1818962087 ^ id_10437, 18) ^ id_9855);
        }

        return new String(var4);
    }

    private static int id_10449(int var0) {
        int var1 = -445283832;
        var1 = Integer.rotateLeft(var1 * 879136627, 10) ^ -1266786074;
        var1 = Integer.rotateLeft(var0 ^ var1, 5);
        int var2 = var1 ^ -2111640201;
        if ((var2 ^ var1) != -2111640201) {
            int var10000 = (1733783423 ^ var1) - 1151678802;
        }

        return Integer.reverse(var0);
    }

    private static boolean id_2053(Cls_019 var0, String var1) {
        int var2 = 1926815266;
        var2 = Integer.rotateLeft(var2 * -1450454155, 12) ^ -1527457486;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ 1110195720;
        if ((var3 ^ var2) != 1110195720) {
            int var10000 = (821354538 ^ var2) - -333662015;
        }

        return var0.id_0524(var1);
    }

    private static Cls_349 Cls_219(Cls_208 var0) {
        int var1 = id_2470.id_10438(-1436847255);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 673088554;
        if ((var2 ^ var1) != 673088554) {
            int var10000 = Integer.rotateRight(-2109343933 ^ var1, 3) + -891908008;
        }

        return var0.id_0337();
    }

    private static int id_10440(Cls_349 var0) {
        int var1 = -2082892085;
        var1 = Integer.rotateLeft(var1 * -990352605, 15) ^ -1893388114;
        int var2 = var1 ^ -992093029;
        if ((var2 ^ var1) != -992093029) {
            int var10000 = (1191463504 ^ var1) + -1159335216;
        }

        return var0.Cls_623();
    }

    private static int id_10447(int var0) {
        int var1 = 1112535747;
        var1 = Integer.rotateLeft(var1 * -828531719, 13) ^ 1142713170;
        var1 = Integer.rotateRight(var0 ^ var1, 5);
        int var2 = var1 ^ -1970145144;
        if ((var2 ^ var1) != -1970145144) {
            int var10000 = (-924972469 ^ var1) - 1471812521;
        }

        return Integer.reverse(var0);
    }

    private static String id_9194(String var0, int var1, int var2, int var3) {
        int var4 = 1689893005;
        var4 = Integer.rotateLeft(var4 * 748204973, 19) ^ 629096217;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = Integer.rotateLeft(var1 ^ var4, 17);
        int var5 = var4 ^ 2108443481;
        if ((var5 ^ var4) != 2108443481) {
            int var10000 = (420869076 ^ var4) - -926421584;
        }

        return id_9599(var0, var1, var2, var3);
    }

    private static String[] id_10442(String var0) {
        int var1 = 2082779037;
        var1 = Integer.rotateLeft(var1 * -495421343, 22) ^ -896224357;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 832302747;
        if ((var2 ^ var1) != 832302747) {
            int var10000 = (1304379654 ^ var1) + 894211162;
        }

        return var0.split("\u0001\u0017", -1);
    }

    private static int id_10446(int var0, int var1) {
        int var2 = 874849657;
        var2 = Integer.rotateLeft(var2 * -1696359663, 23) ^ 1637251487;
        var2 = var1 ^ var2;
        int var3 = var2 ^ -1287177962;
        if ((var3 ^ var2) != -1287177962) {
            int var10000 = (-2023613329 ^ var2) + -662252998;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String id_10451(String var0, int var1, int var2, int var3) {
        int var4 = -405344412;
        var4 = Integer.rotateLeft(var4 * 1339678267, 26) ^ 1547163;
        var4 = Integer.rotateLeft(var1 ^ var4, 24);
        int var5 = var4 ^ 394446062;
        if ((var5 ^ var4) != 394446062) {
            int var10000 = (-262919286 ^ var4) + -1775305014;
        }

        return id_9599(var0, var1, var2, var3);
    }

    private static String[] cybx9hfzb37(String var0) {
        return var0.split("\u0007\u001b", -1);
    }
}
