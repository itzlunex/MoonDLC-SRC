package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import net.minecraft.class_2338;
import net.minecraft.class_2561;
import net.minecraft.class_2596;
import net.minecraft.class_2824;
import net.minecraft.class_2828;
import net.minecraft.class_2846;
import net.minecraft.class_2848;
import net.minecraft.class_2868;
import net.minecraft.class_2879;
import net.minecraft.class_2885;
import net.minecraft.class_2886;
import net.minecraft.class_3532;
import net.minecraft.class_3965;
import net.minecraft.class_2828.class_2829;
import net.minecraft.class_2828.class_2830;
import net.minecraft.class_2828.class_2831;

@ModuleInfo(name = "Packet Logger", category = ModuleCategory.Cls_213, desc = "Logs outgoing packets to chat/console for debugging")
public class PacketLoggerModule extends ModuleBase {
    private long id_8367 = 0L;
    private int id_8368 = 0;
    private final Cls_255<Cls_729> id_8369 = this::id_8370;
    private static final int Cls_049 = 2048053497;
    private static final int id_3739 = -1591532940;
    private static final int id_8371 = 521283124;
    private static final int id_8372 = -2000658678;
    private static final int e4ngpf5lv = -1458085971;
    private static final int zjdyh428d = 610238509;



    @Override
    public void nt() {
        int var1 = -1430350433;
        var1 = Integer.rotateLeft(var1 * 2074584331, 11) ^ -1595716609;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 12);
        int var2 = var1 ^ 1947835616;
        if ((var2 ^ var1) != 1947835616) {
            int var10000 = (-559478401 ^ var1) + -127795844;
        }

        id_8373(
            this,
            "Packet Logger Enable"
                .concat(id_8039("íš„è”ˆç…Œâ·¾é¦–ç‘˜â€¢é³¥ä¢¼â¿é¿ä¼¦ã®™éž¢äˆ˜ã¸Ž\ueae5äš¨ã•º\ue132å·ªà§—\ue5c4", -134168920 - -384094503, -1277350380 - 1071884393, id_8374(718701040) ^ 1066981735))
        );
        this.id_8368 = 0;
        this.id_8367 = System.currentTimeMillis();
    }

    private static String[] id_3443(String var0) {
        int var1 = -1562940279;
        var1 = Integer.rotateLeft(var1 * 627600735, 21) ^ -63353162;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 2005397563;
        if ((var2 ^ var1) != 2005397563) {
            int var10000 = (-716137294 ^ var1) - 1935745184;
        }

        return var0.split("\u0006\u0010", -1);
    }

    private static String[] nh397gtmjde6xe(String var0) {
        return var0.split("\u0004\u001f", -1);
    }

    private static CallSite r6yi99llndog(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ e4ngpf5lv ^ var1.hashCode()) + var5 + zjdyh428d + var8 ^ e4ngpf5lv, 14) + zjdyh428d
                );
            }

            String[] var9 = nh397gtmjde6xe(new String(var7));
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

    private static String id_8039(String var0, int var1, int var2, int var3) {
        int var6 = id_1821.id_8375(980365405);
        var6 = var2 ^ var6;
        var6 = Integer.rotateLeft(var3 ^ var6, 27);
        int var7 = var6 ^ 841731709;
        if ((var7 ^ var6) != 841731709) {
            int var10000 = Integer.rotateLeft(138739232 ^ var6, 4) + 79193371;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ -286448997 ^ var2 ^ var5 * 640279335 ^ Cls_049, 25) ^ id_3739);
        }

        return new String(var4);
    }

    private void id_8370(Cls_729 var1) {
        int var21 = id_1821.id_8375(-560300309);
        var21 = System.identityHashCode(this) ^ var21;
        int var22 = var21 ^ 91094722;
        if ((var22 ^ var21) != 91094722) {
            int var10000 = Integer.rotateLeft(-604536791 ^ var21, 14) + -1487526862;
            var10000 = (int)(1820912288443722575L ^ var21 ^ -6820557487193088165L);
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        class_2596 var2 = var1.id_2280();
        long var3 = System.currentTimeMillis();
        if (var3 - this.id_8367 > (859222293523975819L ^ 859222293523975843L)) {
            this.id_8368++;
        }

        this.id_8367 = var3;
        String var5 = null;
        if (var2 instanceof class_2828 var6) {
            String var13 = "Move";
            if (var2 instanceof class_2830) {
                var13 = "Move.Full";
            } else if (var2 instanceof class_2831) {
                var13 = "Move.Look";
            } else if (var2 instanceof class_2829) {
                var13 = "Move.Pos";
            }

            boolean var14 = var6.method_36171();
            boolean var15 = var6.method_36172();
            StringBuilder var16 = new StringBuilder(String.format("[Tick %d".concat("] %s -> "), this.id_8368, var13));
            if (var14) {
                var16.append(String.format("Pos(%.4f, %.4f, %.4f) ", var6.method_12269(0.0), var6.method_12268(0.0), var6.method_12274(0.0)));
            }

            if (var15) {
                float var17 = var6.method_12271(0.0F);
                float var18 = var6.method_12270(0.0F);
                float var19 = class_3532.method_15393(var17 - mc.field_1724.field_5982);
                float var20 = var18 - mc.field_1724.field_6004;
                var16.append(String.format("Rot(Y:%.4f, P:%".concat(".4f) Delta(d").concat("Y:%.4f, dP:%.4f) "), var17, var18, var19, var20));
            }

            var16.append(String.format("Ground: %b", var6.method_12273()));
            var5 = var16.toString();
        } else if (var2 instanceof class_2824) {
            var5 = String.format("[Tick %d] INTERACT_ENTITY", this.id_8368);
        } else if (var2 instanceof class_2885 var7) {
            class_3965 var23 = var7.method_12543();
            class_2338 var24 = var23.method_17777();
            String var27 = "[Tick %d] INTERACT_BLOCK -> Pos".concat("(%d, %d, %d) Face(%s) Hand(%s)");
            Object[] var10001 = new Object[-545039667 ^ -545039669];
            var10001[0] = this.id_8368;
            var10001[1] = var24.method_10263();
            var10001[2] = var24.method_10264();
            var10001[3] = var24.method_10260();
            var10001[4] = var23.method_17780().name();
            var10001[5] = var7.method_12546().name();
            var5 = String.format(var27, var10001);
        } else if (var2 instanceof class_2848 var8) {
            var5 = String.format("[Tick %d] COMMAND -> %s", this.id_8368, var8.method_12365().name());
        } else if (var2 instanceof class_2879 var9) {
            var5 = String.format("[Tick %d] SWIN".concat("G -> Hand(%s)"), this.id_8368, var9.method_12512().name());
        } else if (var2 instanceof class_2846 var10) {
            var5 = String.format(
                "[Tick %d] A".concat("CTION -> %s on Po").concat("s(%d, %d, %d)"),
                this.id_8368,
                var10.method_12363().name(),
                var10.method_12362().method_10263(),
                var10.method_12362().method_10264(),
                var10.method_12362().method_10260()
            );
        } else if (var2 instanceof class_2886 var11) {
            var5 = String.format("[Tick %d] INTERACT_ITEM -> Hand(%s)", this.id_8368, var11.method_12551().name());
        } else if (var2 instanceof class_2868 var12) {
            var5 = String.format("[Tick %d] HELD_ITEM_CHANGE -> Slot %d", this.id_8368, var12.method_12442());
        }

        if (var5 != null) {
            System.out.println(var5);
            this.id_8376(var5);
        }
    }

    private static CallSite id_8377(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1715394524;
            var15 = Integer.rotateLeft(var15 * -588923189, 9) ^ 1540827351;
            var15 = Integer.rotateRight((var3 != null ? System.identityHashCode(var3) : 0) ^ var15, 15);
            var15 = Integer.rotateLeft(var4 ^ var15, 21);
            int var16 = var15 ^ -588162179;
            if ((var16 ^ var15) != -588162179) {
                int var10000 = (1160803161 ^ var15) - -1661790740;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_8371 ^ var1.hashCode() ^ var5 + id_8372 + var8 * 2008252289) + id_8371) ^ id_8372);
            }

            String[] var9 = id_3443(new String(var7));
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

    private void id_8376(String var1) {
        int var4 = 0;
        int var2 = 156712209;
        var2 = Integer.rotateLeft(var2 * -1944128957, 14) ^ -170417799;
        int var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -2053261235, 15)));

        while (true) {
            var4 = Integer.rotateRight(var3, 15) ^ var2;
            switch (var4 & 7) {
                case 1:
                    if (var4 == 316326905) {
                        int var70 = (Integer.rotateRight(1613764851 ^ var2, 15) + -1439652696) * 1613764851;
                        var3 = (int)(Integer.rotateLeft(var2 ^ 946964315, 15) ^ 3804902656875599138L ^ 3804902656875599138L);
                        var70 = (Integer.rotateLeft(-1807632071 ^ var2, 5) + -128774878) * -1807632071;
                        var70 = (int)(6265376813218065231L ^ var2 ^ -3208670586041991113L);
                        var3 = Integer.rotateLeft(var2 ^ -2053261235, 15) ^ 676654673 ^ 676654673;
                        var4 += 4;
                        continue;
                    }

                    if (var4 == 1952952881) {
                        int var68 = Integer.rotateRight(425971211 ^ var2, 6) + 393450128;
                        mc.field_1724.method_7353(class_2561.method_30163("Â§8[Â§bLoggerÂ§8] Â§f" + var1), false);
                        var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ 1153424061, 15)));
                        var68 = (Integer.rotateRight(-1565083721 ^ var2, 7) - -1199710620) * -1565083721;
                        var3 = Integer.rotateLeft(var2 ^ 1691819146, 15) + 442426735 - 442426735;
                        var4--;
                        continue;
                    }

                    int var65 = (Integer.rotateLeft(1003400913 ^ var2, 10) + 1113901706) * 1003400913;
                    var65 = (int)(-469499246872827057L ^ var2 ^ -240798431604875479L);
                    break;
                case 2:
                    if (var4 == 1691819146) {
                        int var64 = (Integer.rotateRight(-116159598 ^ var2, 18) + 767264233) * -116159597;
                        return;
                    }
                    break;
                case 3:
                    if (var4 == -1802419981) {
                        int var62 = (Integer.rotateLeft(226886908 ^ var2, 4) - -1483195969) * 226886909;
                        var3 = Integer.rotateLeft(var2 ^ 613410737, 15);
                        var62 = Integer.rotateRight(1630297538 ^ var2, 15) + -927139399;

                        try {
                            var4 += 3;
                            if ((4951820145478767869L ^ var2 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var3 = Integer.rotateLeft(var2 ^ -2053261235, 15);
                        } catch (UnsupportedOperationException var9) {
                            var3 = (int)(Integer.rotateLeft(var2 ^ -2053261235, 15) ^ 3427528410327330573L ^ 3427528410327330573L);
                        }
                        continue;
                    }

                    if (var4 == 1956577043) {
                        int var56 = (Integer.rotateLeft(2067504089 ^ var2, 18) + -258638206) * 2067504089;
                        var56 = (int)(-5077467850846442673L ^ var2 ^ -7586169423846121789L);
                        var3 = Integer.rotateLeft(var2 ^ 1934586011, 15);
                        var56 = (Integer.rotateLeft(1507605489 ^ var2, 14) + -435625622) * 1507605489;
                        var56 = (int)(-7246690046318417073L ^ var2 ^ -2960972606536639732L);
                        var56 = (int)(-796460457239442203L ^ var2 ^ 3724192676181722165L);
                        var3 = Integer.rotateLeft(var2 ^ 2112979312, 15) + 1129954874 - 1129954874;
                        var56 = (int)(-3626150691748511852L ^ var2 ^ 6566288002401580683L);
                        var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -2053261235, 15)));
                        continue;
                    }

                    int var53 = (Integer.rotateLeft(-1516373576 ^ var2, 7) + 310303875) * -1516373575;
                    if (var4 == 66314563) {
                        var53 = Integer.rotateRight(-1354774270 ^ var2, 8) + 1024915065;
                        var3 = Integer.rotateLeft(var2 ^ 1285444824, 15) ^ 74679273 ^ 74679273;
                        var53 = (Integer.rotateRight(-1527151182 ^ var2, 7) + -23801911) * -1527151181;

                        try {
                            var4 += 2;
                            var3 = (int)(Integer.rotateLeft(var2 ^ -2053261235, 15) ^ 4192111141105435378L ^ 4192111141105435378L);
                        } catch (IllegalArgumentException var7) {
                            var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -2053261235, 15)));
                        }

                        var4 -= 3;
                        continue;
                    }
                    break;
                case 4:
                    if (var4 == -1192097068) {
                        int var48 = Integer.rotateRight(-797628829 ^ var2, 13) + 1116554552;
                        var3 = (int)(Integer.rotateLeft(var2 ^ -778162741, 15) ^ -1545216546191876349L ^ -1545216546191876349L);
                        var48 = (Integer.rotateLeft(798380561 ^ var2, 8) + -946761910) * 798380561;
                        var48 = (int)(-1358683920982021297L ^ var2 ^ 371691117717518232L);
                        var48 = (int)(5533987621863915839L ^ var2 ^ -6510167095012412344L);
                        var3 = (int)(Integer.rotateLeft(var2 ^ 1790215053, 15) ^ -8302651600443343037L ^ -8302651600443343037L);
                        var48 = (int)(-746901213592593177L ^ var2 ^ 1147203705962514069L);
                        var3 = Integer.rotateLeft(var2 ^ -2053261235, 15) + 1588278627 - 1588278627;
                        var4 += 4;
                        continue;
                    }
                    break;
                case 5:
                    if (var4 == -2053261235) {
                        int var46 = (Integer.rotateLeft(1564476756 ^ var2, 14) - 1327383655) * 1564476757;
                        if (mc.field_1724 != null) {
                            var3 = Integer.rotateLeft(var2 ^ 1952952881, 15);
                            var46 = Integer.rotateRight(-909079453 ^ var2, 12) + 1956552504;
                            var4 += 2;
                        } else {
                            var3 = Integer.rotateLeft(var2 ^ 1691819146, 15) + 279838963 - 279838963;
                        }
                        continue;
                    }

                    if (var4 == 1304478789) {
                        int var44 = (Integer.rotateLeft(-1774580720 ^ var2, 5) + 895817003) * -1774580719;
                        var3 = (int)(Integer.rotateLeft(var2 ^ 1549735205, 15) ^ -1449154817929878169L ^ -1449154817929878169L);
                        var44 = (Integer.rotateRight(951898482 ^ var2, 10) + -482673655) * 951898483;

                        try {
                            var3 = (int)(Integer.rotateLeft(var2 ^ -2053261235, 15) ^ 3139532489840785054L ^ 3139532489840785054L);
                        } catch (ArithmeticException var8) {
                            var3 = Integer.rotateLeft(var2 ^ -2053261235, 15) + -2053934465 - -2053934465;
                        }

                        var4 -= 5;
                        continue;
                    }

                    int var42 = (Integer.rotateLeft(-732944687 ^ var2, 13) + -1173204342) * -732944687;
                    var42 = (int)(1649030961432947535L ^ var2 ^ -1393719936211648492L);
                    break;
                case 6:
                    if (var4 == -409419234) {
                        int var40 = (Integer.rotateLeft(-458700004 ^ var2, 15) - -1261553761) * -458700003;
                        var3 = (int)(Integer.rotateLeft(var2 ^ -824960444, 15) ^ 1400744293691253043L ^ 1400744293691253043L);
                        var40 = Integer.rotateRight(-560402710 ^ var2, 14) + -119370351;
                        var3 = Integer.rotateLeft(var2 ^ -2053261235, 15) ^ -1700401905 ^ -1700401905;
                        continue;
                    }

                    if (var4 == -1045808538) {
                        int var37 = (Integer.rotateRight(635625054 ^ var2, 7) - -1697215331) * 635625055;
                        var3 = Integer.rotateLeft(var2 ^ 2005048473, 15);
                        var37 = (Integer.rotateLeft(-670637927 ^ var2, 14) + 758305218) * -670637927;
                        var37 = (int)(1924249407743912783L ^ var2 ^ 6933435774796404921L);

                        try {
                            var4 += 4;
                            if ((7977781955431928087L ^ var2 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var3 = Integer.rotateLeft(var2 ^ -2053261235, 15) + 397877397 - 397877397;
                        } catch (NoSuchElementException var5) {
                            var3 = Integer.rotateLeft(var2 ^ -2053261235, 15) ^ 1421238307 ^ 1421238307;
                        }

                        var4 -= 2;
                        continue;
                    }
                    break;
                case 7:
                    if (var4 == -1178798809) {
                        int var35 = (Integer.rotateLeft(-1204819304 ^ var2, 10) + 1378551715) * -1204819303;
                        var35 = (int)(-6598841047648819816L ^ var2 ^ -7530071406401886967L);
                        var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -2053261235, 15)));
                        var4 -= 2;
                        continue;
                    }

                    if (var4 == -1324535441) {
                        int var34 = Integer.rotateRight(2024366254 ^ var2, 18) - -1595911091;

                        try {
                            var4 -= 5;
                            if ((-7375744506181972043L ^ var2 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var3 = Integer.rotateLeft(var2 ^ -2053261235, 15) ^ 1875009614 ^ 1875009614;
                        } catch (UnsupportedOperationException var6) {
                            var3 = Integer.rotateLeft(var2 ^ -2053261235, 15);
                        }

                        var4 -= 5;
                        continue;
                    }

                    int var10000 = (Integer.rotateLeft(1847145265 ^ var2, 16) + 1500172842) * 1847145265;
                    var10000 = (int)(-6004533002634990769L ^ var2 ^ -4077865314124499834L);
            }

            int var67 = Integer.rotateLeft(1709881504 ^ var2, 15) + 1539963547;
            var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -2053261235, 15)));
        }
    }

    private static String id_8378(String var0, int var1, int var2, int var3) {
        int var4 = -1228071742;
        var4 = Integer.rotateLeft(var4 * 930557495, 28) ^ 1448844811;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = Integer.rotateRight(var1 ^ var4, 4);
        int var5 = var4 ^ -911902186;
        if ((var5 ^ var4) != -911902186) {
            int var10000 = (2137548500 ^ var4) + -1540733449;
        }

        return id_8039(var0, var1, var2, var3);
    }

    private static void id_8373(PacketLoggerModule var0, String var1) {
        int var2 = -851083625;
        var2 = Integer.rotateLeft(var2 * -1329639959, 26) ^ 1513033176;
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 17);
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 22);
        int var3 = var2 ^ 1927654796;
        if ((var3 ^ var2) != 1927654796) {
            int var10000 = (-1079979237 ^ var2) + -881201140;
        }

        var0.id_8376(var1);
    }

    private static int id_8374(int var0) {
        int var1 = -1160571437;
        var1 = Integer.rotateLeft(var1 * -132564499, 23) ^ 795268537;
        var1 = Integer.rotateRight(var0 ^ var1, 5);
        int var2 = var1 ^ -548733867;
        if ((var2 ^ var1) != -548733867) {
            int var10000 = (1704585606 ^ var1) + 2067424866;
        }

        return Integer.reverse(var0);
    }
}
