package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.platform.GlStateManager.class_4534;
import com.mojang.blaze3d.platform.GlStateManager.class_4535;
import com.mojang.blaze3d.systems.RenderSystem;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import net.minecraft.class_10156;
import net.minecraft.class_10366;
import net.minecraft.class_1306;
import net.minecraft.class_276;
import net.minecraft.class_284;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_408;
import net.minecraft.class_4587;
import net.minecraft.class_5944;
import net.minecraft.class_6367;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "View Model", category = ModuleCategory.Cls_213, desc = "Click and drag first-person 3D items directly in chat to adjust their position and size")
public final class ViewModelModule extends ModuleBase {
    private static final float id_10761 = 0.1F;
    private static final float id_3329 = 3.5F;
    private static final float id_10881 = 0.05F;
    private static final float id_4520 = 3.5F;
    private static final float id_8870 = 0.01F;
    private static final float id_9763 = 650.0F;
    public static Cls_733 id_3361 = new Cls_733(us.movy.moondlc.Moondlc.id("hand_drag_outline"), class_290.field_1576);
    private static class_10156 id_10740 = id_3361.id_10025;
    public final Cls_366 id_9904 = this.id_0599("Right X", 0.0F);
    public final Cls_366 id_10882 = this.id_0599("Right Y", 0.0F);
    public final Cls_366 id_8529 = this.id_0599("Right Z", 0.0F);
    public final Cls_366 Cls_497 = this.id_0599("Left X", 0.0F);
    public final Cls_366 id_7771 = this.id_0599("Left Y", 0.0F);
    public final Cls_366 Cls_473 = this.id_0599("Left Z", 0.0F);
    public final Cls_366 id_10108 = this.id_10883("Right Scale");
    public final Cls_366 id_2474 = this.id_10883("Left Scale");
    private static ViewModelModule id_10884;
    private Cls_785 id_10885;
    private float id_7373;
    private float id_9478;
    private class_6367 Cls_323;
    private class_6367 id_9908;
    private final Cls_255<Cls_551> id_10717 = this::id_10886;
    private final Cls_255<Cls_435> id_10887 = this::id_10888;
    private final Cls_255<Cls_538> id_7876 = this::id_10889;
    private final Cls_255<Cls_024> id_10890 = this::id_10891;
    private final Cls_255<Cls_376> id_10892 = this::id_10893;
    private static final int id_10894 = -656237596;
    private static final int id_10895 = -191514469;
    private static final int id_10896 = -487329946;
    private static final int id_1969 = 981935915;
    private static final int efft289g54yh = 1855627778;
    private static final int pwzdg43v = 1898945359;

    public ViewModelModule() {
        id_10884 = this;
    }



    @Override
    public void nc() {
        int var1 = -1710516019;
        var1 = Integer.rotateLeft(var1 * -13013559, 15) ^ -1465020181;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 28);
        int var2 = var1 ^ -1695324963;
        if ((var2 ^ var1) != -1695324963) {
            int var10000 = (16317456 ^ var1) + -471990368;
        }

        this.id_10897();
        this.id_7212();
    }

    private boolean Cls_655() {
        try {
            int var1 = 621537160;
            var1 = Integer.rotateLeft(var1 * -855117361, 26) ^ 531836210;
            int var2 = var1 ^ 149132232;
            if ((var2 ^ var1) != 149132232) {
                int var10000 = (770208832 ^ var1) - 1207851641;
            }

            if ((506 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        return id_10898(this) && mc.field_1724 != null && mc.field_1755 instanceof class_408;
    }

    private static class_284 id_0496(class_5944 var0, String var1) {
        int var2 = 2019655312;
        var2 = Integer.rotateLeft(var2 * -1209419521, 13) ^ 1442530258;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ -651092403;
        if ((var3 ^ var2) != -651092403) {
            int var10000 = (-1588567843 ^ var2) + 1193897869;
        }

        return var0.method_34582(var1);
    }

    public boolean Cls_445() {
        int var1 = 1274651383;
        var1 = Integer.rotateLeft(var1 * 493308627, 28) ^ -1999136530;
        int var2 = var1 ^ -1376980811;
        if ((var2 ^ var1) != -1376980811) {
            int var10000 = (-434810302 ^ var1) - 2013668932;
        }

        if (!Cls_834.id_0021()) {
            id_2991();
        }

        return this.id_0007() && this.Cls_655() && this.id_10885 != null;
    }

    private void id_10899(class_5944 var1, String var2, float var3, float var4, float var5, float var6) {
        try {
            int var7 = 1739136007;
            var7 = Integer.rotateLeft(var7 * -1701335521, 14) ^ -1180056325;
            var7 = Integer.rotateRight(System.identityHashCode(this) ^ var7, 29);
            var7 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var7;
            int var8 = var7 ^ 1948112339;
            if ((var8 ^ var7) != 1948112339) {
                int var10000 = (330615252 ^ var7) + 1386918242;
            }

            if ((848 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var9) {
            throw null;
        }

        if (var1.method_34582(var2) != null) {
            var1.method_34582(var2).method_35657(var3, var4, var5, var6);
        }
    }

    private static int id_4870(int var0, int var1) {
        int var2 = -592836255;
        var2 = Integer.rotateLeft(var2 * -606899277, 18) ^ -949756609;
        var2 = Integer.rotateLeft(var1 ^ var2, 4);
        int var3 = var2 ^ 1239914315;
        if ((var3 ^ var2) != 1239914315) {
            int var10000 = (-1790075350 ^ var2) + -1056229991;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static boolean id_2973() {
        int var0 = 427524147;
        var0 = Integer.rotateLeft(var0 * -1806996921, 19) ^ -1181465513;
        int var1 = var0 ^ 273846943;
        if ((var1 ^ var0) != 273846943) {
            int var10000 = (153686700 ^ var0) + -216936684;
        }

        return Cls_834.id_0021();
    }

    private static CallSite id_7437(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1292057745;
            var15 = Integer.rotateLeft(var15 * 496204957, 24) ^ 673856248;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            var15 = Integer.rotateLeft((var3 != null ? System.identityHashCode(var3) : 0) ^ var15, 13);
            int var16 = var15 ^ 694887913;
            if ((var16 ^ var15) != 694887913) {
                int var10000 = (1684543864 ^ var15) - -1534413534;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_10896 ^ var1.hashCode() ^ var5 + id_1969 + var8 * 1838708711) + id_10896) ^ id_1969);
            }

            String[] var9 = id_10900(new String(var7));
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

    private void id_10889(Cls_538 var1) {
        int var4 = 0;
        int var2 = 551168003;
        var2 = Integer.rotateLeft(var2 * 907038609, 18) ^ 429394232;
        int var3 = (var2 ^ 93937834) + -1673961888 - -1673961888;

        while (true) {
            var4 = var3 ^ var2;
            if (var4 == 93937834) {
                int var10000 = Integer.rotateLeft(1585440289 ^ var2, 14) + 1977253178;
                var10000 = (int)(-7147977747802559665L ^ var2 ^ 7874688096916771915L);
                if (!Cls_834.id_0025()) {
                    try {
                        var4 += 2;
                        if ((5680293938252940263L ^ var2 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var3 = Integer.reverse(Integer.reverse(var2 ^ -1698034262));
                    } catch (IllegalStateException var13) {
                        var3 = Integer.reverse(Integer.reverse(var2 ^ -1698034262));
                    }

                    var4--;
                } else {
                    try {
                        var4 -= 3;
                        if ((-4956774966933472617L ^ var2 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var3 = var2 ^ 536184096;
                    } catch (NoSuchElementException var12) {
                        var3 = var2 ^ 536184096 ^ 2052780883 ^ 2052780883;
                    }
                }
            } else if (var4 != 1386205445) {
                int var44 = (Integer.rotateRight(-1596368846 ^ var2, 7) + 2125417801) * -1596368845;
                if (var4 != -657395523) {
                    if (var4 != -2112838863) {
                        switch (var4) {
                            case -1698034262:
                                var44 = Integer.rotateLeft(445118273 ^ var2, 6) + 987009050;
                                var44 = (int)(-2867287197972370609L ^ var2 ^ 5730974674288385467L);
                                if (var1.id_8712() == 0) {
                                    try {
                                        var4++;
                                        var3 = var2 ^ -1374902490 ^ 910408578 ^ 910408578;
                                    } catch (NoSuchElementException var11) {
                                        var3 = var2 ^ -1374902490 ^ 756980043 ^ 756980043;
                                    }

                                    var4 += 2;
                                } else {
                                    var44 = (int)(5477237628562608711L ^ var2 ^ -2286195342558284329L);
                                    var3 = (var2 ^ 712700130) + -245560695 - -245560695;
                                    var4--;
                                }
                                break;
                            case -1435757881:
                                var44 = (Integer.rotateRight(-52074466 ^ var2, 18) - -1541063971) * -52074465;
                                var3 = var2 ^ 287925160;
                                var44 = Integer.rotateRight(1888516386 ^ var2, 17) + -1512289703;
                                var3 = (int)(var2 ^ 93937834 ^ -1915642111822883029L ^ -1915642111822883029L);
                                var4 += 2;
                                break;
                            case -1374902490:
                                var44 = (Integer.rotateRight(334486422 ^ var2, 5) - 1852388965) * 334486423;
                                this.id_10897();
                                var3 = (var2 ^ 712700130) + 755825983 - 755825983;
                                var4 += 2;
                                break;
                            case -1249175395:
                                var44 = Integer.rotateLeft(541667528 ^ var2, 7) + -314931341;
                                var3 = (int)(var2 ^ -1915046227 ^ 991148286751078715L ^ 991148286751078715L);
                                var44 = Integer.rotateRight(-357995198 ^ var2, 16) + 1860295225;

                                try {
                                    var4++;
                                    var3 = var2 ^ 93937834 ^ -1770635663 ^ -1770635663;
                                } catch (IllegalArgumentException var6) {
                                    var3 = Integer.reverse(Integer.reverse(var2 ^ 93937834));
                                }

                                var4 -= 3;
                                break;
                            case -588667295:
                                var44 = (Integer.rotateLeft(1087351612 ^ var2, 11) - -578593921) * 1087351613;

                                try {
                                    var4--;
                                    if ((-6790458380140713717L ^ var2 | 1L) == 0L) {
                                        throw new IllegalArgumentException();
                                    }

                                    var3 = Integer.reverse(Integer.reverse(var2 ^ 93937834));
                                } catch (IllegalArgumentException var5) {
                                    var3 = (int)(var2 ^ 93937834 ^ 6267971847299786245L ^ 6267971847299786245L);
                                }

                                var4 -= 5;
                                break;
                            case -545014920:
                                var44 = (Integer.rotateLeft(1343313561 ^ var2, 13) + -1233708094) * 1343313561;
                                var44 = (int)(-7880181539041645745L ^ var2 ^ 880597875610388630L);
                                var3 = var2 ^ 1283582134 ^ -1331176310 ^ -1331176310;
                                var44 = (Integer.rotateRight(1564505499 ^ var2, 14) + 1328274688) * 1564505499;
                                var3 = (var2 ^ -1038520320) + -1046275995 - -1046275995;
                                var44 = (Integer.rotateLeft(1769109081 ^ var2, 16) + -918948862) * 1769109081;
                                var44 = (int)(-6070614373018834097L ^ var2 ^ 5600370285094697552L);
                                var3 = (var2 ^ 93937834) + 1903298629 - 1903298629;
                                break;
                            case -304298002:
                                var44 = (Integer.rotateLeft(194859952 ^ var2, 4) + 1818935691) * 194859953;
                                var3 = Integer.reverse(Integer.reverse(var2 ^ -175402213));
                                var44 = (Integer.rotateRight(-990185390 ^ var2, 11) + -557731543) * -990185389;
                                var3 = (int)(var2 ^ 93937834 ^ -8795160303253361109L ^ -8795160303253361109L);
                                break;
                            case 425813428:
                                var44 = Integer.rotateRight(-1297336286 ^ var2, 9) + -1489474727;

                                try {
                                    var4 += 3;
                                    if ((7676708703637616457L ^ var2 | 1L) == 0L) {
                                        throw new UnsupportedOperationException();
                                    }

                                    var3 = var2 ^ 93937834;
                                } catch (UnsupportedOperationException var8) {
                                    var3 = Integer.reverse(Integer.reverse(var2 ^ 93937834));
                                }

                                var4 -= 3;
                                break;
                            case 513473090:
                                var44 = (Integer.rotateRight(857600959 ^ var2, 9) - 889070428) * 857600959;

                                try {
                                    if ((-3719362105773238969L ^ var2 | 1L) == 0L) {
                                        throw new IllegalStateException();
                                    }

                                    var3 = Integer.reverse(Integer.reverse(var2 ^ 93937834));
                                } catch (IllegalStateException var10) {
                                    var3 = var2 ^ 93937834 ^ -1490697920 ^ -1490697920;
                                }

                                var4 += 3;
                                break;
                            case 536184096:
                                var44 = (Integer.rotateLeft(1440161212 ^ var2, 13) - 1768569087) * 1440161213;
                                throw null;
                            case 701933456:
                                var44 = Integer.rotateRight(1162670 ^ var2, 3) - 109287245;
                                var3 = (int)(var2 ^ 447626726 ^ -2047526564793684512L ^ -2047526564793684512L);
                                var44 = Integer.rotateRight(2100221610 ^ var2, 18) + 755604945;
                                var3 = var2 ^ 93937834;
                                break;
                            case 712700130:
                                var44 = (Integer.rotateRight(-1225934350 ^ var2, 9) + 723985289) * -1225934349;
                                return;
                            case 1114731451:
                                var44 = Integer.rotateRight(1763724654 ^ var2, 16) - -1085866099;
                                var3 = (int)(var2 ^ 2093835104 ^ 2802872688253817528L ^ 2802872688253817528L);
                                var44 = (Integer.rotateRight(235856627 ^ var2, 4) + -1205134680) * 235856627;
                                var3 = (int)(var2 ^ 93937834 ^ -387281113134171459L ^ -387281113134171459L);
                                break;
                            case 1200670936:
                                var44 = Integer.rotateLeft(950257477 ^ var2, 10) - -533544810;
                                var44 = (int)(-427444524838229169L ^ var2 ^ 3422879865261021683L);

                                try {
                                    if ((-3534800629186517239L ^ var2 | 1L) == 0L) {
                                        throw new NoSuchElementException();
                                    }

                                    var3 = (var2 ^ 93937834) + 1261473929 - 1261473929;
                                } catch (NoSuchElementException var7) {
                                    var3 = (int)(var2 ^ 93937834 ^ -8616043013613926054L ^ -8616043013613926054L);
                                }

                                var4 -= 2;
                                break;
                            case 1644074159:
                                var44 = (Integer.rotateLeft(-1618042219 ^ var2, 6) - 1453543238) * -1618042219;
                                var44 = (int)(6718258660492241743L ^ var2 ^ -2008461285347747927L);
                                var3 = var2 ^ -2033878218 ^ 1700648566 ^ 1700648566;
                                var44 = (Integer.rotateLeft(-1760700392 ^ var2, 5) + 1326107171) * -1760700391;

                                try {
                                    var4 += 3;
                                    var3 = (int)(var2 ^ 93937834 ^ -8514891628388322061L ^ -8514891628388322061L);
                                } catch (NoSuchElementException var9) {
                                    var3 = var2 ^ 93937834 ^ -31928571 ^ -31928571;
                                }
                                break;
                            default:
                                var44 = (Integer.rotateLeft(1150500061 ^ var2, 11) - 1379007998) * 1150500061;
                                var44 = (int)(-8781576306957161649L ^ var2 ^ -2832620017156578926L);
                                var3 = Integer.reverse(Integer.reverse(var2 ^ 93937834));
                        }
                    } else {
                        var44 = (Integer.rotateLeft(2052965813 ^ var2, 18) - -709324762) * 2052965813;
                        var44 = (int)(-5120756018768975025L ^ var2 ^ 3053584695816674319L);
                        var3 = (int)(var2 ^ -1205923293 ^ -9161941004472759800L ^ -9161941004472759800L);
                        var44 = Integer.rotateRight(12631374 ^ var2, 3) - 464817069;
                        var44 = (int)(7787307783910035120L ^ var2 ^ -2654980158107716107L);
                        var3 = var2 ^ -855845801 ^ 433446089 ^ 433446089;
                        var44 = (int)(-4414368549608645967L ^ var2 ^ -355145121349228373L);
                        var3 = var2 ^ 93937834;
                        var4 -= 5;
                    }
                } else {
                    var44 = Integer.rotateLeft(-1078850967 ^ var2, 10) + 988602866;
                    var44 = (int)(9007379936093465423L ^ var2 ^ -5343376809415583792L);
                    var3 = (int)(var2 ^ -1471764820 ^ -6521954988379295347L ^ -6521954988379295347L);
                    var44 = Integer.rotateRight(-2011424885 ^ var2, 4) + 2143582480;
                    var44 = (int)(2420754602481865326L ^ var2 ^ -8968709654599438623L);
                    var3 = var2 ^ 93937834 ^ -1785938337 ^ -1785938337;
                    var4 += 5;
                }
            } else {
                int var85 = Integer.rotateLeft(-710579060 ^ var2, 13) - -479869905;
                var3 = Integer.reverse(Integer.reverse(var2 ^ 613201728));
                var85 = Integer.rotateRight(-2097430646 ^ var2, 3) + -522596111;
                var3 = (int)(var2 ^ -52643644 ^ -3632293889098885330L ^ -3632293889098885330L);
                var85 = (Integer.rotateRight(590743327 ^ var2, 7) - 1206418428) * 590743327;
                var3 = (var2 ^ 93937834) + -51589772 - -51589772;
            }
        }
    }

    public void id_10901(class_4587 var1, class_1306 var2) {
        if (this.id_0007()) {
            float var3 = (var2 == class_1306.field_6183 ? this.id_10108 : this.id_2474).id_1840();
            float var4 = var2 == class_1306.field_6183 ? 1.0F : -1.0F;
            float var5 = var4 * 0.56F;
            float var6 = -0.52F;
            float var7 = -0.72F;
            if (var2 == class_1306.field_6183) {
                var1.method_46416(this.id_9904.id_1840(), this.id_10882.id_1840(), this.id_8529.id_1840());
            } else {
                var1.method_46416(-this.Cls_497.id_1840(), this.id_7771.id_1840(), this.Cls_473.id_1840());
            }

            var1.method_46416(var5, var6, var7);
            var1.method_22905(var3, var3, var3);
            var1.method_46416(-var5, -var6, -var7);
        }
    }

    private void id_10902(class_276 var1, int var2, int var3) {
        var1.method_1235(true);
        RenderSystem.enableBlend();
        RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE);
        RenderSystem.disableDepthTest();
        RenderSystem.setShaderTexture(0, this.Cls_323.method_30277());
        RenderSystem.setShaderTexture(1, this.Cls_323.method_30278());
        class_5944 var4 = RenderSystem.setShader(id_10740);
        if (var4 != null) {
            this.id_10903(var4, "Resolution", var2, var3);
            this.id_10899(var4, "GlowColor", 1.0F, 1.0F, 1.0F, 0.95F);
            this.Cls_299(var4, "DraggedArm", this.id_10885 == Cls_785.id_3929 ? 0.0F : 1.0F);
            this.id_3831(var2, var3);
        }

        RenderSystem.setShaderTexture(0, 0);
        RenderSystem.setShaderTexture(1, 0);
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableBlend();
        RenderSystem.enableDepthTest();
    }

    private void id_10886(Cls_551 var1) {
        float var2 = 0.0F;
        float var3 = 0.0F;
        int var6 = 0;
        int var4 = -2063943556;
        var4 = Integer.rotateLeft(var4 * -494352353, 18) ^ -1256036195;
        var4 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var4, 18);
        int var5 = (int)(var4 ^ 350212498 ^ 2464998536820027026L ^ 2464998536820027026L);

        while (true) {
            var6 = var5 ^ var4;
            if (var6 > -28223647) {
                if (var6 > 612897006) {
                    if (var6 > 1593546594) {
                        if (var6 == 1782980213) {
                            int var54 = (Integer.rotateLeft(-2007838704 ^ var4, 4) + -2040213205) * -2007838703;
                            var5 = var4 ^ -333296042 ^ 1477649069 ^ 1477649069;
                            var54 = (Integer.rotateRight(-1157323938 ^ var4, 10) - -1444059235) * -1157323937;
                            var5 = (int)(var4 ^ 1962943378 ^ -3828104859960672228L ^ -3828104859960672228L);
                            var54 = Integer.rotateRight(312910987 ^ var4, 5) + 1183550480;
                            var5 = (var4 ^ 350212498) + 870092833 - 870092833;
                            var6++;
                            continue;
                        }

                        if (var6 == 2051098634) {
                            int var52 = (Integer.rotateLeft(-1730148260 ^ var4, 6) - -2021744033) * -1730148259;
                            var5 = var4 ^ -1088643349;
                            var52 = (Integer.rotateLeft(-263861064 ^ var4, 17) + 483486083) * -263861063;
                            var5 = var4 ^ 350212498;
                            var6 -= 2;
                            continue;
                        }

                        int var10000 = Integer.rotateRight(1093031663 ^ var4, 11) - -402512340;
                        if (var6 == 2063016135) {
                            var10000 = (Integer.rotateRight(114577950 ^ var4, 3) - -669806371) * 114577951;
                            this.id_10897();
                            return;
                        }
                    } else {
                        if (var6 == 674276913) {
                            int var58 = (Integer.rotateLeft(689026685 ^ var4, 8) - -41764770) * 689026685;
                            var58 = (int)(-1467302389767410865L ^ var4 ^ -3607239153064314217L);
                            var5 = Integer.reverse(Integer.reverse(var4 ^ -904220525));
                            var58 = Integer.rotateLeft(779880041 ^ var4, 8) + -1520278030;
                            var58 = (int)(-1382982956157179057L ^ var4 ^ -5919837561719065524L);
                            var5 = (var4 ^ 777797929) + -2042976292 - -2042976292;
                            var58 = Integer.rotateLeft(-529983104 ^ var4, 15) + 823637435;
                            var5 = (int)(var4 ^ 350212498 ^ 6375971976006726234L ^ 6375971976006726234L);
                            var6 -= 2;
                            continue;
                        }

                        if (var6 == 1593546594) {
                            int var57 = (Integer.rotateRight(-1334195021 ^ var4, 9) + 1662871784) * -1334195021;

                            try {
                                if ((-2304966498375275107L ^ var4 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var5 = var4 ^ 350212498 ^ -1934830234 ^ -1934830234;
                            } catch (IllegalStateException var10) {
                                var5 = (int)(var4 ^ 350212498 ^ 2375047605380609668L ^ 2375047605380609668L);
                            }

                            var6 += 4;
                            continue;
                        }
                    }
                } else if (var6 > 162708521) {
                    if (var6 == 350212498) {
                        int var68 = (Integer.rotateRight(107450610 ^ var4, 3) + -890753911) * 107450611;
                        if (Cls_834.id_0021()) {
                            var68 = (int)(6169331928427733302L ^ var4 ^ 4618250522565740266L);
                            var5 = (var4 ^ -680350865) + -1617534680 - -1617534680;
                            var6--;
                        } else {
                            var5 = var4 ^ -472184280;
                            var6 += 4;
                        }
                        continue;
                    }

                    if (var6 == 379291745) {
                        int var66 = (Integer.rotateLeft(303896633 ^ var4, 5) + 904105506) * 303896633;
                        var66 = (int)(-3409306263931786417L ^ var4 ^ -7964471792545297266L);
                        return;
                    }

                    if (var6 == 612897006) {
                        int var63 = Integer.rotateRight(-678212757 ^ var4, 13) + 523485488;
                        var5 = (var4 ^ -1459936742) + -1687371526 - -1687371526;
                        var63 = Integer.rotateLeft(-986756480 ^ var4, 11) + -451435333;
                        var5 = var4 ^ 350212498;
                        var63 = Integer.rotateLeft(104148776 ^ var4, 3) + -993110765;
                        var6 -= 3;
                        continue;
                    }
                } else {
                    if (var6 == -21706929) {
                        int var72 = Integer.rotateLeft(1598657312 ^ var4, 14) + -1907986405;
                        this.id_10904(var2, var3);
                        var5 = Integer.reverse(Integer.reverse(var4 ^ 379291745));
                        var6 -= 4;
                        continue;
                    }

                    if (var6 == 162708521) {
                        int var71 = (Integer.rotateRight(633564318 ^ var4, 7) - -1761098147) * 633564319;

                        try {
                            if ((-6275945885255718387L ^ var4 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var5 = (var4 ^ 350212498) + 92717686 - 92717686;
                        } catch (IllegalArgumentException var9) {
                            var5 = (int)(var4 ^ 350212498 ^ 6912490092037758184L ^ 6912490092037758184L);
                        }
                        continue;
                    }

                    int var70 = (Integer.rotateRight(-1805287746 ^ var4, 5) - -56100803) * -1805287745;
                }
            } else if (var6 > -779829921) {
                if (var6 > -487558606) {
                    if (var6 == -472184280) {
                        int var83 = Integer.rotateLeft(557008364 ^ var4, 7) - 160634575;
                        Cls_834.id_0022();
                        var83 = (int)(-2340006955669014842L ^ var4 ^ -4804080226975214884L);
                        var5 = (int)(var4 ^ -1285550493 ^ 517854842969204272L ^ 517854842969204272L);
                        var83 = (int)(-8150036206338854673L ^ var4 ^ 9218940457839013915L);
                        var5 = Integer.reverse(Integer.reverse(var4 ^ -1737167613));
                        continue;
                    }

                    if (var6 == -233940404) {
                        int var78 = (Integer.rotateRight(-1445696838 ^ var4, 8) + -1793684543) * -1445696837;
                        var2 = this.id_10824();
                        var3 = this.id_10905();
                        if (this.id_10885 == null) {
                            var78 = (int)(-4001181251613483312L ^ var4 ^ 1784362183841692960L);
                            var5 = var4 ^ 1781628903;
                            var78 = (int)(-7478589506057299450L ^ var4 ^ -7953479774525284932L);
                            var5 = var4 ^ 379291745;
                            var6 -= 4;
                        } else {
                            var78 = (int)(-8517740900732808514L ^ var4 ^ 3674931460656774724L);
                            var5 = (var4 ^ -388067685) + -2116236638 - -2116236638;
                            var78 = (int)(-8349042853687101673L ^ var4 ^ -8722282406850546283L);
                            var5 = (int)(var4 ^ -21706929 ^ -558087512293392734L ^ -558087512293392734L);
                            var6 += 3;
                        }
                        continue;
                    }

                    int var73 = (Integer.rotateRight(-746326921 ^ var4, 13) - -1588053596) * -746326921;
                    if (var6 == -28223647) {
                        var73 = (Integer.rotateLeft(-596011631 ^ var4, 14) + -1223246902) * -596011631;
                        var73 = (int)(2218932851998780239L ^ var4 ^ -8491392948947546041L);
                        var5 = (int)(var4 ^ -1962529646 ^ 630217996265338720L ^ 630217996265338720L);
                        var73 = (Integer.rotateRight(668300283 ^ var4, 7) + -684283232) * 668300283;
                        var5 = var4 ^ 350212498;
                        var73 = Integer.rotateRight(-1137001430 ^ var4, 10) + -814061487;
                        continue;
                    }
                } else {
                    if (var6 == -680350865) {
                        int var89 = Integer.rotateLeft(-1419516287 ^ var4, 8) + -982087462;
                        var89 = (int)(7624955617074277199L ^ var4 ^ 7784616104369421939L);
                        if (this.Cls_655()) {
                            var5 = (var4 ^ -233940404) + 1668310057 - 1668310057;
                            var6 += 5;
                        } else {
                            try {
                                var6 -= 3;
                                if ((-1941437650535057563L ^ var4 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var5 = Integer.reverse(Integer.reverse(var4 ^ 2063016135));
                            } catch (NoSuchElementException var12) {
                                var5 = (var4 ^ 2063016135) + 110960440 - 110960440;
                            }

                            var6 -= 2;
                        }
                        continue;
                    }

                    if (var6 == -487558606) {
                        int var86 = (Integer.rotateLeft(-2116805028 ^ var4, 3) - -1123201953) * -2116805027;
                        var5 = (int)(var4 ^ 1313299507 ^ 1226812119581026405L ^ 1226812119581026405L);
                        var86 = (Integer.rotateLeft(1639452953 ^ var4, 15) + -643321534) * 1639452953;
                        var86 = (int)(-6698331333752198321L ^ var4 ^ -8991292507585713212L);
                        var5 = (var4 ^ 350212498) + 637897242 - 637897242;
                        var6 -= 4;
                        continue;
                    }
                }
            } else if (var6 > -1896195648) {
                if (var6 == -1831901640) {
                    int var95 = (Integer.rotateRight(-1246632837 ^ var4, 9) + 82332192) * -1246632837;
                    var5 = Integer.reverse(Integer.reverse(var4 ^ -1302208973));
                    var95 = Integer.rotateLeft(-1448514356 ^ var4, 8) - -1881027601;

                    try {
                        if ((-3848269580302955343L ^ var4 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var5 = Integer.reverse(Integer.reverse(var4 ^ 350212498));
                    } catch (IllegalStateException var11) {
                        var5 = (var4 ^ 350212498) + 526522548 - 526522548;
                    }

                    var6 += 5;
                    continue;
                }

                if (var6 == -1737167613) {
                    int var92 = Integer.rotateRight(-181339806 ^ var4, 17) + -1253322215;
                    if (!this.Cls_655()) {
                        var5 = Integer.reverse(Integer.reverse(var4 ^ 1971427829));
                        var92 = (Integer.rotateLeft(-189143371 ^ var4, 17) - -1495232730) * -189143371;
                        var92 = (int)(3894286052412943183L ^ var4 ^ 7809385902319976903L);
                        var5 = Integer.reverse(Integer.reverse(var4 ^ 2063016135));
                        var6--;
                    } else {
                        try {
                            var6 += 3;
                            var5 = (int)(var4 ^ -233940404 ^ -3267890475663702587L ^ -3267890475663702587L);
                        } catch (IllegalStateException var13) {
                            var5 = (var4 ^ -233940404) + 1980778577 - 1980778577;
                        }
                    }
                    continue;
                }

                if (var6 == -779829921) {
                    int var91 = Integer.rotateRight(495039342 ^ var4, 6) - -1760405107;

                    try {
                        if ((4999809530211886181L ^ var4 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var5 = (int)(var4 ^ 350212498 ^ 7800427040714472392L ^ 7800427040714472392L);
                    } catch (IllegalStateException var7) {
                        var5 = var4 ^ 350212498;
                    }

                    var6++;
                    continue;
                }
            } else {
                if (var6 == -1992353877) {
                    int var104 = Integer.rotateRight(517745318 ^ var4, 6) - -1056519851;
                    var5 = var4 ^ 463599037 ^ -1057393340 ^ -1057393340;
                    var104 = (Integer.rotateRight(1632641279 ^ var4, 15) - -854483428) * 1632641279;

                    try {
                        var6 -= 4;
                        if ((3889426707048020887L ^ var4 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var5 = Integer.reverse(Integer.reverse(var4 ^ 350212498));
                    } catch (NoSuchElementException var8) {
                        var5 = (int)(var4 ^ 350212498 ^ 8359921997555707093L ^ 8359921997555707093L);
                    }

                    var6 += 2;
                    continue;
                }

                if (var6 == -1896195648) {
                    int var99 = (Integer.rotateLeft(-1620143659 ^ var4, 6) - 1388398598) * -1620143659;
                    var99 = (int)(6763351006736870223L ^ var4 ^ -9034076704045722007L);
                    var5 = (var4 ^ 416411329) + -732125987 - -732125987;
                    var99 = Integer.rotateLeft(1938758124 ^ var4, 17) - 45204175;
                    var5 = var4 ^ 350212498;
                    var99 = Integer.rotateLeft(-34161395 ^ var4, 18) - -985758770;
                    var99 = (int)(4558789820353407823L ^ var4 ^ -2661483231316421799L);
                    var6 += 5;
                    continue;
                }

                int var97 = Integer.rotateRight(-414535262 ^ var4, 15) + 107553241;
            }

            int var98 = Integer.rotateRight(-1746209497 ^ var4, 5) - 1775324916;
            var5 = (var4 ^ 350212498) + 84148623 - 84148623;
        }
    }

    private void id_10891(Cls_024 var1) {
        try {
            int var2 = -304640868;
            var2 = Integer.rotateLeft(var2 * -1745789733, 5) ^ -1498717876;
            int var3 = var2 ^ -1666328253;
            if ((var3 ^ var2) != -1666328253) {
                int var10000 = (1903842783 ^ var2) + -1427604077;
            }

            if ((565 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        if (!(mc.field_1755 instanceof class_408)) {
            this.id_10897();
        }
    }

    public void id_10906() {
        int var2 = -1755795396;
        var2 = Integer.rotateLeft(var2 * -698748581, 6) ^ -1004602230;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ 1593805259;
        if ((var3 ^ var2) != 1593805259) {
            int var10000 = (-911787529 ^ var2) + 1914638493;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        if (this.Cls_445()) {
            class_276 var1 = mc.method_1522();
            if (var1 != null) {
                this.id_10907(var1.field_1482, var1.field_1481);
                id_9185(this.id_9908, true);
                var1.method_1237(this.id_9908.field_1482, this.id_9908.field_1481);
                var1.method_1235(true);
            }
        }
    }

    public static ViewModelModule id_3174() {
        int var0 = 821675923;
        var0 = Integer.rotateLeft(var0 * -1454115913, 24) ^ 187702390;
        int var1 = var0 ^ 1222962085;
        if ((var1 ^ var0) != 1222962085) {
            int var10000 = (2015177782 ^ var0) + -919745856;
        }

        return id_10884;
    }

    private static CallSite yvx287gc(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ efft289g54yh ^ var1.hashCode()) + var5 + pwzdg43v + var8 ^ efft289g54yh, 28) + pwzdg43v
                );
            }

            String[] var9 = z52kahhge(new String(var7));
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

    private void id_10888(Cls_435 var1) {
        int var3 = -553555194;
        var3 = Integer.rotateLeft(var3 * -692551575, 3) ^ 611683657;
        var3 = System.identityHashCode(this) ^ var3;
        var3 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var3, 21);
        int var4 = var3 ^ 192493119;
        if ((var4 ^ var3) != 192493119) {
            int var10000 = (-730309319 ^ var3) + -34970065;
        }

        if (this.Cls_655()) {
            Cls_785 var2 = var1.id_1817() >= mc.method_22683().method_4486() * Float.intBitsToFloat(Integer.rotateLeft(1005143299 ^ 875119875, 2)) ? Cls_785.id_3929 : Cls_785.id_10908;
            if (var1.id_1928() == 2) {
                this.id_10909(var2);
                this.id_10897();
            } else {
                if (var1.id_1928() == 0) {
                    this.id_10885 = var2;
                    this.id_7373 = var1.id_1817();
                    this.id_9478 = var1.id_7435();
                }
            }
        }
    }

    public void id_10910() {
        try {
            int var4 = 1120943136;
            var4 = Integer.rotateLeft(var4 * -1831930597, 25) ^ -1984459994;
            int var5 = var4 ^ -686249173;
            if ((var5 ^ var4) != -686249173) {
                int var10000 = (-1782016245 ^ var4) + -966483283;
            }

            if ((648 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var6) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (id_10911(this)) {
            class_276 var1 = mc.method_1522();
            if (var1 != null) {
                int var2 = var1.field_1482;
                int var3 = var1.field_1481;
                id_8113(this, var2, var3);
                this.Cls_323.method_1235(true);
                id_2524(var1, var2, var3);
                id_10912(this.Cls_323, var1);
                var1.method_1235(true);
                this.id_10902(var1, var2, var3);
            }
        }
    }

    private void id_10893(Cls_376 var1) {
        try {
            int var8 = -1081807251;
            var8 = Integer.rotateLeft(var8 * -1475031695, 4) ^ 542590906;
            var8 = Integer.rotateLeft(System.identityHashCode(this) ^ var8, 14);
            var8 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var8, 3);
            int var9 = var8 ^ -81354472;
            if ((var9 ^ var8) != -81354472) {
                int var10000 = (1151487861 ^ var8) - 831594175;
            }

            if ((763 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var10) {
            throw null;
        }

        if (this.Cls_655() && mc.field_1755 instanceof class_408) {
            float var2 = this.id_10824();
            Cls_785 var3 = this.id_10885 != null
                ? this.id_10885
                : (var2 >= mc.method_22683().method_4486() * Float.intBitsToFloat(Integer.rotateLeft(-2135324036 ^ -2135324158, 23)) ? Cls_785.id_3929 : Cls_785.id_10908);
            float var4 = Math.signum((float)var1.id_6432());
            if (var4 != 0.0F) {
                Cls_366 var5 = this.id_8887(var3);
                float var6 = var5.id_1840();
                float var7 = var6 + var4 * Float.intBitsToFloat(Integer.reverse(1581582779) ^ -522424649);
                var5.id_2628(var7);
                var1.id_4322();
            }
        }
    }

    private void id_10909(Cls_785 var1) {
        try {
            int var2 = 105099470;
            var2 = Integer.rotateLeft(var2 * -450557571, 25) ^ 369362586;
            var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
            int var3 = var2 ^ 921190876;
            if ((var3 ^ var2) != 921190876) {
                int var10000 = (816574738 ^ var2) - 1863238908;
            }

            if ((592 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        if (var1 == Cls_785.id_3929) {
            this.id_9904.id_2628(0.0F);
            this.id_10882.id_2628(0.0F);
            this.id_8529.id_2628(0.0F);
            id_10913(this.id_10108, 1.0F);
        } else {
            this.Cls_497.id_2628(0.0F);
            this.id_7771.id_2628(0.0F);
            this.Cls_473.id_2628(0.0F);
            id_10914(this.id_2474, 1.0F);
        }
    }

    private void id_10904(float var1, float var2) {
        float var3 = var1 - this.id_7373;
        float var4 = var2 - this.id_9478;
        this.id_7373 = var1;
        this.id_9478 = var2;
        if (var3 != 0.0F || var4 != 0.0F) {
            if (this.id_10885 == Cls_785.id_3929) {
                this.id_9904.id_2628(this.id_9904.id_1840() + var3 / 650.0F);
                this.id_10882.id_2628(this.id_10882.id_1840() - var4 / 650.0F);
            } else {
                this.Cls_497.id_2628(this.Cls_497.id_1840() - var3 / 650.0F);
                this.id_7771.id_2628(this.id_7771.id_1840() - var4 / 650.0F);
            }
        }
    }

    private void id_10897() {
        int var3 = 0;
        int var1 = id_1772.id_9409(-249239794);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 18);
        int var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ -50400777, 12)));

        while (true) {
            var3 = Integer.rotateRight(var2, 12) ^ var1;
            if (var3 > -50400777) {
                if (var3 > 204030323) {
                    if (var3 > 1507168346) {
                        if (var3 == 1562681690) {
                            int var32 = (Integer.rotateLeft(401321496 ^ var1, 5) + -370691037) * 401321497;
                            var2 = Integer.rotateLeft(var1 ^ 689471934, 12) + 919594942 - 919594942;
                            var32 = Integer.rotateLeft(8068101 ^ var1, 3) - 323355606;
                            var32 = (int)(-4410798405776512177L ^ var1 ^ -7421788037447145406L);
                            var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ -50400777, 12)));
                            var3--;
                            continue;
                        }

                        if (var3 == 1873919020) {
                            int var30 = Integer.rotateLeft(707320481 ^ var1, 8) + 525342906;
                            var30 = (int)(-1685906896464843953L ^ var1 ^ 1461562227541179621L);
                            this.id_10885 = null;
                            this.id_7373 = 0.0F;
                            this.id_9478 = 0.0F;
                            return;
                        }

                        int var10000 = Integer.rotateLeft(-1610556575 ^ var1, 7) + 1685598202;
                        var10000 = (int)(7111875800237140815L ^ var1 ^ 1713763806673987765L);
                    } else {
                        if (var3 == 560059171) {
                            int var40 = Integer.rotateRight(-449788502 ^ var1, 15) + -985297199;
                            var40 = (int)(3425487067266432085L ^ var1 ^ 8204901612323205826L);
                            var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ -50400777, 12)));
                            var3 += 3;
                            continue;
                        }

                        if (var3 == 1507168346) {
                            int var36 = Integer.rotateLeft(-1206685363 ^ var1, 10) - 1320703886;
                            var36 = (int)(8836589616675220303L ^ var1 ^ 4868535345647016082L);
                            var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ -1137307556, 12)));
                            var36 = Integer.rotateLeft(147174889 ^ var1, 4) + 340698738;
                            var36 = (int)(-3857583957804258481L ^ var1 ^ -3830167334619170497L);
                            var2 = Integer.rotateLeft(var1 ^ -50400777, 12);
                            continue;
                        }

                        int var35 = Integer.rotateRight(1451595139 ^ var1, 13) + 2123020824;
                    }
                } else {
                    if (var3 == -25049152) {
                        int var47 = Integer.rotateLeft(-2049461339 ^ var1, 3) - 964452406;
                        var47 = (int)(5144550688681159503L ^ var1 ^ -4161181907230842085L);
                        var2 = (int)(Integer.rotateLeft(var1 ^ -1836721015, 12) ^ 7199400421469757621L ^ 7199400421469757621L);
                        var47 = Integer.rotateLeft(1190235809 ^ var1, 11) + -1684151110;
                        var47 = (int)(-8916246982208197809L ^ var1 ^ -4879506047796468393L);
                        var2 = Integer.rotateLeft(var1 ^ -50400777, 12) + -480240645 - -480240645;
                        continue;
                    }

                    if (var3 == 148114875) {
                        int var46 = Integer.rotateLeft(646081612 ^ var1, 7) - -1373062033;

                        try {
                            var3 += 5;
                            var2 = (int)(Integer.rotateLeft(var1 ^ -50400777, 12) ^ -4016555899410032335L ^ -4016555899410032335L);
                        } catch (ArithmeticException var4) {
                            var2 = (int)(Integer.rotateLeft(var1 ^ -50400777, 12) ^ 2995348755359764583L ^ 2995348755359764583L);
                        }

                        var3 += 2;
                        continue;
                    }

                    if (var3 == 204030323) {
                        int var42 = Integer.rotateLeft(610484361 ^ var1, 7) + 1818390482;
                        var42 = (int)(-1814406717323809969L ^ var1 ^ 2312742557114196082L);
                        var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ -781273877, 12)));
                        var42 = Integer.rotateLeft(756418728 ^ var1, 8) + 2047388563;
                        var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ -50400777, 12)));
                        var42 = Integer.rotateRight(1368788271 ^ var1, 13) - -443992084;
                        continue;
                    }
                }
            } else if (var3 > -1339093729) {
                if (var3 > -953428066) {
                    if (var3 == -532126881) {
                        int var53 = (Integer.rotateRight(-356814153 ^ var1, 16) - 1896907620) * -356814153;
                        var2 = (int)(Integer.rotateLeft(var1 ^ 1263828044, 12) ^ 1393460891552132822L ^ 1393460891552132822L);
                        var53 = Integer.rotateRight(1723232490 ^ var1, 15) + 1953844113;
                        var53 = (int)(6782428752329896659L ^ var1 ^ -903201823353925231L);
                        var2 = Integer.rotateLeft(var1 ^ -297966717, 12);
                        var53 = (int)(4512534242445088332L ^ var1 ^ -8752579023432855314L);
                        var2 = Integer.rotateLeft(var1 ^ -50400777, 12) ^ -738371878 ^ -738371878;
                        var3--;
                        continue;
                    }

                    if (var3 == -50400777) {
                        int var51 = Integer.rotateRight(-399366425 ^ var1, 16) - 577787188;
                        if (id_2973()) {
                            var2 = Integer.rotateLeft(var1 ^ 798321408, 12);
                            var51 = (Integer.rotateRight(-366523141 ^ var1, 16) + 1595928992) * -366523141;
                            var2 = Integer.rotateLeft(var1 ^ 1873919020, 12) + -470388841 - -470388841;
                        } else {
                            try {
                                var3 -= 2;
                                if ((6989093058700531719L ^ var1 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var2 = Integer.rotateLeft(var1 ^ -1101376819, 12) ^ -1938625939 ^ -1938625939;
                            } catch (ArithmeticException var6) {
                                var2 = Integer.rotateLeft(var1 ^ -1101376819, 12) ^ 1833290852 ^ 1833290852;
                            }

                            var3 -= 4;
                        }
                        continue;
                    }
                } else {
                    if (var3 == -1101376819) {
                        int var61 = Integer.rotateRight(137318211 ^ var1, 4) + 35141720;
                        id_10915();

                        try {
                            if ((-2016468612237074895L ^ var1 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var2 = Integer.rotateLeft(var1 ^ 1873919020, 12) + -1251363784 - -1251363784;
                        } catch (UnsupportedOperationException var5) {
                            var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ 1873919020, 12)));
                        }

                        var3--;
                        continue;
                    }

                    if (var3 == -953428066) {
                        int var57 = (Integer.rotateRight(545157235 ^ var1, 7) + -206750424) * 545157235;
                        var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ 1087435562, 12)));
                        var57 = Integer.rotateRight(-1513475193 ^ var1, 7) - 400153748;
                        var2 = Integer.rotateLeft(var1 ^ -804579905, 12);
                        var57 = Integer.rotateLeft(-858201047 ^ var1, 12) + -761184206;
                        var57 = (int)(1038724114490387279L ^ var1 ^ 7590961320392503557L);
                        var2 = (int)(Integer.rotateLeft(var1 ^ -50400777, 12) ^ 2174104935707997786L ^ 2174104935707997786L);
                        continue;
                    }
                }
            } else {
                if (var3 == -1953170056) {
                    int var70 = Integer.rotateRight(1361994118 ^ var1, 13) - -654610827;
                    var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ -50400777, 12)));
                    var70 = Integer.rotateRight(790140899 ^ var1, 8) + -1202191432;
                    var3 -= 4;
                    continue;
                }

                if (var3 == -1604265445) {
                    int var68 = Integer.rotateLeft(1571299073 ^ var1, 14) + 1538875482;
                    var68 = (int)(-6982073400360113329L ^ var1 ^ -6987190673405864988L);
                    var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ -50400777, 12)));
                    var3--;
                    continue;
                }

                int var62 = Integer.rotateLeft(1919778924 ^ var1, 17) - -543151025;
                if (var3 == -1339093729) {
                    var62 = Integer.rotateLeft(-1272285720 ^ var1, 9) + -712907181;
                    var2 = Integer.rotateLeft(var1 ^ -1198607210, 12) ^ 1128767462 ^ 1128767462;
                    var62 = Integer.rotateLeft(428987616 ^ var1, 6) + 486958683;
                    var62 = (int)(6247616134815469931L ^ var1 ^ 503063860122550454L);
                    var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ -422748290, 12)));
                    var62 = (int)(1051764137577603158L ^ var1 ^ -4133474128079638304L);
                    var2 = (int)(Integer.rotateLeft(var1 ^ -50400777, 12) ^ 3645442034251476656L ^ 3645442034251476656L);
                    var3 -= 4;
                    continue;
                }
            }

            int var63 = Integer.rotateRight(1127626887 ^ var1, 11) - 669939604;
            var2 = Integer.rotateLeft(var1 ^ -50400777, 12) + 1107941896 - 1107941896;
        }
    }

    private Cls_366 id_8887(Cls_785 var1) {
        try {
            int var2 = 1207225115;
            var2 = Integer.rotateLeft(var2 * 711675281, 25) ^ -832558738;
            var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 22);
            int var3 = var2 ^ 588718945;
            if ((var3 ^ var2) != 588718945) {
                int var10000 = (1692657786 ^ var2) - -1495812305;
            }

            if ((889 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        return var1 == Cls_785.id_3929 ? this.id_10108 : this.id_2474;
    }

    private float id_10905() {
        return (float)(mc.field_1729.method_1604() * mc.method_22683().method_4502() / Math.max(1, mc.method_22683().method_4507()));
    }

    private void Cls_299(class_5944 var1, String var2, float var3) {
        int var6 = 0;
        int var4 = -965000890;
        var4 = Integer.rotateLeft(var4 * 1708813389, 20) ^ -859253910;
        var4 = System.identityHashCode(this) ^ var4;
        int var5 = var4 - -1170707224;

        while (true) {
            var6 = var4 - var5;
            if (var6 == -359739609) {
                int var10000 = (Integer.rotateRight(1784591867 ^ var4, 16) + -438982496) * 1784591867;
                var5 = var4 - -707648194;
                var10000 = (Integer.rotateRight(1081424287 ^ var4, 11) - -762340996) * 1081424287;
                var5 = (int)(var4 - -1170707224 ^ 1066312562375938909L ^ 1066312562375938909L);
            } else if (var6 != -57146062) {
                int var42 = Integer.rotateLeft(-1959999968 ^ var4, 4) + -557212389;
                if (var6 != 914014732) {
                    switch (var6) {
                        case -2054890447:
                            var42 = Integer.rotateRight(1844732143 ^ var4, 16) - 1425366060;
                            var5 = (int)(var4 - -127450569 ^ 5528342170753722000L ^ 5528342170753722000L);
                            var42 = Integer.rotateRight(-825808982 ^ var4, 12) + 242969809;
                            var5 = var4 - -1170707224;
                            break;
                        case -1869732027:
                            var42 = (Integer.rotateRight(1094424438 ^ var4, 11) - -359336315) * 1094424439;
                            return;
                        case -1312784027:
                            var42 = Integer.rotateLeft(-750069568 ^ var4, 13) + -1704075653;

                            try {
                                var6 += 2;
                                if ((-254289427026956755L ^ var4 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var5 = var4 - -1170707224;
                            } catch (UnsupportedOperationException var13) {
                                var5 = var4 - -1170707224 ^ -2031911561 ^ -2031911561;
                            }

                            var6 += 5;
                            break;
                        case -1198150625:
                            var42 = (Integer.rotateRight(-125589450 ^ var4, 18) - 474938821) * -125589449;
                            var5 = var4 - 1585989272 + -1605662031 - -1605662031;
                            var42 = Integer.rotateLeft(190170592 ^ var4, 4) + 1673565531;
                            var5 = var4 - -1170707224 + -1506493550 - -1506493550;
                            var6 += 3;
                            break;
                        case -1170707224:
                            var42 = Integer.rotateLeft(-421083956 ^ var4, 15) - -95456273;
                            if (var1.method_34582(var2) != null) {
                                try {
                                    var6--;
                                    if ((-4821981315526537377L ^ var4 | 1L) == 0L) {
                                        throw new UnsupportedOperationException();
                                    }

                                    var5 = Integer.reverse(Integer.reverse(var4 - -1129123114));
                                } catch (UnsupportedOperationException var16) {
                                    var5 = Integer.reverse(Integer.reverse(var4 - -1129123114));
                                }

                                var6++;
                            } else {
                                var5 = var4 - 939228265;
                                var42 = (Integer.rotateLeft(-322168171 ^ var4, 16) - -1324034234) * -322168171;
                                var42 = (int)(3350313807125998415L ^ var4 ^ -7773068808381927124L);
                                var5 = var4 - -1869732027;
                            }
                            break;
                        case -1129123114:
                            var42 = Integer.rotateLeft(-132779156 ^ var4, 18) - 252057935;
                            id_1751(id_0496(var1, var2), var3);

                            try {
                                var6 -= 2;
                                if ((4011171530061191959L ^ var4 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var5 = Integer.reverse(Integer.reverse(var4 - -1869732027));
                            } catch (IllegalStateException var15) {
                                var5 = var4 - -1869732027;
                            }

                            var6 += 3;
                            break;
                        case -76280138:
                            var42 = Integer.rotateLeft(1700221444 ^ var4, 15) - 1240501687;

                            try {
                                var6 += 4;
                                if ((5081535968854620349L ^ var4 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var5 = var4 - -1170707224 ^ -81957155 ^ -81957155;
                            } catch (IllegalStateException var11) {
                                var5 = var4 - -1170707224 + -852525075 - -852525075;
                            }
                            break;
                        case 666104679:
                            var42 = (Integer.rotateRight(-1580340074 ^ var4, 7) - -1672657563) * -1580340073;
                            var5 = Integer.reverse(Integer.reverse(var4 - -717247855));
                            var42 = (Integer.rotateLeft(-708625351 ^ var4, 13) + -419304926) * -708625351;
                            var42 = (int)(1689291881786436431L ^ var4 ^ -2776325021814389966L);

                            try {
                                var6 += 2;
                                if ((-8943287705104020419L ^ var4 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var5 = var4 - -1170707224 + 239991570 - 239991570;
                            } catch (UnsupportedOperationException var10) {
                                var5 = var4 - -1170707224 + 715237526 - 715237526;
                            }

                            var6 -= 3;
                            break;
                        case 1121581618:
                            var42 = (Integer.rotateRight(1435016055 ^ var4, 13) - 1609069220) * 1435016055;
                            var5 = (int)(var4 - 1220538407 ^ -1927680716468054411L ^ -1927680716468054411L);
                            var42 = (Integer.rotateLeft(-1013755599 ^ var4, 11) + -1288408022) * -1013755599;
                            var42 = (int)(81626695942335311L ^ var4 ^ 245590328151224210L);

                            try {
                                var6 += 3;
                                var5 = Integer.reverse(Integer.reverse(var4 - -1170707224));
                            } catch (IllegalArgumentException var12) {
                                var5 = Integer.reverse(Integer.reverse(var4 - -1170707224));
                            }

                            var6 += 2;
                            break;
                        case 1305626748:
                            var42 = (Integer.rotateLeft(424620849 ^ var4, 6) + 351588906) * 424620849;
                            var42 = (int)(-2594745134762103985L ^ var4 ^ -4077865314124555734L);
                            var5 = var4 - 1692220958 ^ 2008549853 ^ 2008549853;
                            var42 = (Integer.rotateRight(972397598 ^ var4, 10) - 152798941) * 972397599;

                            try {
                                var6 -= 5;
                                var5 = (int)(var4 - -1170707224 ^ -6728531726409622951L ^ -6728531726409622951L);
                            } catch (NoSuchElementException var7) {
                                var5 = var4 - -1170707224;
                            }

                            var6 += 3;
                            break;
                        case 1566043724:
                            var42 = Integer.rotateRight(1364296390 ^ var4, 13) - -583240395;
                            var5 = var4 - 454022991 ^ 854826521 ^ 854826521;
                            var42 = Integer.rotateRight(1240647695 ^ var4, 12) - -121382644;

                            try {
                                var6--;
                                if ((2801605254272161965L ^ var4 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var5 = Integer.reverse(Integer.reverse(var4 - -1170707224));
                            } catch (NoSuchElementException var9) {
                                var5 = var4 - -1170707224;
                            }

                            var6++;
                            break;
                        default:
                            var42 = (Integer.rotateLeft(1521868445 ^ var4, 14) - 6526014) * 1521868445;
                            var42 = (int)(-7491895621942187185L ^ var4 ^ 2031267580403555807L);
                            var5 = var4 - -1170707224 ^ -2035705150 ^ -2035705150;
                    }
                } else {
                    var42 = Integer.rotateRight(-646606877 ^ var4, 14) + 1503267768;
                    var5 = var4 - -1338686441 + 1301102346 - 1301102346;
                    var42 = Integer.rotateLeft(2091364836 ^ var4, 18) - 481044951;

                    try {
                        var6 += 4;
                        if ((3757772135146728601L ^ var4 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var5 = var4 - -1170707224 ^ 2043187932 ^ 2043187932;
                    } catch (IllegalStateException var8) {
                        var5 = var4 - -1170707224 ^ -182205713 ^ -182205713;
                    }

                    var6++;
                }
            } else {
                int var69 = (Integer.rotateRight(633635482 ^ var4, 7) + -1758892063) * 633635483;
                var5 = var4 - 1632261976 ^ 44602273 ^ 44602273;
                var69 = Integer.rotateLeft(-297523968 ^ var4, 16) + -560063941;

                try {
                    var6 += 3;
                    if ((6415057581349703571L ^ var4 | 1L) == 0L) {
                        throw new IllegalArgumentException();
                    }

                    var5 = var4 - -1170707224 + 764095030 - 764095030;
                } catch (IllegalArgumentException var14) {
                    var5 = var4 - -1170707224 ^ -1571983129 ^ -1571983129;
                }
            }
        }
    }

    private float id_10824() {
        return (float)(mc.field_1729.method_1603() * mc.method_22683().method_4486() / Math.max(1, mc.method_22683().method_4480()));
    }

    private void id_3831(int var1, int var2) {
        Matrix4fStack var3 = RenderSystem.getModelViewStack();
        var3.pushMatrix();
        var3.identity();
        RenderSystem.setProjectionMatrix(new Matrix4f().setOrtho(0.0F, var1, var2, 0.0F, -1000.0F, 1000.0F), class_10366.field_54954);
        Matrix4f var4 = new Matrix4f();
        class_287 var5 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1576);
        var5.method_22918(var4, 0.0F, 0.0F, 0.0F).method_39415(-1);
        var5.method_22918(var4, 0.0F, var2, 0.0F).method_39415(-1);
        var5.method_22918(var4, var1, var2, 0.0F).method_39415(-1);
        var5.method_22918(var4, var1, 0.0F, 0.0F).method_39415(-1);
        class_286.method_43433(var5.method_60800());
        var3.popMatrix();
    }

    private void id_10059(class_6367 var1) {
        int var4 = 0;
        int var2 = -581571504;
        var2 = Integer.rotateLeft(var2 * 1439686063, 17) ^ -1820610018;
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 25);
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 6);
        int var3 = var2 ^ 1828511421 ^ 105139228 ^ 105139228;

        while (true) {
            switch (var3 ^ var2) {
                case -1736965896:
                    int var53 = Integer.rotateRight(2081911138 ^ var2, 18) + 187980313;
                    var3 = (int)(var2 ^ 1307707426 ^ -8616054971210202295L ^ -8616054971210202295L);
                    var53 = Integer.rotateLeft(1228169581 ^ var2, 12) - -508204178;
                    var53 = (int)(-8392792912385742001L ^ var2 ^ 7192392753370151644L);

                    try {
                        var4++;
                        if ((-7622739271954440989L ^ var2 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var3 = var2 ^ 1828511421;
                    } catch (NoSuchElementException var9) {
                        var3 = (var2 ^ 1828511421) + 1074236848 - 1074236848;
                    }
                    break;
                case -1586117105:
                    int var52 = (Integer.rotateLeft(379993848 ^ var2, 5) + -1031848125) * 379993849;

                    try {
                        var4 -= 5;
                        var3 = (var2 ^ 1828511421) + -543667239 - -543667239;
                    } catch (IllegalStateException var12) {
                        var3 = var2 ^ 1828511421 ^ -2084880745 ^ -2084880745;
                    }

                    var4 += 5;
                    break;
                case -1524598581:
                    int var51 = (Integer.rotateRight(-1701151618 ^ var2, 6) - -1122848131) * -1701151617;

                    try {
                        var3 = (var2 ^ 1828511421) + -1832337038 - -1832337038;
                    } catch (IllegalStateException var6) {
                        var3 = var2 ^ 1828511421 ^ 1186599042 ^ 1186599042;
                    }

                    var4 -= 5;
                    break;
                case -1374807232:
                    int var48 = Integer.rotateLeft(-1193975991 ^ var2, 10) + 1714694418;
                    var48 = (int)(8820283876415171407L ^ var2 ^ 2276713760095295774L);
                    var3 = Integer.reverse(Integer.reverse(var2 ^ 1828511421));
                    var48 = (Integer.rotateRight(-1870441549 ^ var2, 5) + -2075868696) * -1870441549;
                    break;
                case -621744120:
                    int var45 = Integer.rotateLeft(1881676869 ^ var2, 17) - -1724314730;
                    var45 = (int)(-5576948959410853041L ^ var2 ^ -7385759240428140316L);
                    var3 = (int)(var2 ^ -1358015231 ^ 891783889002907796L ^ 891783889002907796L);
                    var45 = (Integer.rotateRight(-1468979946 ^ var2, 8) - 1779506405) * -1468979945;
                    var3 = (var2 ^ 1828511421) + -913597082 - -913597082;
                    var4 -= 4;
                    break;
                case -464180521:
                    int var43 = (Integer.rotateRight(537375962 ^ var2, 7) + -447969887) * 537375963;
                    var3 = (var2 ^ 1365451815) + 49933061 - 49933061;
                    var43 = (Integer.rotateRight(-212072262 ^ var2, 17) + 2088938945) * -212072261;

                    try {
                        var4++;
                        if ((2888098783003198091L ^ var2 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var3 = Integer.reverse(Integer.reverse(var2 ^ 1828511421));
                    } catch (IllegalStateException var8) {
                        var3 = (int)(var2 ^ 1828511421 ^ 5702501953328255308L ^ 5702501953328255308L);
                    }

                    var4 += 4;
                    break;
                case -412350519:
                    int var40 = Integer.rotateLeft(1986407432 ^ var2, 17) + 1522332723;
                    id_10026(var1.method_30278());
                    GlStateManager._texParameter(90839331 ^ 90838210, id_4870(345363216 ^ 76927376, 4), -321072690 ^ -321062961);
                    GlStateManager._texParameter(-181004843 ^ -181004236, 2008776409 + -2008766169, Integer.reverse(-1767107315) ^ -1331162264);
                    var3 = (var2 ^ 44730401) + 330186709 - 330186709;
                    var40 = (Integer.rotateLeft(624908093 ^ var2, 7) - -2029441122) * 624908093;
                    var40 = (int)(-1761478100168414385L ^ var2 ^ 1112533256419959498L);
                    var4--;
                    break;
                case -107142083:
                    int var37 = (Integer.rotateLeft(1619422072 ^ var2, 15) + -1264278845) * 1619422073;
                    var3 = (int)(var2 ^ -740563726 ^ -8998954323328521348L ^ -8998954323328521348L);
                    var37 = (Integer.rotateLeft(37785469 ^ var2, 3) - 1244594014) * 37785469;
                    var37 = (int)(-4543532514633520305L ^ var2 ^ -4616045469595325387L);
                    var3 = var2 ^ 1828511421 ^ -112011050 ^ -112011050;
                    break;
                case 44730401:
                    int var36 = Integer.rotateRight(-1502823509 ^ var2, 7) + 730355952;
                    GlStateManager._bindTexture(0);
                    return;
                case 458897316:
                    int var33 = Integer.rotateLeft(-331507740 ^ var2, 16) - -1613560873;
                    var3 = var2 ^ -2000774460;
                    var33 = Integer.rotateLeft(-826732503 ^ var2, 12) + 214340658;
                    var33 = (int)(867996346975841103L ^ var2 ^ -9126400496406776378L);

                    try {
                        var3 = (var2 ^ 1828511421) + -1752459305 - -1752459305;
                    } catch (ArithmeticException var11) {
                        var3 = Integer.reverse(Integer.reverse(var2 ^ 1828511421));
                    }
                    break;
                case 661387658:
                    int var32 = (Integer.rotateRight(318825950 ^ var2, 5) - 1366914333) * 318825951;

                    try {
                        var4 -= 2;
                        var3 = var2 ^ 1828511421;
                    } catch (UnsupportedOperationException var7) {
                        var3 = var2 ^ 1828511421;
                    }

                    var4++;
                    break;
                case 1142201459:
                    int var30 = Integer.rotateLeft(2088590344 ^ var2, 18) + 395035699;
                    var3 = (int)(var2 ^ 1628337591 ^ 6878901054292616315L ^ 6878901054292616315L);
                    var30 = (Integer.rotateRight(-2009249065 ^ var2, 4) - -2083934396) * -2009249065;

                    try {
                        var4 -= 4;
                        var3 = (int)(var2 ^ 1828511421 ^ 4619797451654194948L ^ 4619797451654194948L);
                    } catch (IllegalStateException var10) {
                        var3 = (int)(var2 ^ 1828511421 ^ 7506275302569681754L ^ 7506275302569681754L);
                    }
                    break;
                case 1828511421:
                    int var28 = Integer.rotateRight(-1388603702 ^ var2, 8) + -23797327;
                    id_10916(var1.method_30277());
                    GlStateManager._texParameter(2007992335 ^ 2007991790, 77603478 - 77593237, id_10917(1607938161 ^ 1607815265, 28));
                    id_2027(Integer.rotateLeft(-682634951 ^ -1203252935, 13), -1120989245 ^ -1120983101, -998003398 + 998013127);
                    if (var1.method_30278() != -1) {
                        try {
                            if ((6880852319274571225L ^ var2 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var3 = var2 ^ -412350519;
                        } catch (ArithmeticException var13) {
                            var3 = (int)(var2 ^ -412350519 ^ 2866879736306345857L ^ 2866879736306345857L);
                        }

                        var4 -= 5;
                    } else {
                        var3 = var2 ^ -465705784 ^ -571547899 ^ -571547899;
                        var28 = (Integer.rotateRight(-1008862950 ^ var2, 11) + -1136735903) * -1008862949;
                        var3 = (var2 ^ 44730401) + -1150396625 - -1150396625;
                    }
                    break;
                case 1855315232:
                    int var26 = (Integer.rotateRight(1975458194 ^ var2, 17) + 1182906345) * 1975458195;
                    var3 = Integer.reverse(Integer.reverse(var2 ^ -1956601119));
                    var26 = Integer.rotateRight(231392334 ^ var2, 4) - -1343527763;

                    try {
                        var4 += 5;
                        if ((-5982081728070353833L ^ var2 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var3 = (int)(var2 ^ 1828511421 ^ -7926709499486224933L ^ -7926709499486224933L);
                    } catch (IllegalArgumentException var5) {
                        var3 = (int)(var2 ^ 1828511421 ^ -150214834695431617L ^ -150214834695431617L);
                    }

                    var4 += 3;
                    break;
                default:
                    int var10000 = Integer.rotateLeft(1820420045 ^ var2, 16) - 671691022;
                    var10000 = (int)(-5894145454000247985L ^ var2 ^ 7967011889277890998L);
                    var3 = Integer.reverse(Integer.reverse(var2 ^ 1828511421));
            }
        }
    }

    private class_6367 id_5791(class_6367 var1, int var2, int var3, boolean var4) {
        int var5 = id_1772.id_9409(1165876255);
        var5 = Integer.rotateLeft(var2 ^ var5, 27);
        var5 = Integer.rotateLeft(var3 ^ var5, 8);
        int var6 = var5 ^ 1180956052;
        if ((var6 ^ var5) != 1180956052) {
            int var10000 = Integer.rotateRight(52308363 ^ var5, 3) + 1694803728;
        }

        if (var1 == null) {
            var1 = new class_6367(var2, var3, var4);
        } else if (var1.field_1482 != var2 || var1.field_1481 != var3) {
            var1.method_1234(var2, var3);
        }

        id_10918(this, var1);
        return var1;
    }

    private void id_10907(int var1, int var2) {
        try {
            int var3 = 371288219;
            var3 = Integer.rotateLeft(var3 * 951732371, 26) ^ 1127030581;
            var3 = System.identityHashCode(this) ^ var3;
            int var4 = var3 ^ -102754909;
            if ((var4 ^ var3) != -102754909) {
                int var10000 = (-272532168 ^ var3) - -1962192937;
            }

            if ((846 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        if (id_4551()) {
            throw null;
        }

        this.Cls_323 = id_5816(this, this.Cls_323, var1, var2, true);
        this.id_9908 = this.id_5791(this.id_9908, var1, var2, false);
    }

    private void id_10903(class_5944 var1, String var2, float var3, float var4) {
        try {
            int var5 = -126783116;
            var5 = Integer.rotateLeft(var5 * 1560883471, 19) ^ -92177612;
            var5 = System.identityHashCode(this) ^ var5;
            var5 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var5;
            int var6 = var5 ^ 1904721600;
            if ((var6 ^ var5) != 1904721600) {
                int var10000 = (-1980313676 ^ var5) - 2092180585;
            }

            if ((901 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var7) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            id_4101();
            throw null;
        }

        if (var1.method_34582(var2) != null) {
            var1.method_34582(var2).method_1255(var3, var4);
        }
    }

    private void id_7212() {
        try {
            int var1 = -1757530923;
            var1 = Integer.rotateLeft(var1 * 215689051, 18) ^ 189484849;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ -89842262;
            if ((var2 ^ var1) != -89842262) {
                int var10000 = (1838885247 ^ var1) + 1927025754;
            }

            if ((692 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (!id_10919()) {
            Cls_834.id_0022();
            throw null;
        }

        id_10920(this, this.Cls_323);
        this.id_10921(this.id_9908);
        this.Cls_323 = null;
        this.id_9908 = null;
    }

    private void id_10921(class_6367 var1) {
        int var4 = 0;
        int var2 = 885710968;
        var2 = Integer.rotateLeft(var2 * 1118938955, 19) ^ 894586621;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 17);
        int var3 = (int)(var2 ^ -1896752157 ^ -1535691809753435566L ^ -1535691809753435566L);

        while (true) {
            switch (var3 ^ var2) {
                case -2006828067:
                    int var60 = Integer.rotateLeft(-103865851 ^ var2, 18) - 1148370390;
                    var60 = (int)(4286736593140902735L ^ var2 ^ -1945410890564510934L);

                    try {
                        var4 += 3;
                        if ((1619177559857035583L ^ var2 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var3 = Integer.reverse(Integer.reverse(var2 ^ -1896752157));
                    } catch (UnsupportedOperationException var7) {
                        var3 = var2 ^ -1896752157;
                    }

                    var4++;
                    break;
                case -1975157068:
                    int var58 = (Integer.rotateRight(-961489806 ^ var2, 11) + 331831561) * -961489805;
                    var3 = (var2 ^ 1773450493) + 1939111332 - 1939111332;
                    var58 = Integer.rotateRight(-1286893466 ^ var2, 9) - -1165747307;

                    try {
                        var3 = (var2 ^ -1896752157) + 1770430631 - 1770430631;
                    } catch (UnsupportedOperationException var10) {
                        var3 = (var2 ^ -1896752157) + -942603668 - -942603668;
                    }

                    var4++;
                    break;
                case -1968251714:
                    int var56 = Integer.rotateLeft(-35503328 ^ var2, 18) + -1027358693;
                    var3 = var2 ^ -1058713633 ^ -2138486230 ^ -2138486230;
                    var56 = Integer.rotateRight(1653842831 ^ var2, 15) - -197235316;

                    try {
                        var4 -= 5;
                        if ((-1291867508869060201L ^ var2 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var3 = Integer.reverse(Integer.reverse(var2 ^ -1896752157));
                    } catch (IllegalStateException var5) {
                        var3 = (int)(var2 ^ -1896752157 ^ -8164547623407959071L ^ -8164547623407959071L);
                    }

                    var4 -= 3;
                    break;
                case -1896752157:
                    int var54 = Integer.rotateRight(-587249074 ^ var2, 14) - -951607635;
                    if (var1 == null) {
                        try {
                            var4 += 5;
                            var3 = (int)(var2 ^ -320612611 ^ -3998079717104236287L ^ -3998079717104236287L);
                        } catch (NoSuchElementException var12) {
                            var3 = Integer.reverse(Integer.reverse(var2 ^ -320612611));
                        }

                        var4 -= 3;
                    } else {
                        var3 = var2 ^ -1463683118 ^ 1055780161 ^ 1055780161;
                        var54 = (Integer.rotateRight(2051405915 ^ var2, 18) + -757681600) * 2051405915;
                        var3 = Integer.reverse(Integer.reverse(var2 ^ -994113728));
                        var4 += 2;
                    }
                    break;
                case -1462814255:
                    int var52 = Integer.rotateLeft(899939848 ^ var2, 9) + -2093391309;
                    var3 = Integer.reverse(Integer.reverse(var2 ^ -1896752157));
                    var52 = Integer.rotateRight(-278752117 ^ var2, 16) + 21863440;
                    var4 += 3;
                    break;
                case -1266156643:
                    int var50 = Integer.rotateLeft(1970599753 ^ var2, 17) + 1032294674;
                    var50 = (int)(-5204373963960685745L ^ var2 ^ 5735478273915798109L);

                    try {
                        var4--;
                        if ((-9023845402149729509L ^ var2 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var3 = Integer.reverse(Integer.reverse(var2 ^ -1896752157));
                    } catch (ArithmeticException var9) {
                        var3 = Integer.reverse(Integer.reverse(var2 ^ -1896752157));
                    }

                    var4 -= 5;
                    break;
                case -994113728:
                    int var49 = Integer.rotateRight(776043142 ^ var2, 8) - -1639221899;
                    var1.method_1238();

                    try {
                        var4 -= 2;
                        if ((-5832598732933779537L ^ var2 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var3 = Integer.reverse(Integer.reverse(var2 ^ -320612611));
                    } catch (ArithmeticException var11) {
                        var3 = (var2 ^ -320612611) + 1868193244 - 1868193244;
                    }

                    var4 -= 3;
                    break;
                case -321295022:
                    int var46 = (Integer.rotateRight(-126475941 ^ var2, 18) + 447457600) * -126475941;
                    var3 = var2 ^ 2020713391;
                    var46 = (Integer.rotateLeft(-2116367759 ^ var2, 3) + -1109646614) * -2116367759;
                    var46 = (int)(4857242476367637327L ^ var2 ^ 3884498827066551041L);

                    try {
                        var4++;
                        if ((-3896405545909159135L ^ var2 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var3 = (int)(var2 ^ -1896752157 ^ 7322902918649715507L ^ 7322902918649715507L);
                    } catch (NoSuchElementException var6) {
                        var3 = (int)(var2 ^ -1896752157 ^ 4347816790327318967L ^ 4347816790327318967L);
                    }

                    var4--;
                    break;
                case -320612611:
                    int var44 = (Integer.rotateLeft(-604738991 ^ var2, 14) + -1493795062) * -604738991;
                    var44 = (int)(1821359068121721679L ^ var2 ^ 8478170446984486748L);
                    return;
                case -120986349:
                    int var40 = Integer.rotateRight(287450987 ^ var2, 5) + 394290480;
                    var3 = (int)(var2 ^ -740206267 ^ 7557817482848867762L ^ 7557817482848867762L);
                    var40 = (Integer.rotateLeft(-343729963 ^ var2, 16) - -1992449786) * -343729963;
                    var40 = (int)(2968354737630800719L ^ var2 ^ -8025270387514671182L);
                    var3 = var2 ^ -1221236478 ^ -748169948 ^ -748169948;
                    var40 = Integer.rotateRight(-2058663541 ^ var2, 3) + 679184144;
                    var3 = Integer.reverse(Integer.reverse(var2 ^ -1896752157));
                    break;
                case 668498459:
                    int var36 = Integer.rotateRight(1325332227 ^ var2, 12) + -1791129448;
                    var3 = var2 ^ -2122782996;
                    var36 = (Integer.rotateLeft(562605757 ^ var2, 7) - 334153758) * 562605757;
                    var36 = (int)(-2073344128026612913L ^ var2 ^ -256561030300669019L);
                    var3 = (int)(var2 ^ 1536924394 ^ -5686452050142422098L ^ -5686452050142422098L);
                    var36 = Integer.rotateLeft(1032491820 ^ var2, 10) - 2015719823;
                    var3 = Integer.reverse(Integer.reverse(var2 ^ -1896752157));
                    var4 -= 5;
                    break;
                case 1050804086:
                    int var34 = (Integer.rotateLeft(-1684014539 ^ var2, 6) - -591598682) * -1684014539;
                    var34 = (int)(6425884637332302671L ^ var2 ^ 6152061239447592843L);

                    try {
                        var4 += 2;
                        var3 = Integer.reverse(Integer.reverse(var2 ^ -1896752157));
                    } catch (IllegalArgumentException var8) {
                        var3 = var2 ^ -1896752157 ^ -1078963364 ^ -1078963364;
                    }

                    var4 -= 3;
                    break;
                case 1437911484:
                    int var30 = (Integer.rotateLeft(840684541 ^ var2, 9) - 364661470) * 840684541;
                    var30 = (int)(-1105213969287287985L ^ var2 ^ 500043707097566339L);
                    var3 = (int)(var2 ^ -318172833 ^ -4678909510614840780L ^ -4678909510614840780L);
                    var30 = Integer.rotateLeft(509449796 ^ var2, 6) - -1313681033;
                    var3 = (int)(var2 ^ -1485220096 ^ -2116289327021531819L ^ -2116289327021531819L);
                    var30 = (Integer.rotateRight(1769325886 ^ var2, 16) - -912227907) * 1769325887;
                    var3 = var2 ^ -1896752157 ^ 1053251946 ^ 1053251946;
                    var4 += 3;
                    break;
                case 1931501259:
                    int var27 = Integer.rotateLeft(295886148 ^ var2, 5) - 655780471;
                    var3 = var2 ^ -346249869;
                    var27 = (Integer.rotateLeft(-50133635 ^ var2, 18) - -1480898210) * -50133635;
                    var27 = (int)(4589637787301768015L ^ var2 ^ -6057197350353775950L);
                    var3 = var2 ^ -1896752157;
                    var4 += 5;
                    break;
                default:
                    int var10000 = (Integer.rotateRight(207646714 ^ var2, 4) + -2079641983) * 207646715;
                    var3 = var2 ^ -1896752157;
            }
        }
    }

    private static boolean id_2076() {
        int var0 = 1130185274;
        var0 = Integer.rotateLeft(var0 * -498717557, 8) ^ 775931415;
        int var1 = var0 ^ 1822961890;
        if ((var1 ^ var0) != 1822961890) {
            int var10000 = (804614872 ^ var0) + 3191643;
        }

        return true;
    }

    private Cls_366 id_0599(String var1, float var2) {
        Cls_366 var3 = null;
        int var6 = 0;
        int var4 = -461054521;
        var4 = Integer.rotateLeft(var4 * -1577030181, 4) ^ -1023795687;
        var4 = Integer.rotateRight(System.identityHashCode(this) ^ var4, 20);
        var4 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var4;
        int var5 = Integer.reverse(var4 ^ 532228013 ^ 530390351) + -457391199 - -457391199;

        while (true) {
            switch (Integer.reverse(var5) ^ var4 ^ 530390351) {
                case 532228013:
                    int var61 = (Integer.rotateRight(1379941714 ^ var4, 13) + -98235351) * 1379941715;
                    if (!Cls_834.id_0021()) {
                        var5 = Integer.reverse(Integer.reverse(Integer.reverse(var4 ^ 532228014 ^ 530390351)));
                    } else {
                        try {
                            if ((8498743687676628929L ^ var4 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var5 = Integer.reverse(var4 ^ 532228015 ^ 530390351) ^ -303100049 ^ -303100049;
                        } catch (UnsupportedOperationException var11) {
                            var5 = Integer.reverse(var4 ^ 532228015 ^ 530390351);
                        }

                        var6 -= 5;
                    }
                    break;
                case 532228014:
                    int var60 = Integer.rotateRight(-1111240914 ^ var4, 10) - -15485491;
                    id_10922();

                    try {
                        var5 = Integer.reverse(var4 ^ 532228015 ^ 530390351) ^ 1897573334 ^ 1897573334;
                    } catch (NoSuchElementException var10) {
                        var5 = Integer.reverse(var4 ^ 532228015 ^ 530390351);
                    }
                    break;
                case 532228015:
                    int var57 = Integer.rotateLeft(1226597032 ^ var4, 12) + -556953197;
                    var3 = Cls_458(
                            id_10923(new Cls_366(this, var1, ViewModelModule::id_2076), Float.intBitsToFloat(Integer.reverse(-798693835) ^ 1812407819)),
                            Float.intBitsToFloat(1702691423 - 622658143)
                        )
                        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(-748152159 ^ 841981659, 11)))
                        .id_0157(var2);
                    var57 = (int)(-2179278618803896643L ^ var4 ^ -5316433810213278126L);
                    var5 = Integer.reverse(var4 ^ 1604796653 ^ 530390351) ^ 1200116010 ^ 1200116010;
                    var57 = (int)(-2774701333163172373L ^ var4 ^ 8276915385839656749L);
                    var5 = (int)(Integer.reverse(var4 ^ 532228016 ^ 530390351) ^ -4214536282346028028L ^ -4214536282346028028L);
                    var6 -= 5;
                    break;
                case 532228016:
                    return var3;
                case 532228017:
                    int var53 = (Integer.rotateLeft(-964480971 ^ var4, 11) - 239105446) * -964480971;
                    var53 = (int)(302196407875726159L ^ var4 ^ -4512462678165707342L);
                    var5 = Integer.reverse(Integer.reverse(Integer.reverse(var4 ^ -521018691 ^ 530390351)));
                    var53 = Integer.rotateLeft(62281704 ^ var4, 3) + 2003977299;
                    var5 = Integer.reverse(var4 ^ 71723115 ^ 530390351) + 1838496528 - 1838496528;
                    var53 = (Integer.rotateRight(1147852159 ^ var4, 11) - 1296923036) * 1147852159;
                    var5 = Integer.reverse(var4 ^ 532228013 ^ 530390351) ^ -802122866 ^ -802122866;
                    var6 -= 2;
                    break;
                case 532228018:
                    int var49 = (Integer.rotateLeft(1618793437 ^ var4, 15) - -1283766530) * 1618793437;
                    var49 = (int)(-6715291592668419249L ^ var4 ^ 482029308588124237L);
                    var49 = (int)(7741722024517429645L ^ var4 ^ -4385618833579345103L);
                    var5 = Integer.reverse(var4 ^ -2026517382 ^ 530390351);
                    var49 = (int)(-822737725331617852L ^ var4 ^ -1892787120407427845L);
                    var5 = Integer.reverse(Integer.reverse(Integer.reverse(var4 ^ 532228013 ^ 530390351)));
                    var6++;
                    break;
                case 532228019:
                    int var47 = (Integer.rotateRight(-686566402 ^ var4, 13) - 264522493) * -686566401;
                    var5 = Integer.reverse(var4 ^ 532228013 ^ 530390351);
                    var47 = Integer.rotateRight(698526607 ^ var4, 8) - 252732812;
                    var6++;
                    break;
                case 532228020:
                    int var45 = Integer.rotateRight(-1175457077 ^ var4, 10) + -2006186544;
                    var45 = (int)(-8650952074624181232L ^ var4 ^ -5428893078255132110L);
                    var5 = (int)(Integer.reverse(var4 ^ 532228013 ^ 530390351) ^ -2653993955273682611L ^ -2653993955273682611L);
                    var6 += 5;
                    break;
                case 532228021:
                    int var41 = (Integer.rotateLeft(-486339787 ^ var4, 15) - -2118387034) * -486339787;
                    var41 = (int)(2427903128575994703L ^ var4 ^ -5233038618544968014L);
                    var41 = (int)(1970028649849032486L ^ var4 ^ 1751288393560202108L);
                    var5 = Integer.reverse(var4 ^ -1612362357 ^ 530390351) + 1761292448 - 1761292448;
                    var41 = (int)(-537524621222045021L ^ var4 ^ 6131686776284142789L);
                    var5 = Integer.reverse(var4 ^ 532228013 ^ 530390351) + 1633994607 - 1633994607;
                    break;
                case 532228022:
                    int var38 = (Integer.rotateLeft(-209153291 ^ var4, 17) - -2115540250) * -209153291;
                    var38 = (int)(3547214486867077967L ^ var4 ^ -8871947117460336731L);
                    var5 = (int)(Integer.reverse(var4 ^ -1122757859 ^ 530390351) ^ 8588842034254479709L ^ 8588842034254479709L);
                    var38 = Integer.rotateRight(1602035779 ^ var4, 14) + -1803253928;

                    try {
                        if ((8582342907511619393L ^ var4 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var5 = Integer.reverse(var4 ^ 532228013 ^ 530390351);
                    } catch (UnsupportedOperationException var9) {
                        var5 = Integer.reverse(var4 ^ 532228013 ^ 530390351) ^ 1755474932 ^ 1755474932;
                    }

                    var6++;
                    break;
                case 532228023:
                    int var37 = (Integer.rotateRight(-2066334498 ^ var4, 3) - 441384477) * -2066334497;

                    try {
                        var6++;
                        if ((-4609654837131909601L ^ var4 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var5 = Integer.reverse(Integer.reverse(Integer.reverse(var4 ^ 532228013 ^ 530390351)));
                    } catch (ArithmeticException var8) {
                        var5 = Integer.reverse(var4 ^ 532228013 ^ 530390351) ^ 1443101630 ^ 1443101630;
                    }
                    break;
                case 532228024:
                    int var34 = (Integer.rotateRight(1320318642 ^ var4, 12) + -1946550583) * 1320318643;
                    var5 = Integer.reverse(var4 ^ 919407542 ^ 530390351);
                    var34 = (Integer.rotateLeft(-873743055 ^ var4, 12) + -1242986454) * -873743055;
                    var34 = (int)(673590562197400399L ^ var4 ^ -2636713433365889181L);
                    var5 = Integer.reverse(var4 ^ 532228013 ^ 530390351) ^ -440699700 ^ -440699700;
                    var6 -= 5;
                    break;
                case 532228025:
                    int var31 = (Integer.rotateLeft(-1213254671 ^ var4, 9) + 1117055338) * -1213254671;
                    var31 = (int)(8439074776929332047L ^ var4 ^ -4113894111143442454L);
                    var5 = Integer.reverse(Integer.reverse(Integer.reverse(var4 ^ -814147489 ^ 530390351)));
                    var31 = (Integer.rotateRight(1548475582 ^ var4, 14) - 831347261) * 1548475583;

                    try {
                        var6++;
                        if ((6356433227367618183L ^ var4 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var5 = Integer.reverse(var4 ^ 532228013 ^ 530390351) ^ -1285177836 ^ -1285177836;
                    } catch (ArithmeticException var7) {
                        var5 = Integer.reverse(var4 ^ 532228013 ^ 530390351);
                    }

                    var6 += 2;
                    break;
                case 532228026:
                    int var28 = Integer.rotateLeft(-1189317172 ^ var4, 10) - 1859117807;
                    var5 = Integer.reverse(var4 ^ -1112508813 ^ 530390351);
                    var28 = (Integer.rotateRight(-1791169390 ^ var4, 5) + 381568233) * -1791169389;
                    var5 = Integer.reverse(var4 ^ 532228013 ^ 530390351);
                    var28 = Integer.rotateRight(-1761411606 ^ var4, 5) + 1304059537;
                    break;
                case 532228027:
                    int var25 = Integer.rotateLeft(-868816980 ^ var4, 12) - -1090278129;
                    var5 = Integer.reverse(Integer.reverse(Integer.reverse(var4 ^ -2048908859 ^ 530390351)));
                    var25 = (Integer.rotateLeft(-2002351147 ^ var4, 4) - -1870098938) * -2002351147;
                    var25 = (int)(5337933137371786063L ^ var4 ^ -5287081814073460231L);
                    var5 = (int)(Integer.reverse(var4 ^ 532228013 ^ 530390351) ^ -8012540731287966477L ^ -8012540731287966477L);
                    var6 -= 3;
                    break;
                default:
                    int var10000 = (Integer.rotateRight(2033207122 ^ var4, 18) + -1321844183) * 2033207123;
                    var5 = (int)(Integer.reverse(var4 ^ 532228013 ^ 530390351) ^ -6363725596273759393L ^ -6363725596273759393L);
            }
        }
    }

    private static boolean id_9961() {
        int var0 = -1973482438;
        var0 = Integer.rotateLeft(var0 * 49989883, 6) ^ -446573847;
        int var1 = var0 ^ 1041925182;
        if ((var1 ^ var0) != 1041925182) {
            int var10000 = (-1270511612 ^ var0) + -1802568789;
        }

        return true;
    }

    private Cls_366 id_10883(String var1) {
        Cls_366 var2 = null;
        int var5 = 0;
        int var3 = 268779019;
        var3 = Integer.rotateLeft(var3 * -359514481, 12) ^ -771938038;
        var3 = Integer.rotateRight(System.identityHashCode(this) ^ var3, 15);
        int var4 = (-930453217 * -1586466103 + -1449341202 ^ var3) + 2077408204 - 2077408204;

        while (true) {
            switch (((var4 ^ var3) - -1449341202) * -1880864903) {
                case -930453219:
                    int var50 = Integer.rotateRight(-2122389654 ^ var3, 3) + -1296325359;
                    id_10924();
                    var4 = (-930453218 * -1586466103 + -1449341202 ^ var3) + 1806946534 - 1806946534;
                    var5 += 5;
                    break;
                case -930453218:
                    int var49 = (Integer.rotateRight(64212435 ^ var3, 3) + 2063829960) * 64212435;
                    var2 = new Cls_366(this, var1, ViewModelModule::id_9961)
                        .id_0154(Float.intBitsToFloat(-43668528 + 1080500477))
                        .id_0155(Float.intBitsToFloat(38668274 - -1041365006))
                        .id_0156(Float.intBitsToFloat(411008622 - -617434719))
                        .id_0157(1.0F);

                    try {
                        if ((-8274280020519103287L ^ var3 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var4 = (-930453216 * -1586466103 + -1449341202 ^ var3) + 574128852 - 574128852;
                    } catch (ArithmeticException var12) {
                        var4 = -930453216 * -1586466103 + -1449341202 ^ var3 ^ -905027714 ^ -905027714;
                    }

                    var5 += 4;
                    break;
                case -930453217:
                    int var46 = Integer.rotateLeft(-76877431 ^ var3, 18) + 1985011410;
                    var46 = (int)(4168186682498411343L ^ var3 ^ 4762700754403843681L);
                    if (id_10925()) {
                        var46 = (int)(-3650690627078223107L ^ var3 ^ -5395377237948352643L);
                        var4 = -930453218 * -1586466103 + -1449341202 ^ var3 ^ -445903910 ^ -445903910;
                        var5 += 4;
                    } else {
                        try {
                            var5 -= 5;
                            var4 = -930453219 * -1586466103 + -1449341202 ^ var3;
                        } catch (UnsupportedOperationException var11) {
                            var4 = Integer.reverse(Integer.reverse(-930453219 * -1586466103 + -1449341202 ^ var3));
                        }
                    }
                    break;
                case -930453216:
                    return var2;
                case -930453215:
                    int var44 = Integer.rotateLeft(1642131588 ^ var3, 15) - -560283849;
                    var44 = (int)(6250969256697331211L ^ var3 ^ 3721717229439484078L);
                    var4 = (-930453217 * -1586466103 + -1449341202 ^ var3) + -1949178803 - -1949178803;
                    var5++;
                    break;
                case -930453214:
                    int var41 = (Integer.rotateLeft(-670234156 ^ var3, 14) - 770822119) * -670234155;
                    var4 = 1954882954 * -1586466103 + -1449341202 ^ var3;
                    var41 = Integer.rotateRight(2080278019 ^ var3, 18) + 137353624;
                    var4 = (int)(1793613374 * -1586466103 + -1449341202 ^ var3 ^ 2094537207529569153L ^ 2094537207529569153L);
                    var41 = Integer.rotateRight(-1263978357 ^ var3, 9) + -455378928;
                    var4 = -930453217 * -1586466103 + -1449341202 ^ var3 ^ -1883752615 ^ -1883752615;
                    break;
                case -930453213:
                    int var37 = (Integer.rotateLeft(35059641 ^ var3, 3) + 1160093346) * 35059641;
                    var37 = (int)(-4565425698108019889L ^ var3 ^ 5654413480623090841L);
                    var4 = (int)(-1300106525 * -1586466103 + -1449341202 ^ var3 ^ -3463715629016611853L ^ -3463715629016611853L);
                    var37 = (Integer.rotateLeft(-621430668 ^ var3, 14) - -2011237049) * -621430667;
                    var37 = (int)(-4452951211432048097L ^ var3 ^ 2134244801868474806L);
                    var4 = -930453217 * -1586466103 + -1449341202 ^ var3;
                    break;
                case -930453212:
                    int var34 = Integer.rotateRight(1487831910 ^ var3, 14) - -1048606571;
                    var34 = (int)(7535578447933902978L ^ var3 ^ 8946507118490647798L);
                    var4 = -179332152 * -1586466103 + -1449341202 ^ var3 ^ -1190482583 ^ -1190482583;
                    var34 = (int)(8980196725897386810L ^ var3 ^ -2315020867696634735L);
                    var4 = (int)(-930453217 * -1586466103 + -1449341202 ^ var3 ^ -8012884224910288274L ^ -8012884224910288274L);
                    var5 -= 4;
                    break;
                case -930453211:
                    int var30 = (Integer.rotateRight(-523242282 ^ var3, 15) - 1032602917) * -523242281;
                    var4 = 763617652 * -1586466103 + -1449341202 ^ var3 ^ -498250534 ^ -498250534;
                    var30 = Integer.rotateLeft(-72173887 ^ var3, 18) + 2130821274;
                    var30 = (int)(4107310331440982863L ^ var3 ^ -3708570144680058927L);
                    var30 = (int)(-3435663806176033784L ^ var3 ^ -2413490832784618123L);
                    var4 = -930453217 * -1586466103 + -1449341202 ^ var3;
                    break;
                case -930453210:
                    int var28 = (Integer.rotateRight(-1519631982 ^ var3, 7) + 209293289) * -1519631981;
                    var4 = (-986963883 * -1586466103 + -1449341202 ^ var3) + -2004561937 - -2004561937;
                    var28 = Integer.rotateRight(-587933649 ^ var3, 14) - -972829460;

                    try {
                        var5 += 4;
                        if ((-3703279664368082529L ^ var3 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var4 = (-930453217 * -1586466103 + -1449341202 ^ var3) + -757352589 - -757352589;
                    } catch (IllegalArgumentException var10) {
                        var4 = -930453217 * -1586466103 + -1449341202 ^ var3 ^ -1248608414 ^ -1248608414;
                    }

                    var5--;
                    break;
                case -930453209:
                    int var26 = Integer.rotateRight(226927394 ^ var3, 4) + -1481940903;
                    var4 = Integer.reverse(Integer.reverse(667704035 * -1586466103 + -1449341202 ^ var3));
                    var26 = (Integer.rotateRight(1872324090 ^ var3, 16) + -2014250879) * 1872324091;

                    try {
                        if ((8180955695789489979L ^ var3 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var4 = -930453217 * -1586466103 + -1449341202 ^ var3 ^ -640911264 ^ -640911264;
                    } catch (IllegalArgumentException var9) {
                        var4 = -930453217 * -1586466103 + -1449341202 ^ var3;
                    }
                    break;
                case -930453208:
                    int var25 = Integer.rotateRight(1311456559 ^ var3, 12) - 2073692140;

                    try {
                        var5 += 4;
                        if ((-1691074059020628383L ^ var3 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var4 = Integer.reverse(Integer.reverse(-930453217 * -1586466103 + -1449341202 ^ var3));
                    } catch (NoSuchElementException var8) {
                        var4 = -930453217 * -1586466103 + -1449341202 ^ var3 ^ -1934294743 ^ -1934294743;
                    }

                    var5 -= 3;
                    break;
                case -930453207:
                    int var24 = (Integer.rotateRight(8141151 ^ var3, 3) - 325620156) * 8141151;

                    try {
                        var5 -= 2;
                        if ((2193004287716549021L ^ var3 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var4 = (int)(-930453217 * -1586466103 + -1449341202 ^ var3 ^ 1446396551689488879L ^ 1446396551689488879L);
                    } catch (IllegalArgumentException var7) {
                        var4 = (-930453217 * -1586466103 + -1449341202 ^ var3) + -941927971 - -941927971;
                    }
                    break;
                case -930453206:
                    int var22 = (Integer.rotateLeft(-134856107 ^ var3, 17) - 187672454) * -134856107;
                    var22 = (int)(3838452714515524431L ^ var3 ^ 2711311124136576856L);

                    try {
                        if ((9107391797422109759L ^ var3 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var4 = Integer.reverse(Integer.reverse(-930453217 * -1586466103 + -1449341202 ^ var3));
                    } catch (IllegalArgumentException var6) {
                        var4 = (int)(-930453217 * -1586466103 + -1449341202 ^ var3 ^ -5179489448581260208L ^ -5179489448581260208L);
                    }

                    var5--;
                    break;
                default:
                    int var10000 = (Integer.rotateRight(2120903002 ^ var3, 18) + 1396728097) * 2120903003;
                    var4 = Integer.reverse(Integer.reverse(-930453217 * -1586466103 + -1449341202 ^ var3));
            }
        }
    }

    private static String id_5843(String var0, int var1, int var2, int var3) {
        try {
            int var6 = -1076237804;
            var6 = Integer.rotateLeft(var6 * -1038738937, 14) ^ -1846815043;
            var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
            var6 = Integer.rotateRight(var2 ^ var6, 26);
            int var7 = var6 ^ 172739945;
            if ((var7 ^ var6) != 172739945) {
                int var10000 = (-1248712835 ^ var6) + -689882747;
            }

            if ((441 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ 466765732) + id_10894 ^ Integer.reverse(var2 + var5 * 1527307497), 18) - id_10895);
        }

        return new String(var4);
    }

    private static void id_9185(class_6367 var0, boolean var1) {
        int var2 = 1040581205;
        var2 = Integer.rotateLeft(var2 * -1917530159, 12) ^ -1637023776;
        var2 = Integer.rotateLeft((var1 ? 1 : 0) ^ var2, 13);
        int var3 = var2 ^ 1571155809;
        if ((var3 ^ var2) != 1571155809) {
            int var10000 = (1671687476 ^ var2) - -732726824;
        }

        var0.method_1235((boolean)var1);
    }

    private static void id_10912(class_6367 var0, class_276 var1) {
        int var2 = 1068030558;
        var2 = Integer.rotateLeft(var2 * 858854479, 15) ^ 571815573;
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 6);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -122003417;
        if ((var3 ^ var2) != -122003417) {
            int var10000 = (-955073927 ^ var2) - -1842530966;
        }

        var0.method_29329(var1);
    }

    private static boolean id_4551() {
        int var0 = 724327806;
        var0 = Integer.rotateLeft(var0 * 616843673, 22) ^ -365272910;
        int var1 = var0 ^ -189605507;
        if ((var1 ^ var0) != -189605507) {
            int var10000 = (-543259645 ^ var0) + 1334288877;
        }

        return Cls_834.id_0025();
    }

    private static boolean id_10925() {
        int var0 = -1522651556;
        var0 = Integer.rotateLeft(var0 * -1718686719, 12) ^ -1988501160;
        int var1 = var0 ^ -125399256;
        if ((var1 ^ var0) != -125399256) {
            int var10000 = (1572381044 ^ var0) - 529511763;
        }

        return Cls_834.id_0021();
    }

    private static class_6367 id_5816(ViewModelModule var0, class_6367 var1, int var2, int var3, boolean var4) {
        int var5 = -867215733;
        var5 = Integer.rotateLeft(var5 * 280872657, 11) ^ 549102860;
        var5 = var3 ^ var5;
        int var6 = var5 ^ -1995505696;
        if ((var6 ^ var5) != -1995505696) {
            int var10000 = (1161931115 ^ var5) - 1229979549;
        }

        return var0.id_5791(var1, var2, var3, var4);
    }

    private static void id_2524(class_276 var0, int var1, int var2) {
        int var3 = id_1772.id_9409(-590664472);
        var3 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var3;
        int var4 = var3 ^ 1163745823;
        if ((var4 ^ var3) != 1163745823) {
            int var10000 = (Integer.rotateRight(-1718192393 ^ var3, 6) - -1651112156) * -1718192393;
        }

        var0.method_1237(var1, var2);
    }

    private static void id_10918(ViewModelModule var0, class_6367 var1) {
        int var2 = 1535027908;
        var2 = Integer.rotateLeft(var2 * -602920273, 27) ^ 813435973;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -1420005843;
        if ((var3 ^ var2) != -1420005843) {
            int var10000 = (-266156823 ^ var2) + 1951733278;
        }

        var0.id_10059(var1);
    }

    private static void id_2027(int var0, int var1, int var2) {
        int var3 = -491941752;
        var3 = Integer.rotateLeft(var3 * -2033639989, 11) ^ -594260795;
        var3 = var2 ^ var3;
        int var4 = var3 ^ -635962956;
        if ((var4 ^ var3) != -635962956) {
            int var10000 = (951740732 ^ var3) - 70661336;
        }

        GlStateManager._texParameter(var0, var1, var2);
    }

    private static boolean id_10898(ViewModelModule var0) {
        int var1 = 1362466896;
        var1 = Integer.rotateLeft(var1 * 1937862441, 3) ^ 1856678258;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 3);
        int var2 = var1 ^ -103180145;
        if ((var2 ^ var1) != -103180145) {
            int var10000 = (-1460928289 ^ var1) - 1738688347;
        }

        return var0.id_0007();
    }

    private static void id_10914(Cls_366 var0, float var1) {
        int var2 = id_1772.id_9409(548438180);
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ -1578213751;
        if ((var3 ^ var2) != -1578213751) {
            int var10000 = Integer.rotateLeft(-2124489171 ^ var2, 3) - -1361410386;
            var10000 = (int)(4894410109734939471L ^ var2 ^ 2112332373696260617L);
        }

        var0.id_2628(var1);
    }

    private static void id_10915() {
        int var0 = -1042370516;
        var0 = Integer.rotateLeft(var0 * 1895692295, 5) ^ -219110349;
        int var1 = var0 ^ -108050200;
        if ((var1 ^ var0) != -108050200) {
            int var10000 = (944896196 ^ var0) + -1637474116;
        }

        Cls_834.id_0022();
    }

    private static void id_10916(int var0) {
        int var1 = -948284079;
        var1 = Integer.rotateLeft(var1 * 1265165337, 15) ^ 2080009766;
        int var2 = var1 ^ 1069012796;
        if ((var2 ^ var1) != 1069012796) {
            int var10000 = (-120749459 ^ var1) - 209171781;
        }

        GlStateManager._bindTexture(var0);
    }

    private static void id_10924() {
        int var0 = 967178404;
        var0 = Integer.rotateLeft(var0 * -1150657399, 16) ^ 193480558;
        int var1 = var0 ^ 991664508;
        if ((var1 ^ var0) != 991664508) {
            int var10000 = (46031320 ^ var0) - 359948569;
        }

        Cls_834.id_0022();
    }

    private static String[] z52kahhge(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static void id_1751(class_284 var0, float var1) {
        int var2 = id_1772.id_9409(-1935287545);
        var2 = Integer.rotateLeft(Float.floatToIntBits(var1) ^ var2, 27);
        int var3 = var2 ^ 1306606953;
        if ((var3 ^ var2) != 1306606953) {
            int var10000 = Integer.rotateRight(-1052449170 ^ var2, 11) - 1807058573;
        }

        var0.method_1251(var1);
    }

    private static void id_10026(int var0) {
        int var1 = -485400034;
        var1 = Integer.rotateLeft(var1 * 672493233, 9) ^ -1567329870;
        var1 = var0 ^ var1;
        int var2 = var1 ^ 1659022032;
        if ((var2 ^ var1) != 1659022032) {
            int var10000 = (-2114729778 ^ var1) - 859868495;
        }

        GlStateManager._bindTexture(var0);
    }

    private static void id_2991() {
        int var0 = -2111367628;
        var0 = Integer.rotateLeft(var0 * 1527845827, 11) ^ 1098223163;
        int var1 = var0 ^ -1766182968;
        if ((var1 ^ var0) != -1766182968) {
            int var10000 = (345848316 ^ var0) - 1341362011;
        }

        Cls_834.id_0022();
    }

    private static String[] id_10900(String var0) {
        int var5 = 1004701642;
        var5 = Integer.rotateLeft(var5 * -1969195985, 18) ^ 289646998;
        int var6 = var5 ^ 609399161;
        if ((var6 ^ var5) != 609399161) {
            int var10000 = (531642035 ^ var5) - 1755399450;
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

    private static boolean id_10911(ViewModelModule var0) {
        int var1 = 1986857259;
        var1 = Integer.rotateLeft(var1 * 1322062583, 4) ^ 1538511342;
        int var2 = var1 ^ 1185548917;
        if ((var2 ^ var1) != 1185548917) {
            int var10000 = (818348894 ^ var1) - -292773092;
        }

        return var0.Cls_445();
    }

    private static void id_4101() {
        int var0 = id_1772.id_9409(-856233871);
        int var1 = var0 ^ 1648080014;
        if ((var1 ^ var0) != 1648080014) {
            int var10000 = (Integer.rotateRight(-1362273025 ^ var0, 8) - 792453660) * -1362273025;
        }

        Cls_834.id_0022();
    }

    private static void id_10913(Cls_366 var0, float var1) {
        int var2 = -52361000;
        var2 = Integer.rotateLeft(var2 * 1279097237, 19) ^ 2079265313;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = Integer.rotateLeft(Float.floatToIntBits(var1) ^ var2, 12);
        int var3 = var2 ^ 1239938677;
        if ((var3 ^ var2) != 1239938677) {
            int var10000 = (-1257832787 ^ var2) - -577450043;
        }

        var0.id_2628(var1);
    }

    private static void id_10920(ViewModelModule var0, class_6367 var1) {
        int var2 = id_1772.id_9409(1406344793);
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 2);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -1001630831;
        if ((var3 ^ var2) != -1001630831) {
            int var10000 = Integer.rotateLeft(-1751167544 ^ var2, 5) + 1621625459;
        }

        var0.id_10921(var1);
    }

    private static boolean id_10919() {
        int var0 = 346452837;
        var0 = Integer.rotateLeft(var0 * 1806429491, 12) ^ 877240202;
        int var1 = var0 ^ -292671842;
        if ((var1 ^ var0) != -292671842) {
            int var10000 = (-98017797 ^ var0) - -956521111;
        }

        return Cls_834.id_0021();
    }

    private static Cls_366 Cls_458(Cls_366 var0, float var1) {
        int var2 = 2015534839;
        var2 = Integer.rotateLeft(var2 * -254148639, 28) ^ -1475111349;
        var2 = Float.floatToIntBits(var1) ^ var2;
        int var3 = var2 ^ 928970591;
        if ((var3 ^ var2) != 928970591) {
            int var10000 = (1333553576 ^ var2) + -1890642402;
        }

        return var0.id_0155(var1);
    }

    private static void id_8113(ViewModelModule var0, int var1, int var2) {
        int var3 = 1715558202;
        var3 = Integer.rotateLeft(var3 * -1762472209, 5) ^ -1713963007;
        var3 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var3;
        int var4 = var3 ^ 1940397279;
        if ((var4 ^ var3) != 1940397279) {
            int var10000 = (367610853 ^ var3) - -519168597;
        }

        var0.id_10907(var1, var2);
    }

    private static int id_10917(int var0, int var1) {
        int var2 = -940519303;
        var2 = Integer.rotateLeft(var2 * -1366253989, 5) ^ -1201553703;
        var2 = var0 ^ var2;
        var2 = var1 ^ var2;
        int var3 = var2 ^ -1189891299;
        if ((var3 ^ var2) != -1189891299) {
            int var10000 = (2128831332 ^ var2) + -970871995;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static Cls_366 id_10923(Cls_366 var0, float var1) {
        int var2 = -628271844;
        var2 = Integer.rotateLeft(var2 * -316091477, 4) ^ -1966887376;
        var2 = Float.floatToIntBits(var1) ^ var2;
        int var3 = var2 ^ 1499784223;
        if ((var3 ^ var2) != 1499784223) {
            int var10000 = (-2081836797 ^ var2) - -230965671;
        }

        return var0.id_0154(var1);
    }

    private static void id_10922() {
        int var0 = -12204520;
        var0 = Integer.rotateLeft(var0 * 277093001, 7) ^ 1744797036;
        int var1 = var0 ^ -598214928;
        if ((var1 ^ var0) != -598214928) {
            int var10000 = (588394728 ^ var0) - 1853796716;
        }

        Cls_834.id_0022();
    }
}
