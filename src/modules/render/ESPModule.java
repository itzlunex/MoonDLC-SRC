package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_10142;
import net.minecraft.class_1297;
import net.minecraft.class_1303;
import net.minecraft.class_1309;
import net.minecraft.class_1531;
import net.minecraft.class_1541;
import net.minecraft.class_1542;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_5498;
import net.minecraft.class_293.class_5596;
import org.joml.Vector2f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "ESP", category = ModuleCategory.Cls_213, desc = "Renders players, items, and entities through walls.")
public class ESPModule extends ModuleBase {
    private final Cls_019 id_4555 = new Cls_019(this, "Entities");
    private final Cls_658 id_3399 = new Cls_658(this.id_4555, "Players").id_0577();
    private final Cls_658 id_4556 = new Cls_658(this.id_4555, "Items").id_0577();
    private final Cls_658 Cls_067 = new Cls_658(this.id_4555, "TNT");
    private final Cls_019 id_4557 = new Cls_019(this, "Player Vi".concat("suals"), this::id_4558);
    private final Cls_658 id_1218 = new Cls_658(this.id_4557, "Corner 2D");
    private final Cls_658 id_4559 = new Cls_658(this.id_4557, "Full 2D").id_0577();
    private final Cls_658 id_2471 = new Cls_658(this.id_4557, "3D Box").id_0577();
    private final Cls_658 Cls_374 = new Cls_658(this.id_4557, "Skeleton");
    private final Cls_658 id_4560 = new Cls_658(this.id_4557, "HP Bar").id_0577();
    private final Cls_658 id_4561 = new Cls_658(this.id_4557, "Eye Line").id_0577();
    private final Cls_019 id_4562 = new Cls_019(this, "Labels", this::id_4563);
    private final Cls_658 id_4564 = new Cls_658(this.id_4562, "Item Label").id_0577();
    private final Cls_658 id_4565 = new Cls_658(this.id_4562, "TNT Label").id_0577();
    private final Cls_575 id_4566 = new Cls_575(this, "Color Mode", this::id_2050);
    private final Cls_743 id_4567 = new Cls_743(this.id_4566, "Theme");
    private final Cls_743 Cls_558 = new Cls_743(this.id_4566, "Custom");
    private final Cls_743 id_4568 = new Cls_743(this.id_4566, "Animated");
    private final Cls_208 id_4569 = new Cls_208(this, "Player".concat(" Color"), this::id_4570)
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(873362890 ^ 2003924426),
                Float.intBitsToFloat(697650401 - -424063775),
                Float.intBitsToFloat(Integer.rotateLeft(-545259505 ^ -553304049, 7)),
                Float.intBitsToFloat(1257656809 - 125260265)
            )
        );
    private final Cls_208 id_4571 = new Cls_208(this, "Secondary Color", this::id_4572)
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(Integer.rotateLeft(-201514116 ^ -466803842, 29)),
                Float.intBitsToFloat(Integer.reverse(56558976) ^ 1117059776),
                Float.intBitsToFloat(Integer.reverse(-789214272) ^ 1085189899),
                Float.intBitsToFloat(1383406874 ^ 285875482)
            )
        );
    private final Cls_208 id_4573 = new Cls_208(this, "Friend Color", this::id_4574)
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(Integer.reverse(-629830084) ^ 2128326235),
                Float.intBitsToFloat(Integer.rotateLeft(1009653463 ^ 1009669515, 16)),
                Float.intBitsToFloat(1059821970 + 59926126),
                Float.intBitsToFloat(521926821 ^ 1550121125)
            )
        );
    private final Cls_208 id_4575 = new Cls_208(this, "Item Color", this::id_4576)
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(Integer.reverse(-158247433) ^ -1395291793),
                Float.intBitsToFloat(1219524500 + -87127956),
                Float.intBitsToFloat(1899811852 - 767415308),
                Float.intBitsToFloat(221544460 - -910852084)
            )
        );
    private final Cls_208 id_4577 = new Cls_208(this, "TNT Color", this::id_4578)
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(711025429 + 421371115),
                Float.intBitsToFloat(Integer.rotateLeft(-305485654 ^ -305481702, 18)),
                Float.intBitsToFloat(Integer.reverse(1780541626) ^ 534185046),
                Float.intBitsToFloat(1083299504 - -49097040)
            )
        );
    private final Cls_214 id_4579 = new Cls_214(this, "Backdrop", this::id_1941).id_0305(true);
    private final Cls_366 id_4580 = new Cls_366(this, "2D F".concat("ill Alpha"), this::Cls_108)
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(-363377197 ^ -1453109805))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(976522470 ^ 976530940, 17)));
    private final Cls_366 id_4581 = new Cls_366(this, "2D Line Width", this::id_4582)
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(-2099101833 + -1113735031))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(-1904917990 ^ 401401251, 19)))
        .id_0157(Float.intBitsToFloat(-1939425529 ^ -1280919801));
    private final Cls_366 id_4583 = new Cls_366(this, "3D Fil".concat("l Alpha"), this::id_4584)
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(-484755947 - -1613548011))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(191576575 ^ 1229142527));
    private final Cls_366 id_4585 = new Cls_366(this, "3D Line".concat(" Width"), this::id_4586)
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(-363040724 - -1447268308))
        .id_0156(Float.intBitsToFloat(-553470429 + 1590302378))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(677854179 ^ 140773584, 1)));
    private final Cls_366 id_3682 = new Cls_366(this, "Skeleto".concat("n Width"), this::id_4587)
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(47983695 - -1036243889))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(1648708797 ^ -56415525, 1)))
        .id_0157(Float.intBitsToFloat(Integer.reverse(2043013499) ^ -1633382227));
    private final Cls_366 id_4588 = new Cls_366(this, "HP Bar ".concat("Width"), this::id_4589)
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(900299499 ^ 900298990, 21)))
        .id_0156(Float.intBitsToFloat(447399967 ^ 660997330))
        .id_0157(Float.intBitsToFloat(372414273 ^ 1445662427));
    private final Cls_366 id_4189 = new Cls_366(this, "Animation Speed", this::id_4590)
        .id_0154(2.0F)
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(-1370524173 ^ -1437567501, 4)))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(Integer.reverse(1951468297) ^ -779056594));
    private final Cls_255<Cls_657> id_4394 = this::id_4591;
    private final Cls_255<Cls_021> id_1630 = this::id_4592;
    private static final int id_4593 = -1849859144;
    private static final int id_4594 = 999306144;
    private static final int id_4595 = 1424953590;
    private static final int id_4596 = 1292949059;
    private static final int e3wz4l0 = -376096801;
    private static final int o30p6yoa = -276987222;



    private static double id_4597(class_1297 var0) {
        int var1 = Cls_407.id_4598(425769512);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1949965332;
        if ((var2 ^ var1) != 1949965332) {
            int var10000 = (Integer.rotateLeft(1834657340 ^ var1, 16) - 1113047167) * 1834657341;
        }

        return var0.method_23321();
    }

    private static float id_4599(int var0) {
        int var1 = 688672424;
        var1 = Integer.rotateLeft(var1 * -1426346773, 4) ^ -889429376;
        var1 = var0 ^ var1;
        int var2 = var1 ^ -1710799286;
        if ((var2 ^ var1) != -1710799286) {
            int var10000 = (-1291122462 ^ var1) - -1286866085;
        }

        return Float.intBitsToFloat(var0);
    }

    private void id_4600(class_4587 var1, class_1657 var2, float var3, Cls_349 var4) {
        class_243 var5 = new class_243(
            class_3532.method_16436(var3, var2.field_6014, var2.method_23317()),
            class_3532.method_16436(var3, var2.field_6036, var2.method_23318()),
            class_3532.method_16436(var3, var2.field_5969, var2.method_23321())
        );
        float var6 = this.id_3682.id_0175();
        if (!(var6 <= 0.0F)) {
            float var7 = var2.field_42108.method_48572(var3);
            float var8 = var2.field_42108.method_48570(var3);
            float var9 = class_3532.method_17821(var3, var2.field_6220, var2.field_6283);
            float var10 = (float)Math.toRadians(-var9 + 90.0F);
            boolean var11 = var2.method_5681() || var2.method_6128();
            float var12 = var2.method_5715() ? 0.2F : 0.0F;
            float var13 = var11 ? 0.6F : 0.0F;
            class_243 var14 = var5.method_1031(0.0, 1.62F - var12 - var13, 0.0);
            class_243 var15 = var5.method_1031(0.0, 1.4F - var12 - var13, 0.0);
            class_243 var16 = var5.method_1031(0.0, 0.9F - var12 - var13, 0.0);
            class_243 var17 = var5.method_1031(0.0, 0.6F - var12 - var13, 0.0);
            this.id_4156(var1, var14, var15, var4, var6);
            this.id_4156(var1, var15, var16, var4, var6);
            this.id_4156(var1, var16, var17, var4, var6);
            float var18 = class_3532.method_15362(var7 * 0.6662F) * var8 * 0.5F;
            float var19 = class_3532.method_15362(var7 * 0.6662F + 3.1415927F) * var8 * 0.5F;
            float var20 = class_3532.method_15362(var7 * 0.6662F + 3.1415927F) * var8 * 0.7F;
            float var21 = class_3532.method_15362(var7 * 0.6662F) * var8 * 0.7F;
            class_243 var22 = var15.method_1031(Math.sin(var10) * 0.3, -0.1, Math.cos(var10) * 0.3);
            class_243 var23 = var22.method_1031(
                Math.sin(var10) * 0.05 + Math.sin(var10 + 1.5707963267948966) * var18 * 0.15,
                -0.25 - Math.abs(var18) * 0.1,
                Math.cos(var10) * 0.05 + Math.cos(var10 + 1.5707963267948966) * var18 * 0.15
            );
            class_243 var24 = var23.method_1031(
                Math.sin(var10 + 1.5707963267948966) * var18 * 0.1, -0.25 - Math.abs(var18) * 0.05, Math.cos(var10 + 1.5707963267948966) * var18 * 0.1
            );
            class_243 var25 = var15.method_1031(-Math.sin(var10) * 0.3, -0.1, -Math.cos(var10) * 0.3);
            class_243 var26 = var25.method_1031(
                -Math.sin(var10) * 0.05 + Math.sin(var10 + 1.5707963267948966) * var19 * 0.15,
                -0.25 - Math.abs(var19) * 0.1,
                -Math.cos(var10) * 0.05 + Math.cos(var10 + 1.5707963267948966) * var19 * 0.15
            );
            class_243 var27 = var26.method_1031(
                Math.sin(var10 + 1.5707963267948966) * var19 * 0.1, -0.25 - Math.abs(var19) * 0.05, Math.cos(var10 + 1.5707963267948966) * var19 * 0.1
            );
            class_243 var28 = var17.method_1031(Math.sin(var10) * 0.15, 0.0, Math.cos(var10) * 0.15);
            class_243 var29 = var28.method_1031(
                Math.sin(var10 + 1.5707963267948966) * var20 * 0.1, -0.35 + Math.max(0.0F, var20) * 0.05, Math.cos(var10 + 1.5707963267948966) * var20 * 0.1
            );
            class_243 var30 = var29.method_1031(
                Math.sin(var10 + 1.5707963267948966) * var20 * 0.08, -0.35 - Math.max(0.0F, -var20) * 0.05, Math.cos(var10 + 1.5707963267948966) * var20 * 0.08
            );
            class_243 var31 = var17.method_1031(-Math.sin(var10) * 0.15, 0.0, -Math.cos(var10) * 0.15);
            class_243 var32 = var31.method_1031(
                Math.sin(var10 + 1.5707963267948966) * var21 * 0.1, -0.35 + Math.max(0.0F, var21) * 0.05, Math.cos(var10 + 1.5707963267948966) * var21 * 0.1
            );
            class_243 var33 = var32.method_1031(
                Math.sin(var10 + 1.5707963267948966) * var21 * 0.08, -0.35 - Math.max(0.0F, -var21) * 0.05, Math.cos(var10 + 1.5707963267948966) * var21 * 0.08
            );
            this.id_4156(var1, var22, var23, var4, var6);
            this.id_4156(var1, var23, var24, var4, var6);
            this.id_4156(var1, var25, var26, var4, var6);
            this.id_4156(var1, var26, var27, var4, var6);
            this.id_4156(var1, var28, var29, var4, var6);
            this.id_4156(var1, var29, var30, var4, var6);
            this.id_4156(var1, var31, var32, var4, var6);
            this.id_4156(var1, var32, var33, var4, var6);
            this.id_4156(var1, var22, var25, var4, var6);
            this.id_4156(var1, var28, var31, var4, var6);
        }
    }

    private boolean id_4572() {
        try {
            int var1 = -754989956;
            var1 = Integer.rotateLeft(var1 * 970667339, 19) ^ -42118755;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ 348785170;
            if ((var2 ^ var1) != 348785170) {
                int var10000 = (-969552274 ^ var1) - 976192298;
            }

            if ((853 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        return !this.id_3399.id_0525() || !this.id_4568.id_0328();
    }

    private boolean id_1941() {
        int var1 = -1140888119;
        var1 = Integer.rotateLeft(var1 * -1400198203, 18) ^ -678029849;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1951401895;
        if ((var2 ^ var1) != 1951401895) {
            int var10000 = (-810587538 ^ var1) + -1900133491;
        }

        return !this.id_1657();
    }

    private String id_4456(class_1542 var1) {
        int var3 = -1460312701;
        var3 = Integer.rotateLeft(var3 * -332381033, 16) ^ -1806566626;
        var3 = Integer.rotateLeft(System.identityHashCode(this) ^ var3, 17);
        var3 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var3;
        int var4 = var3 ^ 1983429449;
        if ((var4 ^ var3) != 1983429449) {
            int var10000 = (-556933430 ^ var3) + -765314060;
        }

        String var2 = id_4601(var1).method_7964().getString();
        if (id_4602(var1.method_6983()) > 1) {
            var2 = var2 + " x" + id_4603(var1).method_7947();
        }

        return var2;
    }

    private static CallSite yd9aeshs23esks(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ e3wz4l0 ^ var1.hashCode()) + var5 + o30p6yoa + var8 ^ e3wz4l0, 20) + o30p6yoa);
            }

            String[] var9 = du18pmuh(new String(var7));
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
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private boolean id_4558() {
        int var1 = Cls_407.id_4598(-219468312);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 562379834;
        if ((var2 ^ var1) != 562379834) {
            int var10000 = (Integer.rotateRight(-747761198 ^ var1, 13) + -1632516183) * -747761197;
        }

        return !this.id_3399.id_0525();
    }

    private static CallSite id_4604(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1821744388;
            var15 = Integer.rotateLeft(var15 * -1149801265, 4) ^ -510320147;
            var15 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 20);
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            int var16 = var15 ^ 1122784902;
            if ((var16 ^ var15) != 1122784902) {
                int var10000 = (779733890 ^ var15) + -1402299132;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_4595 ^ var1.hashCode() ^ var5 + id_4596 + var8 * -676541901) + id_4595) ^ id_4596);
            }

            String[] var9 = Cls_088(new String(var7));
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

    private boolean id_4576() {
        int var1 = Cls_407.id_4598(-582187911);
        int var2 = var1 ^ -138368360;
        if ((var2 ^ var1) != -138368360) {
            int var10000 = Integer.rotateLeft(713830113 ^ var1, 8) + 727141498;
            var10000 = (int)(-1711789125304784049L ^ var1 ^ -231791232350126676L);
        }

        int var4 = !this.id_4556.id_0525() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var4 ^= 40463;
        }

        return var4 != 0;
    }

    private boolean id_4563() {
        int var1 = 170675114;
        var1 = Integer.rotateLeft(var1 * -86506377, 13) ^ 1840877837;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 8);
        int var2 = var1 ^ 299164444;
        if ((var2 ^ var1) != 299164444) {
            int var10000 = (469280950 ^ var1) + -1470181489;
        }

        return !this.id_4556.id_0525() && !this.Cls_067.id_0525();
    }

    private boolean id_2050() {
        int var1 = 1727535047;
        var1 = Integer.rotateLeft(var1 * -105737677, 11) ^ -646101675;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 494609263;
        if ((var2 ^ var1) != 494609263) {
            int var10000 = (2072196264 ^ var1) + 107413162;
        }

        return !this.id_3399.id_0525();
    }

    private boolean id_4570() {
        try {
            int var1 = -477089906;
            var1 = Integer.rotateLeft(var1 * 1749383819, 26) ^ 1088946159;
            int var2 = var1 ^ 1278868262;
            if ((var2 ^ var1) != 1278868262) {
                int var10000 = (-1347824472 ^ var1) - 1018625509;
            }

            if ((504 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        return !this.id_3399.id_0525() || this.id_4567.id_0328();
    }

    private boolean id_4574() {
        try {
            int var1 = -2005577369;
            var1 = Integer.rotateLeft(var1 * -196072355, 17) ^ 928396660;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ 444025362;
            if ((var2 ^ var1) != 444025362) {
                int var10000 = (-1845355659 ^ var1) + 1652677487;
            }

            if ((217 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_3399.id_0525();
        }
    }

    private boolean id_4584() {
        int var1 = -680858667;
        var1 = Integer.rotateLeft(var1 * -543615899, 16) ^ 163981313;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 5);
        int var2 = var1 ^ -873145428;
        if ((var2 ^ var1) != -873145428) {
            int var10000 = (480129145 ^ var1) - 1303305887;
        }

        return !this.id_2688();
    }

    private boolean id_4582() {
        int var1 = Cls_407.id_4598(990466315);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 351061577;
        if ((var2 ^ var1) != 351061577) {
            int var10000 = Integer.rotateRight(803575618 ^ var1, 8) + -785715143;
        }

        int var4 = !this.id_1657() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var4 ^= 56331;
        }

        return var4 != 0;
    }

    private boolean id_4578() {
        int var1 = -223980817;
        var1 = Integer.rotateLeft(var1 * -50527031, 21) ^ 1553001115;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1430973995;
        if ((var2 ^ var1) != -1430973995) {
            int var10000 = (1477657402 ^ var1) + -818886548;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return !this.Cls_067.id_0525();
    }

    private boolean Cls_108() {
        int var1 = -1911679494;
        var1 = Integer.rotateLeft(var1 * -1489468683, 19) ^ 216216216;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 4);
        int var2 = var1 ^ 204591942;
        if ((var2 ^ var1) != 204591942) {
            int var10000 = (-2109749572 ^ var1) + 1470505031;
        }

        return !this.id_1657();
    }

    private boolean id_4586() {
        int var1 = 1836173980;
        var1 = Integer.rotateLeft(var1 * -1359645917, 5) ^ 841785707;
        int var2 = var1 ^ -1158537560;
        if ((var2 ^ var1) != -1158537560) {
            int var10000 = (-679226316 ^ var1) - -229661707;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return !this.id_2688();
        }
    }

    private boolean id_4587() {
        int var1 = Cls_407.id_4598(926782508);
        int var2 = var1 ^ -1655046131;
        if ((var2 ^ var1) != -1655046131) {
            int var10000 = Integer.rotateLeft(-1436052447 ^ var1, 8) + -1494708422;
            var10000 = (int)(7554007842585635663L ^ var1 ^ -8554443343730738053L);
        }

        return !this.id_4605();
    }

    private boolean id_4606(class_1297 var1) {
        if (var1 != null && var1.method_5805() && !(var1 instanceof class_1531) && !(var1 instanceof class_1303)) {
            if (var1 == mc.field_1724 && mc.field_1690.method_31044() == class_5498.field_26664) {
                return false;
            }

            if (var1 instanceof class_1657 var2) {
                if (!this.id_3399.id_0525()) {
                    return false;
                }

                AntiBotModule var3 = (AntiBotModule)Moondlc.getInstance().getModuleManager().id_0006(AntiBotModule.class);
                return var3 == null || !var3.id_0007() || !AntiBotModule.id_3137(var2);
            } else if (var1 instanceof class_1542) {
                return this.id_4556.id_0525();
            } else {
                return var1 instanceof class_1541 ? this.Cls_067.id_0525() : false;
            }
        } else {
            return false;
        }
    }

    private void id_4607(Cls_721 var1, class_1657 var2, Cls_600 var3) {
        Cls_552 var4 = this.id_4608(var2);
        if (this.id_1218.id_0525()) {
            this.id_4609(var1, var3, var4);
        }

        if (this.id_4559.id_0525()) {
            this.id_4610(var1, var3, var4);
        }

        if (this.id_4560.id_0525()) {
            this.id_4611(var1, var2, var3);
        }
    }

    private boolean id_4590() {
        try {
            int var1 = 640308187;
            var1 = Integer.rotateLeft(var1 * -1794630441, 19) ^ -1230958597;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ -627439844;
            if ((var2 ^ var1) != -627439844) {
                int var10000 = (-55552825 ^ var1) - -2075033172;
            }

            if ((860 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        return !this.id_3399.id_0525() || !this.id_4568.id_0328();
    }

    private void id_4609(Cls_721 var1, Cls_600 var2, Cls_552 var3) {
        float var4 = var2.id_4612;
        float var5 = var2.id_4613;
        float var6 = var2.id_2136;
        float var7 = var2.id_4614;
        float var8 = var6 - var4;
        float var9 = var7 - var5;
        if (!(var8 <= 0.0F) && !(var9 <= 0.0F)) {
            this.id_4615(var1, var4, var5, var6, var7, var3);
            float var10 = Math.max(0.5F, this.id_4581.id_0175());
            float var11 = Math.min(var8, var9) * 0.25F;
            Cls_349 var12 = new Cls_349(0.0F, 0.0F, 0.0F, 255.0F);
            if (this.id_4579.id_0179()) {
                for (int var13 = 0; var13 < 4; var13++) {
                    float var14 = (var13 & 1) == 0 ? var4 : var6;
                    float var15 = (var13 & 2) == 0 ? var5 : var7;
                    float var16 = (var13 & 1) == 0 ? 1.0F : -1.0F;
                    float var17 = (var13 & 2) == 0 ? 1.0F : -1.0F;
                    this.id_4616(var1, var14, var15, var16 * var11, 0.0F, var10, true, var12);
                    this.id_4616(var1, var14, var15, 0.0F, var17 * var11, var10, true, var12);
                }
            }

            for (int var19 = 0; var19 < 4; var19++) {
                float var20 = (var19 & 1) == 0 ? var4 : var6;
                float var21 = (var19 & 2) == 0 ? var5 : var7;
                float var22 = (var19 & 1) == 0 ? 1.0F : -1.0F;
                float var23 = (var19 & 2) == 0 ? 1.0F : -1.0F;
                Cls_349 var18 = (var19 & 1) == 0 ? var3.id_4617 : var3.id_4618;
                this.id_4616(var1, var20, var21, var22 * var11, 0.0F, var10, false, var18);
                this.id_4616(var1, var20, var21, 0.0F, var23 * var11, var10, false, var18);
            }
        }
    }

    private void id_4592(Cls_021 var1) {
        int var8 = 2111937945;
        var8 = Integer.rotateLeft(var8 * -1237531055, 24) ^ 424763412;
        var8 = System.identityHashCode(this) ^ var8;
        int var9 = var8 ^ 15697720;
        if ((var9 ^ var8) != 15697720) {
            int var10000 = (2098076321 ^ var8) - -1599708558;
        }

        if (mc.field_1724 != null && mc.field_1687 != null && !mc.field_1690.field_1842) {
            Cls_047.id_0648();

            try {
                for (class_1297 var3 : mc.field_1687.method_18112()) {
                    if (this.id_4606(var3)) {
                        Cls_600 var4 = this.id_4619(var3, var1.Cls_077());
                        if (var4 != null) {
                            if (var3 instanceof class_1657 var5) {
                                this.id_4607(var1.id_0821(), var5, var4);
                            } else if (var3 instanceof class_1542 var6 && this.id_4556.id_0525() && this.id_4564.id_0525()) {
                                this.id_4620(var1.id_0821(), this.id_4456(var6), var4, this.id_4621(this.id_4575.id_0337(), var6));
                            } else if (var3 instanceof class_1541 && this.Cls_067.id_0525() && this.id_4565.id_0525()) {
                                this.id_4620(var1.id_0821(), "TNT", var4, this.id_4621(this.id_4577.id_0337(), var3));
                            }
                        }
                    }
                }
            } finally {
                Cls_047.id_0657();
            }
        }
    }

    private void id_4591(Cls_657 var1) {
        int var6 = -1486608124;
        var6 = Integer.rotateLeft(var6 * 2023363081, 16) ^ -829394807;
        var6 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var6, 9);
        int var7 = var6 ^ 1906471710;
        if ((var7 ^ var6) != 1906471710) {
            int var10000 = (-691643878 ^ var6) + -1655808694;
        }

        if (mc.field_1724 != null && mc.field_1687 != null && this.id_3399.id_0525()) {
            for (class_1297 var3 : mc.field_1687.method_18112()) {
                if (var3 instanceof class_1657 var4 && this.id_4606(var3)) {
                    Cls_552 var5 = this.id_4608(var4);
                    if (this.id_2471.id_0525()) {
                        this.id_4622(var4, var5, var1.id_0333(), var1.id_0335());
                    }

                    if (this.Cls_374.id_0525()) {
                        this.id_4600(var1.id_0335(), var4, var1.id_0333(), var5.id_4617);
                    }

                    if (this.id_4561.id_0525()) {
                        this.id_4623(var1.id_0335(), var4, var1.id_0333(), var5.id_4618);
                    }
                }
            }
        }
    }

    private boolean id_4589() {
        int var1 = -361618028;
        var1 = Integer.rotateLeft(var1 * 984241151, 18) ^ -1473352506;
        int var2 = var1 ^ 118317829;
        if ((var2 ^ var1) != 118317829) {
            int var10000 = (-310425967 ^ var1) - 619094001;
        }

        return !this.id_3399.id_0525() || !this.id_4560.id_0525();
    }

    private void id_4622(class_1657 var1, Cls_552 var2, float var3, class_4587 var4) {
        double var5 = class_3532.method_16436(var3, var1.field_6014, var1.method_23317());
        double var7 = class_3532.method_16436(var3, var1.field_6036, var1.method_23318());
        double var9 = class_3532.method_16436(var3, var1.field_5969, var1.method_23321());
        class_238 var11 = var1.method_5829().method_989(var5 - var1.method_23317(), var7 - var1.method_23318(), var9 - var1.method_23321());
        float var12 = this.id_4585.id_0175();
        Cls_349 var13 = var2.id_4617;
        Cls_349 var14 = var2.id_4618.id_0249(Math.min(255.0F, var13.id_0326()));
        Cls_349 var15 = var2.id_4617.id_0248(var2.id_4618, 0.5F).id_0249(this.id_4583.id_0175());
        Cls_653.id_2174(false);
        RenderSystem.setShader(class_10142.field_53876);
        if (var12 > 0.0F) {
            RenderSystem.lineWidth(var12);
        }

        var4.method_22903();
        Cls_653.Cls_510(var4);
        class_289 var16 = class_289.method_1348();
        if (var15.id_0326() > 0.0F) {
            class_287 var17 = var16.method_60827(class_5596.field_27382, class_290.field_1576);
            id_1594.id_2175(var4, var17, var11, var15);
            Cls_653.id_2176(var17);
        }

        if (var12 > 0.0F) {
            class_287 var19 = var16.method_60827(class_5596.field_29344, class_290.field_1576);
            id_1594.id_2177(var4, var19, var11, var13);
            Cls_653.id_2176(var19);
            RenderSystem.lineWidth(Math.max(0.5F, var12 - 0.35F));
            class_287 var18 = var16.method_60827(class_5596.field_29344, class_290.field_1576);
            id_1594.id_2177(var4, var18, var11.method_1014(0.005), var14.id_0249(145.0F));
            Cls_653.id_2176(var18);
        }

        var4.method_22909();
        Cls_653.id_2178();
        RenderSystem.lineWidth(1.0F);
    }

    private void id_4156(class_4587 var1, class_243 var2, class_243 var3, Cls_349 var4, float var5) {
        class_243 var6 = mc.field_1773.method_19418().method_19326();
        class_243 var7 = var2.method_1020(var6);
        class_243 var8 = var3.method_1020(var6);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.disableDepthTest();
        RenderSystem.setShader(class_10142.field_53864);
        RenderSystem.lineWidth(var5);
        class_287 var9 = class_289.method_1348().method_60827(class_5596.field_27377, class_290.field_29337);
        id_1594.id_4624(var1, var9, var7, var8, var4);
        class_286.method_43433(var9.method_60800());
        RenderSystem.lineWidth(1.0F);
        RenderSystem.enableDepthTest();
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    private void id_4623(class_4587 var1, class_1657 var2, float var3, Cls_349 var4) {
        class_243 var5 = new class_243(
            class_3532.method_16436(var3, var2.field_6014, var2.method_23317()),
            class_3532.method_16436(var3, var2.field_6036, var2.method_23318()) + var2.method_18381(var2.method_18376()),
            class_3532.method_16436(var3, var2.field_5969, var2.method_23321())
        );
        class_243 var6 = var2.method_5828(var3).method_1021(0.85);
        this.id_4156(var1, var5, var5.method_1019(var6), var4, Math.max(1.0F, this.id_3682.id_0175() - 0.8F));
    }

    private void id_4611(Cls_721 var1, class_1657 var2, Cls_600 var3) {
        float var4 = Math.max(0.5F, this.id_4588.id_0175() * 0.5F);
        float var5 = var3.id_4614 - var3.id_4613;
        if (!(var5 <= 0.0F)) {
            float var6 = var3.id_4612 - 2.0F - var4;
            float var7 = class_3532.method_15363(var2.method_6032() / Math.max(1.0F, var2.method_6063()), 0.0F, 1.0F);
            Cls_349 var8 = new Cls_349(0.0F, 0.0F, 0.0F, 255.0F);
            Cls_349 var9 = new Cls_349(255.0F, 0.0F, 0.0F, 255.0F);
            Cls_349 var10 = new Cls_349(0.0F, 255.0F, 0.0F, 255.0F);
            Cls_349 var11 = var9.id_0248(var10, var7);
            this.id_4625(var1, var6 - var4, var3.id_4613 - var4, 1.5F + (var4 - 0.5F), var5 + 1.5F, var8);
            this.id_4625(var1, var6, var3.id_4613 + var5 * (1.0F - var7), var4, var5 * var7 + var4, var11);
            if (var2.method_6067() > 0.0F) {
                float var12 = class_3532.method_15363(var2.method_6067() / Math.max(1.0F, var2.method_6063()), 0.0F, 0.4F);
                float var13 = var5 * var12;
                this.id_4625(
                    var1, var6, Math.max(var3.id_4613, var3.id_4613 + var5 * (1.0F - var7) - var13), var4, Math.min(var13, var5), new Cls_349(255.0F, 215.0F, 0.0F, 255.0F)
                );
            }
        }
    }

    private void id_4615(Cls_721 var1, float var2, float var3, float var4, float var5, Cls_552 var6) {
        float var7 = this.id_4580.id_0175();
        if (!(var7 <= 0.0F)) {
            float var8 = this.id_4581.id_0175();
            float var9 = Math.max(0.0F, var4 - var2 - var8);
            float var10 = Math.max(0.0F, var5 - var3 - var8);
            if (!(var9 <= 0.0F) && !(var10 <= 0.0F)) {
                this.id_4626(
                    var1, var2 + var8 * 0.5F, var3 + var8 * 0.5F, var9, var10, var6.id_4617.id_0249(var7), var6.id_4618.id_0249(var7), var6.id_4618.id_0249(var7), var6.id_4617.id_0249(var7)
                );
            }
        }
    }

    private Cls_600 id_4619(class_1297 var1, float var2) {
        int var23 = Cls_407.id_4598(1214366707);
        var23 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var23;
        var23 = Integer.rotateLeft(Float.floatToIntBits(var2) ^ var23, 25);
        int var24 = var23 ^ 589751214;
        if ((var24 ^ var23) != 589751214) {
            int var10000 = (Integer.rotateLeft(1799823453 ^ var23, 16) - 33196670) * 1799823453;
            var10000 = (int)(-6199892768369349809L ^ var23 ^ -2184101670815203782L);
        }

        double var3 = id_4627(var2, var1.field_6014, var1.method_23317());
        double var5 = class_3532.method_16436(var2, var1.field_6036, var1.method_23318());
        double var7 = class_3532.method_16436(var2, var1.field_5969, var1.method_23321());
        class_238 var9 = id_4628(var1).method_989(var3 - var1.method_23317(), var5 - id_4629(var1), var7 - id_4597(var1));
        float var10 = id_4599(1826016748 - -313078291);
        float var11 = Float.intBitsToFloat(-2085640394 + -70231863);
        float var12 = Float.intBitsToFloat(id_4630(-1598043779) ^ 1105986298);
        float var13 = Float.intBitsToFloat(Integer.rotateLeft(-757402342 ^ 757402337, 21));
        boolean var14 = false;

        for (int var15 = 0; var15 < Integer.rotateLeft(-801108125 ^ -800583837, 16); var15++) {
            double var16 = (var15 & 1) == 0 ? var9.field_1323 : var9.field_1320;
            double var18 = (var15 & 2) == 0 ? var9.field_1322 : var9.field_1325;
            double var20 = (var15 & 4) == 0 ? var9.field_1321 : var9.field_1324;
            Vector2f var22 = id_4631(var16, var18, var20);
            if (var22.x != Float.intBitsToFloat(Integer.reverse(-1338737069) ^ -1258171406) && var22.y != id_4632(Integer.reverse(939413890) ^ 1056276499)) {
                var14 = true;
                var10 = Math.min(var10, var22.x);
                var11 = Math.min(var11, var22.y);
                var12 = Math.max(var12, var22.x);
                var13 = Math.max(var13, var22.y);
            }
        }

        return var14 ? new Cls_600(var10, var11, var12, var13) : null;
    }

    private void id_4620(Cls_721 var1, String var2, Cls_600 var3, Cls_349 var4) {
        float var5 = 5.8F;
        float var6 = Cls_295.id_2372.id_4633(var2, var5);
        float var7 = var3.centerX() - var6 * 0.5F;
        float var8 = var3.id_4613 - 9.5F;
        this.id_4625(var1, var7 - 3.0F, var8 - 2.0F, var6 + 6.0F, 8.5F, new Cls_349(15.0F, 15.0F, 15.0F, 145.0F));
        Cls_372.id_0860(Cls_295.id_2372, var2, var5, var4.Cls_623(), var1.method_51448().method_23760().method_23761(), var7, var8, 0.0F);
    }

    private void id_4626(Cls_721 var1, float var2, float var3, float var4, float var5, Cls_349 var6, Cls_349 var7, Cls_349 var8, Cls_349 var9) {
        Cls_097.id_1974(var1.method_51448(), var2, var3, var4, var5, Cls_691.KillEffectsModule, Cls_080.id_1609(var6, var7, var8, var9));
    }

    private Cls_552 id_4608(class_1297 var1) {
        try {
            int var4 = -1750193989;
            var4 = Integer.rotateLeft(var4 * 52199811, 6) ^ 660342077;
            var4 = Integer.rotateRight(System.identityHashCode(this) ^ var4, 3);
            int var5 = var4 ^ -1630430165;
            if ((var5 ^ var4) != -1630430165) {
                int var10000 = (159364240 ^ var4) - -747387919;
            }

            if ((647 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var6) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else if (var1 instanceof class_1657 var2 && id_4634(Moondlc.getInstance()).id_0177(id_4426(var2).getString())) {
            Cls_349 var10 = this.id_4621(id_4635(this.id_4573), var1);
            return new Cls_552(var10, var10.id_0248(Cls_349.Cls_121, Float.intBitsToFloat(1109108341 - 69592038)));
        } else if (this.id_4567.id_0328()) {
            Cls_349 var9 = Cls_312.AutoToolModule();
            return new Cls_552(var9, var9.id_0248(Cls_349.id_2368, Float.intBitsToFloat(Integer.rotateLeft(9756525 ^ 887680094, 7))));
        } else if (this.id_4568.id_0328()) {
            Cls_349 var8 = this.id_4621(this.id_4636(var1, 0.0F), var1);
            Cls_349 var3 = this.id_4621(id_4637(this, var1, Float.intBitsToFloat(-1653107762 + -1592276901)), var1);
            return new Cls_552(var8, var3);
        } else {
            Cls_349 var7 = this.id_4621(this.id_4569.id_0337(), var1);
            return new Cls_552(var7, id_4638(var7, Cls_349.Cls_121, Float.intBitsToFloat(-416566628 + 1445009969)));
        }
    }

    private Cls_349 id_4621(Cls_349 var1, class_1297 var2) {
        int var5 = Cls_407.id_4598(-926932017);
        var5 = System.identityHashCode(this) ^ var5;
        var5 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var5;
        int var6 = var5 ^ 780032950;
        if ((var6 ^ var5) != 780032950) {
            int var10000 = (Integer.rotateLeft(-423724935 ^ var5, 15) + -177326622) * -423724935;
            var10000 = (int)(2597686673300319055L ^ var5 ^ 5906615059755951560L);
        }

        if (var2 instanceof class_1309 var3 && var3.field_6235 > 0) {
            float var4 = id_4639(var3.field_6235 / Float.intBitsToFloat(1823649944 - 733130904), 0.0F, 1.0F);
            return Cls_349.id_2386(id_4640("å•¿â¤ºâ´ºâ…©â•¬ã¥©ãµ¬", -1408514668 ^ 408991801, 1034665146 + 899881082, id_2865(-1094897058) ^ -154343971)).id_0249(var1.id_0326()).id_0248(var1, var4);
        } else {
            return var1;
        }
    }

    private Cls_349 id_4636(class_1297 var1, float var2) {
        double var3 = 0.0;
        double var5 = 0.0;
        float var7 = 0.0F;
        float var8 = 0.0F;
        Cls_349 var9 = null;
        int var12 = 0;
        int var10 = 1957587692;
        var10 = Integer.rotateLeft(var10 * -59529443, 20) ^ 2079364095;
        var10 = Integer.rotateLeft(System.identityHashCode(this) ^ var10, 28);
        var10 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var10, 13);
        int var11 = 770603469 + var10;

        while (true) {
            var12 = var11 - var10;
            if (var12 > 45167918) {
                if (var12 > 770603469) {
                    if (var12 > 1252746131) {
                        if (var12 == 1372697252) {
                            int var50 = Integer.rotateRight(-434046033 ^ var10, 15) - -497280660;
                            var3 = this.id_4189.id_0175() * Double.longBitsToDouble(2474711338446566389L ^ 2155333646200352077L);
                            var5 = id_4641() / Double.longBitsToDouble(-2698742289860742352L ^ -7348920011353312464L) * var3
                                + var1.method_5628() * Double.longBitsToDouble(8850501729373744000L ^ 4978323535448874563L)
                                + var2;
                            var7 = (float)(
                                (
                                        Math.sin(
                                                var5
                                                    * id_4642(354588513251097116L ^ 4963777836248192772L)
                                                    * Double.longBitsToDouble(4345707333870407918L ^ 8957393352297795822L)
                                            )
                                            + 1.0
                                    )
                                    * id_4643(2488014423584378796L ^ 2118719254139998124L)
                            );
                            var8 = var7 * var7 * (Float.intBitsToFloat(-177428268 + 1255364396) - 2.0F * var7);
                            var9 = this.id_4569.id_0337().id_0248(this.id_4571.id_0337(), var8);
                            var50 = (int)(4258251789672213612L ^ var10 ^ 5733860338097445857L);
                            var11 = (int)(1232978219 + var10 ^ -3004674425367720968L ^ -3004674425367720968L);
                            var50 = (int)(5322922980878553350L ^ var10 ^ 6417427969960787564L);
                            var11 = (int)(-1277949520 + var10 ^ 8622593295685426776L ^ 8622593295685426776L);
                            continue;
                        }

                        if (var12 == 2139244860) {
                            int var10000 = Integer.rotateLeft(918154249 ^ var10, 9) + -1528744878;
                            var10000 = (int)(-861522111937320113L ^ var10 ^ 8725868426489775559L);
                            var11 = -378419555 + var10;
                            var10000 = Integer.rotateLeft(1675111749 ^ var10, 15) - 462101142;
                            var10000 = (int)(-6815490533984244913L ^ var10 ^ -324115024711192828L);

                            try {
                                var12++;
                                if ((5943953111098546619L ^ var10 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var11 = 770603469 + var10 ^ 1806500412 ^ 1806500412;
                            } catch (UnsupportedOperationException var13) {
                                var11 = 770603469 + var10;
                            }

                            var12 += 5;
                            continue;
                        }
                    } else {
                        if (var12 == 802129850) {
                            int var55 = Integer.rotateRight(896974446 ^ var10, 9) - 2109648525;
                            var55 = (int)(6302833293046176649L ^ var10 ^ -5798347444803271903L);
                            var11 = 1761001051 + var10;
                            var55 = (int)(4774457614309395371L ^ var10 ^ 8268094996917332309L);
                            var11 = 770603469 + var10 + 104082063 - 104082063;
                            var12 += 2;
                            continue;
                        }

                        if (var12 == 1252746131) {
                            int var54 = Integer.rotateLeft(398341600 ^ var10, 5) + -463067813;

                            try {
                                var12 -= 2;
                                var11 = 770603469 + var10 ^ -1889243317 ^ -1889243317;
                            } catch (UnsupportedOperationException var14) {
                                var11 = 770603469 + var10 + -2120018806 - -2120018806;
                            }
                            continue;
                        }

                        int var53 = Integer.rotateRight(80089582 ^ var10, 3) - -1738945779;
                    }
                } else {
                    if (var12 == 330050567) {
                        int var64 = Integer.rotateLeft(-1699610932 ^ var10, 6) - -1075086865;
                        var11 = Integer.reverse(Integer.reverse(770603469 + var10));
                        var12 -= 3;
                        continue;
                    }

                    if (var12 == 542838477) {
                        int var62 = (Integer.rotateLeft(1780205041 ^ var10, 16) + -574974102) * 1780205041;
                        var62 = (int)(-6293380479687791793L ^ var10 ^ 3091865292649331843L);
                        Cls_834.id_0022();
                        var11 = 1372697252 + var10 ^ -748941468 ^ -748941468;
                        continue;
                    }

                    int var58 = (Integer.rotateRight(2003618778 ^ var10, 17) + 2055884449) * 2003618779;
                    if (var12 == 770603469) {
                        var58 = (Integer.rotateLeft(1187104728 ^ var10, 11) + -1781214621) * 1187104729;
                        if (Cls_834.id_0021()) {
                            var58 = (int)(-1625361366393819780L ^ var10 ^ -2191840884253884622L);
                            var11 = 1372697252 + var10 ^ -728826984 ^ -728826984;
                            var12--;
                        } else {
                            var58 = (int)(-6615584436938707940L ^ var10 ^ -8110417886702541392L);
                            var11 = 542838477 + var10;
                            var12 -= 2;
                        }
                        continue;
                    }
                }
            } else if (var12 > -1371893390) {
                if (var12 > -614375621) {
                    if (var12 == -119671665) {
                        int var67 = (Integer.rotateLeft(-1123904303 ^ var10, 10) + -408050550) * -1123904303;
                        var67 = (int)(9200918824672881487L ^ var10 ^ -8599479340004453711L);
                        var11 = Integer.reverse(Integer.reverse(-613503087 + var10));
                        var67 = (Integer.rotateLeft(1501210620 ^ var10, 14) - -633866561) * 1501210621;
                        var11 = Integer.reverse(Integer.reverse(770603469 + var10));
                        var12 += 5;
                        continue;
                    }

                    if (var12 == 45167918) {
                        int var65 = Integer.rotateRight(-950736665 ^ var10, 11) - 665178932;
                        var11 = -1972690356 + var10 + 1293886197 - 1293886197;
                        var65 = (Integer.rotateLeft(-108799844 ^ var10, 18) - 995416607) * -108799843;
                        var11 = 770603469 + var10;
                        continue;
                    }
                } else {
                    if (var12 == -1277949520) {
                        return var9;
                    }

                    if (var12 == -614375621) {
                        int var72 = Integer.rotateRight(-165419573 ^ var10, 17) + -759794992;
                        var11 = 1625876188 + var10 ^ 1568411962 ^ 1568411962;
                        var72 = Integer.rotateLeft(1599577385 ^ var10, 14) + -1879464142;
                        var72 = (int)(-7069187878427497649L ^ var10 ^ -7252903051420723685L);

                        try {
                            if ((3835910617497254251L ^ var10 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var11 = 770603469 + var10 ^ 170882100 ^ 170882100;
                        } catch (UnsupportedOperationException var15) {
                            var11 = (int)(770603469 + var10 ^ 2992293830005973182L ^ 2992293830005973182L);
                        }

                        var12++;
                        continue;
                    }

                    int var70 = Integer.rotateLeft(-355296755 ^ var10, 16) - 1943946958;
                    var70 = (int)(2909382740712680271L ^ var10 ^ -7705514813971366639L);
                }
            } else {
                if (var12 == -1983434247) {
                    int var81 = Integer.rotateLeft(-177138207 ^ var10, 17) + -1123072646;
                    var81 = (int)(4018261846780078927L ^ var10 ^ -8446356952673828266L);
                    var11 = (int)(-537887309 + var10 ^ 7097257968923903266L ^ 7097257968923903266L);
                    var81 = Integer.rotateLeft(1426308936 ^ var10, 13) + 1339148531;

                    try {
                        var12 -= 2;
                        if ((5404391360380443933L ^ var10 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var11 = 770603469 + var10;
                    } catch (IllegalStateException var18) {
                        var11 = 770603469 + var10 + -1058514738 - -1058514738;
                    }
                    continue;
                }

                if (var12 == -1567922531) {
                    int var79 = (Integer.rotateRight(-428341702 ^ var10, 15) + -320446399) * -428341701;
                    var11 = Integer.reverse(Integer.reverse(-1806847659 + var10));
                    var79 = Integer.rotateRight(2071283394 ^ var10, 18) + -141479751;

                    try {
                        var12 += 3;
                        var11 = 770603469 + var10 ^ 663356801 ^ 663356801;
                    } catch (IllegalStateException var17) {
                        var11 = 770603469 + var10;
                    }

                    var12 -= 3;
                    continue;
                }

                if (var12 == -1371893390) {
                    int var76 = (Integer.rotateLeft(-1027770959 ^ var10, 11) + -1722884182) * -1027770959;
                    var76 = (int)(4463519660829519L ^ var10 ^ 5361679504844107214L);
                    var11 = (int)(788661276 + var10 ^ 5279156492564011607L ^ 5279156492564011607L);
                    var76 = (Integer.rotateLeft(1064603732 ^ var10, 10) - -1283778201) * 1064603733;

                    try {
                        var11 = Integer.reverse(Integer.reverse(770603469 + var10));
                    } catch (ArithmeticException var16) {
                        var11 = 770603469 + var10 ^ 728399202 ^ 728399202;
                    }

                    var12 += 4;
                    continue;
                }
            }

            int var75 = Integer.rotateLeft(344767908 ^ var10, 5) - -2123852265;
            var11 = (int)(770603469 + var10 ^ 3057057529516542329L ^ 3057057529516542329L);
        }
    }

    private static int id_4630(int var0) {
        int var1 = -449190985;
        var1 = Integer.rotateLeft(var1 * 2040893503, 9) ^ -1569812773;
        var1 = Integer.rotateRight(var0 ^ var1, 19);
        int var2 = var1 ^ -1546437084;
        if ((var2 ^ var1) != -1546437084) {
            int var10000 = (1189797267 ^ var1) - -1989508719;
        }

        return Integer.reverse(var0);
    }

    private static Cls_349 id_4637(ESPModule var0, class_1297 var1, float var2) {
        int var3 = -118943000;
        var3 = Integer.rotateLeft(var3 * 1379041649, 7) ^ 1148298290;
        var3 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var3, 12);
        var3 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var3, 20);
        int var4 = var3 ^ -1824284247;
        if ((var4 ^ var3) != -1824284247) {
            int var10000 = (1806349121 ^ var3) + 1598311733;
        }

        return var0.id_4636(var1, var2);
    }

    private static Cls_769 id_4634(Moondlc var0) {
        int var1 = 607878884;
        var1 = Integer.rotateLeft(var1 * -1285464591, 12) ^ -1392020623;
        int var2 = var1 ^ 605964682;
        if ((var2 ^ var1) != 605964682) {
            int var10000 = (2439022 ^ var1) - 1559070047;
        }

        return var0.getFriendManager();
    }

    private static float id_4639(float var0, float var1, float var2) {
        int var3 = Cls_407.id_4598(-716707912);
        var3 = Float.floatToIntBits(var2) ^ var3;
        int var4 = var3 ^ -572941913;
        if ((var4 ^ var3) != -572941913) {
            int var10000 = (Integer.rotateRight(144604703 ^ var3, 4) - 261022972) * 144604703;
        }

        return class_3532.method_15363(var0, var1, var2);
    }

    private static int id_2865(int var0) {
        int var1 = -395260195;
        var1 = Integer.rotateLeft(var1 * -989312233, 25) ^ 200895462;
        var1 = Integer.rotateRight(var0 ^ var1, 7);
        int var2 = var1 ^ 1366407775;
        if ((var2 ^ var1) != 1366407775) {
            int var10000 = (-1191086974 ^ var1) + 1924108969;
        }

        return Integer.reverse(var0);
    }

    private static String id_4640(String var0, int var1, int var2, int var3) {
        int var4 = Cls_407.id_4598(960075722);
        var4 = var3 ^ var4;
        int var5 = var4 ^ 1676216031;
        if ((var5 ^ var4) != 1676216031) {
            int var10000 = (Integer.rotateLeft(1523618069 ^ var4, 14) - 60764358) * 1523618069;
            var10000 = (int)(-7466335790527354033L ^ var4 ^ -8998047907026789099L);
        }

        return id_2878(var0, var1, var2, var3);
    }

    private static Cls_349 id_4638(Cls_349 var0, Cls_349 var1, float var2) {
        int var3 = 1099034422;
        var3 = Integer.rotateLeft(var3 * -401237461, 20) ^ 1768971006;
        var3 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var3, 9);
        var3 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var3, 13);
        int var4 = var3 ^ 1976557970;
        if ((var4 ^ var3) != 1976557970) {
            int var10000 = (877530788 ^ var3) + 2050010728;
        }

        return var0.id_0248(var1, var2);
    }

    private boolean id_2688() {
        int var1 = Cls_407.id_4598(270322187);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 20);
        int var2 = var1 ^ 1955878959;
        if ((var2 ^ var1) != 1955878959) {
            int var10000 = Integer.rotateLeft(1686671908 ^ var1, 15) - 820466071;
        }

        return id_4644(this.id_3399) && id_0442(this.id_2471);
    }

    private boolean id_1657() {
        int var1 = -778374570;
        var1 = Integer.rotateLeft(var1 * 845045433, 14) ^ -688868558;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 17);
        int var2 = var1 ^ -654121362;
        if ((var2 ^ var1) != -654121362) {
            int var10000 = (144184376 ^ var1) - 1211865410;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return id_3665(this.id_3399) && (id_4645(this.id_1218) || id_4646(this.id_4559));
        }
    }

    private static String id_2878(String var0, int var1, int var2, int var3) {
        int var6 = 300439353;
        var6 = Integer.rotateLeft(var6 * 229443449, 25) ^ 880975566;
        var6 = Integer.rotateLeft(var1 ^ var6, 9);
        var6 = var2 ^ var6;
        int var7 = var6 ^ 190998717;
        if ((var7 ^ var6) != 190998717) {
            int var10000 = (445267844 ^ var6) + -1916891473;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -881674846) + var5 ^ id_4593, 22) ^ var2 + id_4594);
        }

        return new String(var4);
    }

    private boolean id_4605() {
        try {
            int var1 = -87625424;
            var1 = Integer.rotateLeft(var1 * -1668302339, 20) ^ 1761762188;
            var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 21);
            int var2 = var1 ^ 174028571;
            if ((var2 ^ var1) != 174028571) {
                int var10000 = (-258374101 ^ var1) + 317396196;
            }

            if ((734 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        int var6 = this.id_3399.id_0525() && this.Cls_374.id_0525() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var6 ^= 23575;
        }

        return var6 != 0;
    }

    private static class_1799 id_4601(class_1542 var0) {
        int var1 = Cls_407.id_4598(-238297044);
        int var2 = var1 ^ 1229436592;
        if ((var2 ^ var1) != 1229436592) {
            int var10000 = (Integer.rotateLeft(-1198762340 ^ var1, 10) - 1566317599) * -1198762339;
        }

        return var0.method_6983();
    }

    private static int id_4602(class_1799 var0) {
        int var1 = -1407700952;
        var1 = Integer.rotateLeft(var1 * 2073054841, 15) ^ -503882553;
        int var2 = var1 ^ -817865632;
        if ((var2 ^ var1) != -817865632) {
            int var10000 = (1666739272 ^ var1) + -1163797275;
        }

        return var0.method_7947();
    }

    private static class_1799 id_4603(class_1542 var0) {
        int var1 = 999170180;
        var1 = Integer.rotateLeft(var1 * -1148085249, 5) ^ -346692931;
        int var2 = var1 ^ -38677566;
        if ((var2 ^ var1) != -38677566) {
            int var10000 = (-968887482 ^ var1) - -2095462923;
        }

        return var0.method_6983();
    }

    private static double id_4627(double var0, double var2, double var4) {
        int var6 = 69126907;
        var6 = Integer.rotateLeft(var6 * -1770174911, 4) ^ -962323710;
        var6 = Integer.rotateRight((int)Double.doubleToLongBits(var2) ^ var6, 23);
        int var7 = var6 ^ 1994150650;
        if ((var7 ^ var6) != 1994150650) {
            int var10000 = (1925355521 ^ var6) + 1828852688;
        }

        return class_3532.method_16436(var0, var2, var4);
    }

    private static Vector2f id_4631(double var0, double var2, double var4) {
        int var6 = -713478994;
        var6 = Integer.rotateLeft(var6 * -711671467, 9) ^ 1545931247;
        var6 = (int)Double.doubleToLongBits(var0) ^ var6;
        var6 = Integer.rotateRight((int)Double.doubleToLongBits(var2) ^ var6, 27);
        int var7 = var6 ^ -1032857049;
        if ((var7 ^ var6) != -1032857049) {
            int var10000 = (387380873 ^ var6) + -1248273760;
        }

        return Cls_047.id_0701(var0, var2, var4);
    }

    private static float id_4632(int var0) {
        int var1 = 1269980317;
        var1 = Integer.rotateLeft(var1 * -1214814567, 10) ^ -2106947993;
        int var2 = var1 ^ 1222841979;
        if ((var2 ^ var1) != 1222841979) {
            int var10000 = (55659238 ^ var1) + -1648587875;
        }

        return Float.intBitsToFloat(var0);
    }

    private static class_2561 id_4426(class_1657 var0) {
        int var1 = -533125119;
        var1 = Integer.rotateLeft(var1 * 1540071641, 8) ^ 1947891767;
        int var2 = var1 ^ -385152290;
        if ((var2 ^ var1) != -385152290) {
            int var10000 = (154280671 ^ var1) - -219550805;
        }

        return var0.method_5477();
    }

    private static Cls_349 id_4635(Cls_208 var0) {
        int var1 = Cls_407.id_4598(-1489748505);
        int var2 = var1 ^ -50792062;
        if ((var2 ^ var1) != -50792062) {
            int var10000 = Integer.rotateLeft(1540146277 ^ var1, 14) - 573138806;
            var10000 = (int)(-7386349411983103153L ^ var1 ^ 3008548699542953773L);
        }

        return var0.id_0337();
    }

    private static class_238 id_4628(class_1297 var0) {
        int var1 = 1483437510;
        var1 = Integer.rotateLeft(var1 * 419477217, 28) ^ -1413801605;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 12);
        int var2 = var1 ^ -332585801;
        if ((var2 ^ var1) != -332585801) {
            int var10000 = (-1270460047 ^ var1) - 1338996863;
        }

        return var0.method_5829();
    }

    private static double id_4629(class_1297 var0) {
        int var1 = Cls_407.id_4598(736595535);
        int var2 = var1 ^ 1728141375;
        if ((var2 ^ var1) != 1728141375) {
            int var10000 = (Integer.rotateLeft(1290196592 ^ var1, 12) + 1414633163) * 1290196593;
        }

        return var0.method_23318();
    }

    private static boolean id_4646(Cls_658 var0) {
        int var1 = -484654835;
        var1 = Integer.rotateLeft(var1 * 491457645, 19) ^ 1329947971;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1387746391;
        if ((var2 ^ var1) != 1387746391) {
            int var10000 = (-1314155174 ^ var1) - 443534228;
        }

        return var0.id_0525();
    }

    private static boolean id_3665(Cls_658 var0) {
        int var1 = -1127347833;
        var1 = Integer.rotateLeft(var1 * 330330389, 23) ^ 2032823133;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 6);
        int var2 = var1 ^ -523349578;
        if ((var2 ^ var1) != -523349578) {
            int var10000 = (1543526449 ^ var1) + -128828513;
        }

        return var0.id_0525();
    }

    private static boolean id_4644(Cls_658 var0) {
        int var1 = Cls_407.id_4598(-1177115511);
        int var2 = var1 ^ 1363033745;
        if ((var2 ^ var1) != 1363033745) {
            int var10000 = (Integer.rotateLeft(-387409384 ^ var1, 16) + 948455459) * -387409383;
        }

        return var0.id_0525();
    }

    private static long id_4641() {
        int var0 = 770901610;
        var0 = Integer.rotateLeft(var0 * 810443307, 19) ^ 340797049;
        int var1 = var0 ^ 363608494;
        if ((var1 ^ var0) != 363608494) {
            int var10000 = (945766340 ^ var0) - 258233170;
        }

        return System.currentTimeMillis();
    }

    private static String[] du18pmuh(String var0) {
        return var0.split("\u0002\u0019", -1);
    }

    private static boolean id_4645(Cls_658 var0) {
        int var1 = -1208485576;
        var1 = Integer.rotateLeft(var1 * -1588591181, 26) ^ -1336004192;
        int var2 = var1 ^ 1995973178;
        if ((var2 ^ var1) != 1995973178) {
            int var10000 = (-1055925502 ^ var1) + -789135891;
        }

        return var0.id_0525();
    }

    private static double id_4643(long var0) {
        int var2 = 522942819;
        var2 = Integer.rotateLeft(var2 * 411584685, 15) ^ -1035909587;
        int var3 = var2 ^ 1584805108;
        if ((var3 ^ var2) != 1584805108) {
            int var10000 = (1096633751 ^ var2) - 174323999;
        }

        return Double.longBitsToDouble(var0);
    }

    private static double id_4642(long var0) {
        int var2 = -177141232;
        var2 = Integer.rotateLeft(var2 * 1896488855, 23) ^ 122805005;
        var2 = (int)var0 ^ var2;
        int var3 = var2 ^ 890906656;
        if ((var3 ^ var2) != 890906656) {
            int var10000 = (-1066720720 ^ var2) - 1606075140;
        }

        return Double.longBitsToDouble(var0);
    }

    private void id_4616(Cls_721 var1, float var2, float var3, float var4, float var5, float var6, boolean var7, Cls_349 var8) {
        float var9 = Math.min(var2, var2 + var4) - (var4 == 0.0F ? 0.25F : 0.0F);
        float var10 = Math.min(var3, var3 + var5) - (var5 == 0.0F ? 0.25F : 0.0F);
        float var11 = var4 == 0.0F ? var6 : Math.abs(var4);
        float var12 = var5 == 0.0F ? var6 : Math.abs(var5);
        if (var7) {
            this.id_4625(var1, var9 - var6, var10 - var6, var11 + 1.0F, var12 + 1.0F, var8);
        } else {
            this.id_4625(var1, var9, var10, var11, var12, var8);
        }
    }

    private static String[] Cls_088(String var0) {
        int var1 = Cls_407.id_4598(2013469332);
        int var2 = var1 ^ 1889011045;
        if ((var2 ^ var1) != 1889011045) {
            int var10000 = (Integer.rotateLeft(144383985 ^ var1, 4) + 254180714) * 144383985;
            var10000 = (int)(-3879374113603261617L ^ var1 ^ -6996197872660629118L);
        }

        return var0.split("\u0001\u0011", -1);
    }

    private void id_4625(Cls_721 var1, float var2, float var3, float var4, float var5, Cls_349 var6) {
        var1.drawRect(var2, var3, var4, var5, var6);
    }

    private static boolean id_0442(Cls_658 var0) {
        int var1 = -726791136;
        var1 = Integer.rotateLeft(var1 * 743361215, 5) ^ -1711129459;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 4);
        int var2 = var1 ^ -1230128347;
        if ((var2 ^ var1) != -1230128347) {
            int var10000 = (1644410629 ^ var1) - -568014492;
        }

        return var0.id_0525();
    }

    private void id_4610(Cls_721 var1, Cls_600 var2, Cls_552 var3) {
        float var4 = var2.id_4612;
        float var5 = var2.id_4613;
        float var6 = var2.id_2136;
        float var7 = var2.id_4614;
        float var8 = var6 - var4;
        float var9 = var7 - var5;
        if (!(var8 <= 0.0F) && !(var9 <= 0.0F)) {
            this.id_4615(var1, var4, var5, var6, var7, var3);
            float var10 = Math.max(0.5F, this.id_4581.id_0175());
            float var11 = Math.min(var8, var9) * 0.5F;
            Cls_349 var12 = new Cls_349(0.0F, 0.0F, 0.0F, 255.0F);
            if (this.id_4579.id_0179()) {
                for (int var13 = 0; var13 < 4; var13++) {
                    float var14 = (var13 & 1) == 0 ? var4 : var6;
                    float var15 = (var13 & 2) == 0 ? var5 : var7;
                    float var16 = (var13 & 1) == 0 ? 1.0F : -1.0F;
                    float var17 = (var13 & 2) == 0 ? 1.0F : -1.0F;
                    this.id_4616(var1, var14, var15, var16 * var11, 0.0F, var10, true, var12);
                    this.id_4616(var1, var14, var15, 0.0F, var17 * var11, var10, true, var12);
                }
            }

            for (int var19 = 0; var19 < 4; var19++) {
                float var20 = (var19 & 1) == 0 ? var4 : var6;
                float var21 = (var19 & 2) == 0 ? var5 : var7;
                float var22 = (var19 & 1) == 0 ? 1.0F : -1.0F;
                float var23 = (var19 & 2) == 0 ? 1.0F : -1.0F;
                Cls_349 var18 = (var19 & 1) == 0 ? var3.id_4617 : var3.id_4618;
                this.id_4616(var1, var20, var21, var22 * var11, 0.0F, var10, false, var18);
                this.id_4616(var1, var20, var21, 0.0F, var23 * var11, var10, false, var18);
            }
        }
    }
}
