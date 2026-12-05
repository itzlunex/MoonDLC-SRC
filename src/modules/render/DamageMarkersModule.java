package us.m0vy.moondlc.m0vyguard;

import com.mojang.authlib.GameProfile;
import java.awt.Color;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Map.Entry;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2616;
import net.minecraft.class_3532;
import net.minecraft.class_638;
import net.minecraft.class_8143;
import org.joml.Vector2f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "DamageMarkers", category = ModuleCategory.Cls_213, desc = "Shows dealt damage in 3D")
public class DamageMarkersModule extends ModuleBase {
    private static final float Cls_401 = 8.0F;
    private static final long id_9076 = 2500L;
    private final Cls_366 id_9077 = new Cls_366(this, "Size")
        .id_0154(Float.intBitsToFloat(-1953826734 + -1284175954))
        .id_0155(Float.intBitsToFloat(2034490505 + -958651529))
        .id_0156(Float.intBitsToFloat(1966764637 ^ 1224130192))
        .id_0157(1.0F);
    private final Cls_366 Cls_138 = new Cls_366(this, "Life Time")
        .id_0154(Float.intBitsToFloat(1680756261 - 546852389))
        .id_0155(Float.intBitsToFloat(Integer.reverse(-1470702223) ^ -878237163))
        .id_0156(Float.intBitsToFloat(Integer.reverse(-1453700002) ^ 955931285))
        .id_0157(Float.intBitsToFloat(-2133924548 - 1012196668));
    private final Cls_214 id_8421 = new Cls_214(this, "Self Damage").id_0305(true);
    private final Cls_214 id_9078 = new Cls_214(this, "Friend Hits").id_0305(true);
    private final Cls_575 id_7719 = new Cls_575(this, "Color");
    private final Cls_743 id_9079 = new Cls_743(this.id_7719, "Damage").id_1416();
    private final Cls_743 id_3379 = new Cls_743(this.id_7719, "Custom");
    private final Cls_208 id_8546 = new Cls_208(this, "Custom Color", this::id_9080).id_0303(Cls_349.id_1261(Integer.rotateLeft(883293183 ^ -441138176, 18)));
    private final Map<Integer, Float> TimerModule = new HashMap<>();
    private final Map<Integer, Long> id_1334 = new HashMap<>();
    private final Map<Integer, Long> id_0334 = new HashMap<>();
    private final Map<Integer, Long> id_9081 = new HashMap<>();
    private final ArrayList<Cls_824> id_7598 = new ArrayList<>();
    private final Cls_255<Cls_048> id_9082 = this::id_9083;
    private final Cls_255<Cls_261> id_9084 = this::id_9085;
    private final Cls_255<Cls_024> NametagsModule = this::id_8411;
    private final Cls_255<Cls_021> id_2979 = this::id_9086;
    private static final int id_9087 = 954039775;
    private static final int id_9088 = 1094303023;
    private static final int id_8999 = -1302911797;
    private static final int id_9089 = 367730143;
    private static final int pcs98ghlfc = 2115780955;
    private static final int spbf911h64c = 142732247;



    @Override
    public void nc() {
        int var1 = -1047104080;
        var1 = Integer.rotateLeft(var1 * -1519045121, 12) ^ 1771057789;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1183071368;
        if ((var2 ^ var1) != -1183071368) {
            int var10000 = (2028844744 ^ var1) + -1214335567;
        }

        this.id_7014();
    }

    private static void id_3413() {
        int var0 = 1820929491;
        var0 = Integer.rotateLeft(var0 * 993093905, 18) ^ -1254640442;
        int var1 = var0 ^ -1412583064;
        if ((var1 ^ var0) != -1412583064) {
            int var10000 = (-951804741 ^ var0) + 88976317;
        }

        Cls_834.id_0022();
    }

    private static CallSite a1q74n0e59kp(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ pcs98ghlfc ^ var1.hashCode() ^ var5 + spbf911h64c + var8 * 465272431) + pcs98ghlfc) ^ spbf911h64c
                );
            }

            String[] var9 = z97xgdnomyfqc(new String(var7));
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

    private static String[] z97xgdnomyfqc(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite id_6751(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1061854825;
            var15 = Integer.rotateLeft(var15 * -224303133, 4) ^ 352943542;
            var15 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 29);
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            int var16 = var15 ^ 1239543060;
            if ((var16 ^ var15) != 1239543060) {
                int var10000 = (-1990947709 ^ var15) - -1696419323;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_8999 ^ var1.hashCode() ^ var5 + id_9089 ^ var8 * -797146785 ^ id_8999, 7) ^ id_9089);
            }

            String[] var9 = id_9090(new String(var7));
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

    private static Cls_769 id_4803(Moondlc var0) {
        int var1 = -1062094484;
        var1 = Integer.rotateLeft(var1 * -272908333, 22) ^ 2080802617;
        int var2 = var1 ^ 1326328193;
        if ((var2 ^ var1) != 1326328193) {
            int var10000 = (-1883270931 ^ var1) - 1385444621;
        }

        return var0.getFriendManager();
    }

    private static int id_9091(Color var0) {
        int var1 = 890470840;
        var1 = Integer.rotateLeft(var1 * -1341769035, 21) ^ 1181961000;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 18);
        int var2 = var1 ^ 997621084;
        if ((var2 ^ var1) != 997621084) {
            int var10000 = (241564900 ^ var1) - 1392874613;
        }

        return var0.getRed();
    }

    private boolean id_9092(class_1309 var1) {
        try {
            int var5 = 1411241916;
            var5 = Integer.rotateLeft(var5 * 762795307, 28) ^ -438115961;
            var5 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var5;
            int var6 = var5 ^ 629425189;
            if ((var6 ^ var5) != 629425189) {
                int var10000 = (1905890201 ^ var5) + -241710133;
            }

            if ((184 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var7) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            id_3413();
        }

        if (var1 == mc.field_1724) {
            return this.id_8421.id_0179();
        }

        Long var2 = (Long)this.id_1334.get(var1.method_5628());
        if (var2 != null && System.currentTimeMillis() - var2 <= (4478806096749152421L ^ 4478806096749150561L)) {
            return true;
        }

        Long var3 = (Long)this.id_0334.get(var1.method_5628());
        if (var3 != null && System.currentTimeMillis() - var3 <= (6681464423073380799L ^ 6681464423073378427L)) {
            return true;
        }

        class_1309 var4 = var1.method_6065();
        if (var4 == null) {
            var4 = var1.method_6124();
        }

        if (var4 == mc.field_1724) {
            return true;
        } else {
            return this.id_9078.id_0179() && id_3543(this, var4) ? true : this.id_9078.id_0179() && id_9093(this, var1);
        }
    }

    private boolean id_9080() {
        int var1 = -2123073678;
        var1 = Integer.rotateLeft(var1 * -64550807, 6) ^ -2119861013;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1034272149;
        if ((var2 ^ var1) != -1034272149) {
            int var10000 = (1127101721 ^ var1) + 143650235;
        }

        return !this.id_3379.id_0328();
    }

    private boolean id_7206(class_1297 var1) {
        int var3 = 17243787;
        var3 = Integer.rotateLeft(var3 * -344926345, 15) ^ -942833545;
        var3 = System.identityHashCode(this) ^ var3;
        int var4 = var3 ^ -694812108;
        if ((var4 ^ var3) != -694812108) {
            int var10000 = (-678355777 ^ var3) + 1780965164;
        }

        return var1 instanceof class_1657 var2 && id_9094(id_4803(Moondlc.getInstance()), id_9095(var2).getName());
    }

    private boolean id_7162(class_1309 var1) {
        int var7 = -1649800793;
        var7 = Integer.rotateLeft(var7 * -1641616129, 21) ^ -854260749;
        var7 = Integer.rotateLeft(System.identityHashCode(this) ^ var7, 5);
        var7 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var7;
        int var8 = var7 ^ -877453108;
        if ((var8 ^ var7) != -877453108) {
            int var10000 = (1444489579 ^ var7) - 999547285;
        }

        if (id_9096()) {
            throw null;
        }

        long var2 = System.currentTimeMillis();

        for (Entry<Integer, Long> var5 : this.id_9081.entrySet()) {
            if (var2 - (Long)var5.getValue() <= (-8107160781740755384L ^ -8107160781740753012L)) {
                class_1297 var6 = mc.field_1687 != null ? id_9097(mc.field_1687, (Integer)var5.getKey()) : null;
                if (this.id_7206(var6) && var6.method_5858(var1) <= id_9098(896734588044563792L ^ 5494909807589840208L)) {
                    return true;
                }
            }
        }

        return false;
    }

    private void id_9083(Cls_048 var1) {
        int var4 = 1093532265;
        var4 = Integer.rotateLeft(var4 * 1272882187, 10) ^ 1828023697;
        var4 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var4;
        int var5 = var4 ^ -1696216613;
        if ((var5 ^ var4) != -1696216613) {
            int var10000 = (-607636558 ^ var4) + -635659478;
        }

        if (var1.id_0453() instanceof class_1309 var2 && var2 != mc.field_1724) {
            this.id_1334.put(var2.method_5628(), System.currentTimeMillis());
        }
    }

    private void id_8411(Cls_024 var1) {
        try {
            int var11 = -524963049;
            var11 = Integer.rotateLeft(var11 * 255594183, 24) ^ 916468207;
            var11 = System.identityHashCode(this) ^ var11;
            int var12 = var11 ^ -483270576;
            if ((var12 ^ var11) != -483270576) {
                int var10000 = (59003719 ^ var11) + 1112447952;
            }

            if ((154 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var13) {
            throw null;
        }

        if (mc.field_1724 != null && mc.field_1687 != null) {
            long var2 = System.currentTimeMillis();
            this.id_1334.entrySet().removeIf(var -> id_9099(var2, var));
            this.id_0334.entrySet().removeIf(var -> id_9100(var2, var));
            this.id_9081.entrySet().removeIf(var -> id_9101(var2, var));

            for (class_1297 var5 : mc.field_1687.method_18112()) {
                if (var5 instanceof class_1309 var6
                    && !(var5.method_5858(mc.field_1724) > Double.longBitsToDouble(2926624697154116895L ^ 7565895263299149087L))) {
                    int var7 = var5.method_5628();
                    float var8 = var6.method_6032();
                    Float var9 = this.TimerModule.put(var7, var8);
                    if (var9 != null) {
                        float var10 = var9 - var8;
                        if (!(var10 <= 0.0F) && this.id_9092(var6)) {
                            this.id_3569(var6, var10);
                        }
                    }
                }
            }

            this.id_7598.removeIf(var -> id_8015(var2, var));
        } else {
            this.id_7014();
        }
    }

    private void id_9086(Cls_021 var1) {
        int var14 = -1732270571;
        var14 = Integer.rotateLeft(var14 * -857980697, 23) ^ -670538427;
        var14 = Integer.rotateLeft(System.identityHashCode(this) ^ var14, 10);
        int var15 = var14 ^ -1610621162;
        if ((var15 ^ var14) != -1610621162) {
            int var10000 = (121665795 ^ var14) - -1805873809;
        }

        if (mc.field_1724 != null && mc.field_1687 != null && !this.id_7598.isEmpty()) {
            long var2 = System.currentTimeMillis();
            Iterator var4 = this.id_7598.iterator();

            while (var4.hasNext()) {
                Cls_824 var5 = (Cls_824)var4.next();
                float var6 = class_3532.method_15363((float)(var2 - var5.id_9102) / (float)var5.id_0075, 0.0F, 1.0F);
                if (var6 >= 1.0F) {
                    var4.remove();
                } else {
                    class_243 var7 = var5.id_9103.method_1031(0.0, var6 * Double.longBitsToDouble(5323438961178329186L ^ 8503145871382927864L), 0.0);
                    Vector2f var8 = Cls_602.FlameHandsModule(var7);
                    if (var8.x != Float.intBitsToFloat(Integer.rotateLeft(1277757518 ^ -1812531279, 2))
                        && var8.y != Float.intBitsToFloat(1141894191 + 997200848)) {
                        float var9 = 1.0F - var6;
                        float var10 = this.id_9077.id_0175() * (1.0F + (1.0F - var6) * Float.intBitsToFloat(218788819 - -820727484));
                        float var11 = Float.intBitsToFloat(439346434 - -651172606) * var10;
                        Color var12 = this.id_7550(this.id_9104(var5.id_9105), Math.round(Float.intBitsToFloat(1628287989 ^ 577942517) * var9));
                        float var13 = Cls_121.id_1879.id_1795(var5.id_9106, var11);
                        var1.id_0821().method_51448().method_22903();
                        var1.id_0821().method_51448().method_46416(var8.x, var8.y, 0.0F);
                        Cls_121.id_1879.id_1789(var1.id_0821().method_51448(), var5.id_9106, -var13 / 2.0F, 0.0F, var11, var12, 0.0F);
                        var1.id_0821().method_51448().method_22909();
                    }
                }
            }
        }
    }

    private void id_9085(Cls_261 var1) {
        int var4 = 1999289548;
        var4 = Integer.rotateLeft(var4 * -287948309, 25) ^ 1028196778;
        var4 = Integer.rotateRight(System.identityHashCode(this) ^ var4, 5);
        int var5 = var4 ^ 571689677;
        if ((var5 ^ var4) != 571689677) {
            int var10000 = (1429861889 ^ var4) + 872154762;
        }

        if (mc.field_1724 != null && mc.field_1687 != null) {
            if (var1.id_1704() instanceof class_8143 var6) {
                class_1297 var9 = var6.method_49071(mc.field_1687).method_5529();
                if (var9 == mc.field_1724 || this.id_7206(var9) || var6.comp_1267() == mc.field_1724.method_5628()) {
                    this.id_0334.put(var6.comp_1267(), System.currentTimeMillis());
                }
            } else {
                if (var1.id_1704() instanceof class_2616 var2 && (var2.method_11267() == 0 || var2.method_11267() == 3)) {
                    class_1297 var8 = mc.field_1687.method_8469(var2.method_11269());
                    if (this.id_7206(var8)) {
                        this.id_9081.put(var2.method_11269(), System.currentTimeMillis());
                    }
                }
            }
        }
    }

    private void id_3569(class_1309 var1, float var2) {
        double var5 = 0.0;
        double var7 = 0.0;
        double var9 = 0.0;
        int var13 = 0;
        int var11 = -523818359;
        var11 = Integer.rotateLeft(var11 * -1907553015, 3) ^ 790148180;
        var11 = System.identityHashCode(this) ^ var11;
        int var12 = var11 - 1487991505;

        while (true) {
            var13 = var11 - var12;
            if (var13 > -766841414) {
                if (var13 > 672353940) {
                    if (var13 > 1446282329) {
                        if (var13 == 1487991505) {
                            int var42 = Integer.rotateRight(-723818842 ^ var11, 13) - -890303147;
                            if (!id_9107()) {
                                var12 = var11 - 1199904606 ^ -1635031276 ^ -1635031276;
                                var42 = Integer.rotateRight(-1807390269 ^ var11, 5) + -121279016;
                                var12 = Integer.reverse(Integer.reverse(var11 - -1401758371));
                                var13 += 4;
                            } else {
                                var42 = (int)(1137193724716892316L ^ var11 ^ -4457145637005184447L);
                                var12 = (int)(var11 - 1446282329 ^ 4744916853273145262L ^ 4744916853273145262L);
                                var13 += 2;
                            }
                            continue;
                        }

                        if (var13 == 1537123345) {
                            int var40 = Integer.rotateLeft(-1209385307 ^ var11, 9) - 1237005622;
                            var40 = (int)(8455667283565800271L ^ var11 ^ -2575914838396418208L);

                            try {
                                var13++;
                                if ((-8768055065538015663L ^ var11 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var12 = var11 - 1487991505;
                            } catch (IllegalArgumentException var14) {
                                var12 = (int)(var11 - 1487991505 ^ 8027141696870306684L ^ 8027141696870306684L);
                            }

                            var13 -= 3;
                            continue;
                        }

                        int var10000 = (Integer.rotateRight(159267507 ^ var11, 4) + 715569896) * 159267507;
                    } else {
                        if (var13 == 1331415349) {
                            int var47 = (Integer.rotateRight(-1480636298 ^ var11, 7) - 1418159493) * -1480636297;
                            var47 = (int)(3450930564413082306L ^ var11 ^ -6101880028643724775L);
                            var12 = var11 - 1870882258 + 78256371 - 78256371;
                            var47 = (int)(8052875120126286522L ^ var11 ^ -2021487478227897774L);
                            var12 = (int)(var11 - 1487991505 ^ 485691161780136255L ^ 485691161780136255L);
                            var13++;
                            continue;
                        }

                        if (var13 == 1446282329) {
                            int var46 = Integer.rotateRight(-1016595730 ^ var11, 11) - -1376452083;
                            throw null;
                        }

                        int var45 = Integer.rotateRight(1886816939 ^ var11, 17) + -1564972560;
                    }
                } else {
                    if (var13 == -647707120) {
                        int var55 = (Integer.rotateRight(-854483266 ^ var11, 12) - -645932995) * -854483265;
                        var12 = (int)(var11 - 1779672751 ^ 1168158250453275428L ^ 1168158250453275428L);
                        var55 = (Integer.rotateRight(-121087918 ^ var11, 18) + 614486313) * -121087917;
                        var12 = (int)(var11 - 1487991505 ^ 438058950987225449L ^ 438058950987225449L);
                        var13--;
                        continue;
                    }

                    if (var13 == 620090552) {
                        int var53 = (Integer.rotateRight(877231038 ^ var11, 9) - 1497602877) * 877231039;
                        var12 = (int)(var11 - 1487991505 ^ -8862535364674633338L ^ -8862535364674633338L);
                        var53 = (Integer.rotateLeft(138745332 ^ var11, 4) - 79382471) * 138745333;
                        var13 -= 5;
                        continue;
                    }

                    int var50 = (Integer.rotateRight(-1269304902 ^ var11, 9) + -620501823) * -1269304901;
                    if (var13 == 672353940) {
                        var50 = Integer.rotateRight(-1373972377 ^ var11, 8) - 429773748;
                        var12 = Integer.reverse(Integer.reverse(var11 - 1128175427));
                        var50 = (Integer.rotateRight(-1814086606 ^ var11, 5) + -328865463) * -1814086605;
                        var12 = Integer.reverse(Integer.reverse(var11 - 1487991505));
                        continue;
                    }
                }
            } else if (var13 > -1858587176) {
                if (var13 == -1401758371) {
                    int var64 = Integer.rotateRight(-2060323957 ^ var11, 3) + 627711248;
                    String var3 = id_9108(BigDecimal.valueOf(var2), 1, RoundingMode.HALF_UP).toPlainString();
                    ThreadLocalRandom var4 = ThreadLocalRandom.current();
                    var5 = var1.method_23317()
                        + var4.nextDouble(
                            id_8923(1675621634011804910L ^ -6300253306061343506L), Double.longBitsToDouble(7975468166938697218L ^ 5872287140956675586L)
                        );
                    var7 = id_9109(var1).field_1322
                        + var1.method_17682() * Double.longBitsToDouble(732531106418483773L ^ 3875820420708942314L)
                        + var4.nextDouble(
                            Double.longBitsToDouble(-1513597754070247840L ^ 6149391810042646522L),
                            Double.longBitsToDouble(3463933911716125863L ^ 1129530338926772767L)
                        );
                    var9 = var1.method_23321()
                        + var4.nextDouble(
                            Double.longBitsToDouble(-5410330074602648408L ^ 809141010796006568L),
                            Double.longBitsToDouble(533827341844668957L ^ 4087167447839990301L)
                        );
                    this.id_7598.add(new Cls_824(var1, var3, var2, new class_243(var5, var7, var9), System.currentTimeMillis(), Math.round(id_9110(this.Cls_138))));
                    return;
                }

                if (var13 == -869116373) {
                    int var62 = Integer.rotateLeft(1918322917 ^ var11, 17) - -588287242;
                    var62 = (int)(-5699895937311904945L ^ var11 ^ 3512951857808460826L);
                    var12 = var11 - 1487991505;
                    continue;
                }

                int var57 = Integer.rotateLeft(1607897344 ^ var11, 14) + -1621545413;
                if (var13 == -766841414) {
                    var57 = Integer.rotateLeft(-1351010419 ^ var11, 8) - 1141594446;
                    var57 = (int)(7911586152267967311L ^ var11 ^ -3598231953809508794L);
                    var12 = Integer.reverse(Integer.reverse(var11 - -1034891738));
                    var57 = Integer.rotateLeft(2004530124 ^ var11, 17) - 2084136175;
                    var12 = var11 - 1487991505 + -1564056745 - -1564056745;
                    var57 = Integer.rotateRight(-1997619253 ^ var11, 4) + -1723410224;
                    var13 += 2;
                    continue;
                }
            } else {
                if (var13 == -2003116688) {
                    int var75 = Integer.rotateRight(2086288966 ^ var11, 18) - 323692981;
                    var12 = Integer.reverse(Integer.reverse(var11 - -604212837));
                    var75 = (Integer.rotateRight(-1189838050 ^ var11, 10) - 1842970589) * -1189838049;

                    try {
                        var13 += 5;
                        var12 = Integer.reverse(Integer.reverse(var11 - 1487991505));
                    } catch (UnsupportedOperationException var15) {
                        var12 = var11 - 1487991505;
                    }
                    continue;
                }

                if (var13 == -1906786701) {
                    int var71 = (Integer.rotateLeft(-493492195 ^ var11, 15) - 1954855614) * -493492195;
                    var71 = (int)(2316897637226572623L ^ var11 ^ 8156163073627516319L);
                    var71 = (int)(5824498060316519635L ^ var11 ^ 8156155881516502136L);
                    var12 = Integer.reverse(Integer.reverse(var11 - -2067373837));
                    var71 = (int)(4116159830347450346L ^ var11 ^ -1266195816910692370L);
                    var12 = var11 - 1487991505 ^ -1636342479 ^ -1636342479;
                    var13 += 4;
                    continue;
                }

                if (var13 == -1858587176) {
                    int var67 = Integer.rotateLeft(340238797 ^ var11, 5) - 2030712590;
                    var67 = (int)(-2957440056164029617L ^ var11 ^ -2121051276032081861L);
                    var12 = (int)(var11 - -1413032494 ^ -6022470371798138713L ^ -6022470371798138713L);
                    var67 = (Integer.rotateRight(-620237733 ^ var11, 14) + -1974256064) * -620237733;
                    var12 = var11 - 1487991505;
                    var67 = (Integer.rotateRight(-1561671365 ^ var11, 7) + -1093927584) * -1561671365;
                    var13 -= 4;
                    continue;
                }
            }

            int var65 = Integer.rotateLeft(-1941000279 ^ var11, 4) + 31777970;
            var65 = (int)(5691425764924517199L ^ var11 ^ -119201241665818583L);
            var12 = var11 - 1487991505 + -2005505687 - -2005505687;
        }
    }

    private Color id_9104(float var1) {
        Color var2 = null;
        int var5 = 0;
        int var3 = -922982186;
        var3 = Integer.rotateLeft(var3 * 1653606611, 8) ^ 796712998;
        var3 = Float.floatToIntBits(var1) ^ var3;
        int var4 = (int)(var3 ^ 1893302497 ^ -5159334373191242327L ^ -5159334373191242327L);

        while (true) {
            var5 = var4 ^ var3;
            switch (var5 & 15) {
                case 0:
                    if (var5 == 1253381680) {
                        int var124 = Integer.rotateRight(1059455686 ^ var3, 10) - -1443367627;
                        Cls_834.id_0022();

                        try {
                            var5--;
                            var4 = (var3 ^ -357933434) + 1193259079 - 1193259079;
                        } catch (ArithmeticException var18) {
                            var4 = Integer.reverse(Integer.reverse(var3 ^ -357933434));
                        }

                        var5++;
                        continue;
                    }
                    break;
                case 1:
                    if (var5 == 451612769) {
                        int var122 = (Integer.rotateRight(1524731230 ^ var3, 14) - 95272349) * 1524731231;

                        try {
                            var5++;
                            var4 = Integer.reverse(Integer.reverse(var3 ^ 1893302497));
                        } catch (NoSuchElementException var10) {
                            var4 = (int)(var3 ^ 1893302497 ^ -4528380336691613960L ^ -4528380336691613960L);
                        }
                        continue;
                    }

                    if (var5 == 1153720289) {
                        int var120 = Integer.rotateRight(-1484779637 ^ var3, 7) + 1289715984;
                        var4 = var3 ^ -214373725 ^ -1189854369 ^ -1189854369;
                        var120 = (Integer.rotateRight(1602859507 ^ var3, 14) + -1777718360) * 1602859507;

                        try {
                            var5 += 3;
                            if ((-6414774142386869885L ^ var3 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var4 = var3 ^ 1893302497 ^ 1112702993 ^ 1112702993;
                        } catch (ArithmeticException var7) {
                            var4 = var3 ^ 1893302497 ^ 121358177 ^ 121358177;
                        }

                        var5 -= 3;
                        continue;
                    }

                    if (var5 == 1893302497) {
                        int var117 = (Integer.rotateLeft(1864235741 ^ var3, 16) - 2029977598) * 1864235741;
                        var117 = (int)(-5931428862505981105L ^ var3 ^ 6102521643546506895L);
                        if (id_9111()) {
                            var4 = var3 ^ -357933434 ^ -1618090074 ^ -1618090074;
                        } else {
                            var4 = var3 ^ 1253381680;
                            var117 = Integer.rotateLeft(-1862781020 ^ var3, 5) - -1838392297;
                        }
                        continue;
                    }

                    if (var5 == -1934256079) {
                        int var116 = Integer.rotateRight(-116085561 ^ var3, 18) - 769559380;

                        try {
                            var5 += 3;
                            var4 = (int)(var3 ^ 1893302497 ^ 832912575466016769L ^ 832912575466016769L);
                        } catch (IllegalStateException var8) {
                            var4 = Integer.reverse(Integer.reverse(var3 ^ 1893302497));
                        }

                        var5 += 5;
                        continue;
                    }
                    break;
                case 2:
                    if (var5 == -66706014) {
                        int var113 = Integer.rotateLeft(1158681964 ^ var3, 11) - 1632646991;
                        var4 = var3 ^ -2123587744;
                        var113 = Integer.rotateLeft(-2136399227 ^ var3, 3) - -1730622122;
                        var113 = (int)(4763555753444567887L ^ var3 ^ -2017468484602484250L);
                        var4 = var3 ^ 1893302497 ^ 1940802533 ^ 1940802533;
                        var5 += 4;
                        continue;
                    }

                    if (var5 == -756521902) {
                        int var110 = Integer.rotateLeft(-319248915 ^ var3, 16) - -1233537298;
                        var110 = (int)(3335491462670641999L ^ var3 ^ -1526576125219049147L);
                        if (!(var1 >= 1.0F)) {
                            var110 = (int)(-8460607635752068089L ^ var3 ^ 4119705860918786298L);
                            var4 = var3 ^ -1478334401 ^ -736188056 ^ -736188056;
                            var5 -= 5;
                        } else {
                            try {
                                var5++;
                                if ((-5965018151059840337L ^ var3 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var4 = (var3 ^ 450580863) + 1068070392 - 1068070392;
                            } catch (UnsupportedOperationException var19) {
                                var4 = var3 ^ 450580863;
                            }

                            var5 -= 3;
                        }
                        continue;
                    }
                    break;
                case 3:
                    if (var5 == 2075773171) {
                        int var107 = Integer.rotateRight(518162446 ^ var3, 6) - -1043588883;
                        var4 = Integer.reverse(Integer.reverse(var3 ^ -671577182));
                        var107 = (Integer.rotateLeft(903897661 ^ var3, 9) - -1970699106) * 903897661;
                        var107 = (int)(-625213097210746033L ^ var3 ^ 7309486343681753972L);

                        try {
                            var4 = Integer.reverse(Integer.reverse(var3 ^ 1893302497));
                        } catch (IllegalArgumentException var12) {
                            var4 = var3 ^ 1893302497;
                        }

                        var5 += 5;
                        continue;
                    }
                    break;
                case 4:
                    if (var5 == -2049129868) {
                        int var106 = Integer.rotateRight(424084299 ^ var3, 6) + 334955856;
                        var2 = new Color(812130456 + -812152472, true);

                        try {
                            var5 -= 4;
                            var4 = (var3 ^ 1825840517) + 1742871919 - 1742871919;
                        } catch (UnsupportedOperationException var14) {
                            var4 = (int)(var3 ^ 1825840517 ^ -5345741035515732637L ^ -5345741035515732637L);
                        }
                        continue;
                    }
                    break;
                case 5:
                    if (var5 == 1825840517) {
                        return var2;
                    }

                    if (var5 == 134384597) {
                        int var103 = (Integer.rotateLeft(-1334593963 ^ var3, 9) - 1650504582) * -1334593963;
                        var103 = (int)(8268917226452872015L ^ var3 ^ -3629757151201114029L);
                        var103 = (int)(-8823951228290365829L ^ var3 ^ -916719533487511865L);
                        var4 = var3 ^ 1893302497 ^ -1723595133 ^ -1723595133;
                        var5 -= 2;
                        continue;
                    }

                    int var101 = (Integer.rotateLeft(501091481 ^ var3, 6) + -1572788798) * 501091481;
                    var101 = (int)(-2347322479840269489L ^ var3 ^ -5172240023575588088L);
                    break;
                case 6:
                    if (var5 == -357933434) {
                        int var98 = Integer.rotateLeft(-565037332 ^ var3, 14) - -263043633;
                        if (!this.id_3379.id_0328()) {
                            var98 = (int)(-34849515002085290L ^ var3 ^ -7176143119723113767L);
                            var4 = (int)(var3 ^ -2129138645 ^ -2171031470045784158L ^ -2171031470045784158L);
                            var98 = (int)(-7014778378199105726L ^ var3 ^ -214213452298547044L);
                            var4 = (int)(var3 ^ -1150517827 ^ 7568964247593486712L ^ 7568964247593486712L);
                            var5++;
                        } else {
                            var4 = (int)(var3 ^ -733152019 ^ -7257690247846004823L ^ -7257690247846004823L);
                            var5 += 5;
                        }
                        continue;
                    }

                    if (var5 == -481189434) {
                        int var95 = Integer.rotateLeft(-1021635995 ^ var3, 11) - -1532700298;
                        var95 = (int)(119833951913438031L ^ var3 ^ -8808896722677158270L);
                        var4 = (var3 ^ 1063031119) + 1666329700 - 1666329700;
                        var95 = Integer.rotateRight(-1323869658 ^ var3, 9) - 1982958037;

                        try {
                            var4 = var3 ^ 1893302497 ^ 1890525981 ^ 1890525981;
                        } catch (UnsupportedOperationException var11) {
                            var4 = var3 ^ 1893302497;
                        }

                        var5 -= 4;
                        continue;
                    }
                    break;
                case 8:
                    if (var5 == -217255112) {
                        int var92 = (Integer.rotateRight(274328982 ^ var3, 5) - -12491675) * 274328983;
                        var92 = (int)(866372899417207870L ^ var3 ^ 1040170025624516058L);
                        var4 = var3 ^ 1041036654;
                        var92 = (int)(-1963317769494529720L ^ var3 ^ 3799028805473297488L);
                        var4 = (var3 ^ 1893302497) + -602609141 - -602609141;
                        var5 += 4;
                        continue;
                    }

                    if (var5 == -1789359512) {
                        int var90 = (Integer.rotateRight(1829233019 ^ var3, 16) + 944893216) * 1829233019;
                        var90 = (int)(7516766673170986969L ^ var3 ^ 3142851733761654128L);
                        var4 = var3 ^ 1893302497 ^ -156965869 ^ -156965869;
                        continue;
                    }

                    int var89 = Integer.rotateLeft(-1652858880 ^ var3, 6) + 374226747;
                    break;
                case 9:
                    if (var5 == 128883577) {
                        int var86 = Integer.rotateRight(1431018251 ^ var3, 13) + 1485137296;
                        var86 = (int)(-5477363464920171136L ^ var3 ^ 41961512656882217L);
                        var4 = (var3 ^ 1355657015) + -905695628 - -905695628;
                        var86 = (int)(5545899944883381240L ^ var3 ^ 21200715508036668L);
                        var4 = (int)(var3 ^ 1893302497 ^ -7456917645492285981L ^ -7456917645492285981L);
                        continue;
                    }
                    break;
                case 11:
                    if (var5 == 726867723) {
                        int var84 = Integer.rotateLeft(-1108421971 ^ var3, 10) - 71901742;
                        var84 = (int)(9177347099259628367L ^ var3 ^ 310892522748072809L);
                        Cls_834.id_0022();

                        try {
                            var5 += 2;
                            if ((-7947394407154259971L ^ var3 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var4 = Integer.reverse(Integer.reverse(var3 ^ -357933434));
                        } catch (IllegalArgumentException var17) {
                            var4 = (int)(var3 ^ -357933434 ^ 4552419315839379753L ^ 4552419315839379753L);
                        }

                        var5 -= 4;
                        continue;
                    }
                    break;
                case 12:
                    if (var5 == 1233086252) {
                        int var79 = Integer.rotateLeft(1844436104 ^ var3, 16) + 1416188851;
                        var4 = var3 ^ -1349091889 ^ 1714522615 ^ 1714522615;
                        var79 = (Integer.rotateLeft(1489896089 ^ var3, 14) + -984617022) * 1489896089;
                        var79 = (int)(-7314781873713648817L ^ var3 ^ -6613391904334112472L);
                        var4 = (var3 ^ -519657774) + 1416221891 - 1416221891;
                        var79 = Integer.rotateLeft(151586829 ^ var3, 4) - 477468878;
                        var79 = (int)(-3766233937608381617L ^ var3 ^ -5687902180909499738L);
                        var4 = var3 ^ 1893302497;
                        var5 -= 3;
                        continue;
                    }
                    break;
                case 13:
                    if (var5 == -733152019) {
                        int var76 = Integer.rotateRight(1656093926 ^ var3, 15) - -127451371;
                        var2 = new Color(id_9112(this.id_8546).Cls_623(), true);
                        var4 = var3 ^ 1825840517 ^ 1379130974 ^ 1379130974;
                        var76 = (Integer.rotateLeft(1173350101 ^ var3, 11) - 2087359238) * 1173350101;
                        var76 = (int)(-8692711543817311409L ^ var3 ^ 7827400300829385579L);
                        var5 += 4;
                        continue;
                    }

                    if (var5 == -1150517827) {
                        int var74 = (Integer.rotateRight(-1990974762 ^ var3, 4) - -1517431003) * -1990974761;
                        if (!(var1 >= Float.intBitsToFloat(Integer.reverse(-876621669) ^ -1716781613))) {
                            try {
                                var4 = (int)(var3 ^ -1825535025 ^ 2288750297669628734L ^ 2288750297669628734L);
                            } catch (NoSuchElementException var15) {
                                var4 = Integer.reverse(Integer.reverse(var3 ^ -1825535025));
                            }

                            var5 -= 5;
                        } else {
                            var4 = var3 ^ -390693431;
                            var74 = Integer.rotateRight(-930721493 ^ var3, 12) + 1285649264;
                            var4 = var3 ^ -1989015762;
                            var5 += 2;
                        }
                        continue;
                    }

                    if (var5 == 206840221) {
                        int var71 = (Integer.rotateRight(1604653430 ^ var3, 14) - -1722106747) * 1604653431;
                        var4 = var3 ^ 821648504 ^ -1687979492 ^ -1687979492;
                        var71 = Integer.rotateLeft(1180593345 ^ var3, 11) + -1983067494;
                        var71 = (int)(-8868499177943536817L ^ var3 ^ 8685336029843465224L);
                        var4 = var3 ^ 1893302497;
                        var5 -= 4;
                        continue;
                    }
                    break;
                case 14:
                    if (var5 == -1989015762) {
                        int var69 = (Integer.rotateLeft(-366357027 ^ var3, 16) - 1601078526) * -366357027;
                        var69 = (int)(2926068585578425167L ^ var3 ^ 770259684739906791L);
                        var2 = new Color(Integer.reverse(1100437598) ^ -2048545338, true);

                        try {
                            var5 -= 5;
                            if ((4600449790915002429L ^ var3 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var4 = var3 ^ 1825840517 ^ 1241292206 ^ 1241292206;
                        } catch (UnsupportedOperationException var13) {
                            var4 = var3 ^ 1825840517;
                        }

                        var5 += 2;
                        continue;
                    }
                    break;
                case 15:
                    if (var5 == -1478334401) {
                        int var67 = Integer.rotateLeft(-1492568796 ^ var3, 7) - 1048252055;
                        var2 = new Color(774060856 + -785202147, true);
                        var4 = Integer.reverse(Integer.reverse(var3 ^ -2047088301));
                        var67 = Integer.rotateRight(-1440146237 ^ var3, 8) + -1621615912;
                        var4 = var3 ^ 1825840517 ^ -1446138065 ^ -1446138065;
                        var5++;
                        continue;
                    }

                    if (var5 == 909426879) {
                        int var66 = (Integer.rotateRight(611086839 ^ var3, 7) - 1837067300) * 611086839;

                        try {
                            var5--;
                            if ((-7234985252895679983L ^ var3 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var4 = var3 ^ 1893302497;
                        } catch (UnsupportedOperationException var9) {
                            var4 = var3 ^ 1893302497;
                        }

                        var5 += 3;
                        continue;
                    }

                    int var10000 = (Integer.rotateLeft(-578979976 ^ var3, 14) + -695265597) * -578979975;
                    if (var5 == -1825535025) {
                        var10000 = Integer.rotateLeft(1342948385 ^ var3, 13) + -1245028550;
                        var10000 = (int)(-7874145804320707761L ^ var3 ^ 2974771702337669283L);
                        if (var1 >= Float.intBitsToFloat(Integer.reverse(-312305217) ^ -1109834057)) {
                            var4 = (var3 ^ 668919089) + -1093776924 - -1093776924;
                            var10000 = (Integer.rotateLeft(-804665412 ^ var3, 13) - 898420479) * -804665411;
                            var4 = var3 ^ -2049129868 ^ -1614019331 ^ -1614019331;
                            var5 += 5;
                        } else {
                            try {
                                var5 += 3;
                                var4 = var3 ^ -756521902 ^ 1399514582 ^ 1399514582;
                            } catch (UnsupportedOperationException var16) {
                                var4 = Integer.reverse(Integer.reverse(var3 ^ -756521902));
                            }
                        }
                        continue;
                    }

                    if (var5 == 450580863) {
                        var10000 = Integer.rotateLeft(-1926382304 ^ var3, 4) + 484935195;
                        var2 = new Color(787019168 + -787019339, true);

                        try {
                            var5 += 5;
                            if ((-1635180190420812773L ^ var3 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var4 = var3 ^ 1825840517;
                        } catch (IllegalStateException var6) {
                            var4 = (int)(var3 ^ 1825840517 ^ 1366835887384159142L ^ 1366835887384159142L);
                        }
                        continue;
                    }
            }

            int var123 = Integer.rotateLeft(-1314204728 ^ var3, 9) + -2012396429;
            var4 = (int)(var3 ^ 1893302497 ^ 8173975491664196119L ^ 8173975491664196119L);
        }
    }

    private Color id_7550(Color var1, int var2) {
        try {
            int var3 = -710921877;
            var3 = Integer.rotateLeft(var3 * -1873568475, 4) ^ -888779037;
            var3 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var3;
            var3 = Integer.rotateRight(var2 ^ var3, 10);
            int var4 = var3 ^ 1816787085;
            if ((var4 ^ var3) != 1816787085) {
                int var10000 = (-1175860762 ^ var3) - -1437998135;
            }

            if ((278 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        if (!id_5537()) {
            id_5798();
            throw null;
        } else {
            return new Color(id_9091(var1), var1.getGreen(), var1.getBlue(), class_3532.method_15340(var2, 0, Integer.reverse(380006858) ^ 1401841047));
        }
    }

    private static void id_5798() {
        int var0 = -490902356;
        var0 = Integer.rotateLeft(var0 * -1856521731, 28) ^ -1204467165;
        int var1 = var0 ^ -5134401;
        if ((var1 ^ var0) != -5134401) {
            int var10000 = (487377683 ^ var0) - -399025155;
        }

        Cls_834.id_0022();
    }

    private static double id_8923(long var0) {
        int var2 = 880656135;
        var2 = Integer.rotateLeft(var2 * -1325956857, 27) ^ 1555106880;
        int var3 = var2 ^ -59614347;
        if ((var3 ^ var2) != -59614347) {
            int var10000 = (-938482574 ^ var2) - 1068473985;
        }

        return Double.longBitsToDouble(var0);
    }

    private static BigDecimal id_9108(BigDecimal var0, int var1, RoundingMode var2) {
        int var3 = 515580068;
        var3 = Integer.rotateLeft(var3 * 1977929639, 20) ^ -2039870384;
        var3 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var3;
        int var4 = var3 ^ 2113782790;
        if ((var4 ^ var3) != 2113782790) {
            int var10000 = (1665590434 ^ var3) + -1594822072;
        }

        return var0.setScale(var1, var2);
    }

    private static class_238 id_9109(class_1309 var0) {
        int var1 = 556009599;
        var1 = Integer.rotateLeft(var1 * 1066138913, 15) ^ -701075568;
        int var2 = var1 ^ -977384252;
        if ((var2 ^ var1) != -977384252) {
            int var10000 = (-459651909 ^ var1) + -1490677494;
        }

        return var0.method_5829();
    }

    private static boolean id_9111() {
        int var0 = -1612511816;
        var0 = Integer.rotateLeft(var0 * -42572251, 28) ^ 1103592630;
        int var1 = var0 ^ -801589247;
        if ((var1 ^ var0) != -801589247) {
            int var10000 = (1339801017 ^ var0) - 605999130;
        }

        return Cls_834.id_0021();
    }

    private static boolean id_9100(long var0, Entry var2) {
        try {
            int var3 = -1249101444;
            var3 = Integer.rotateLeft(var3 * 649719387, 13) ^ 171532687;
            var3 = Integer.rotateRight((int)var0 ^ var3, 12);
            int var4 = var3 ^ -1607069780;
            if ((var4 ^ var3) != -1607069780) {
                int var10000 = (364525264 ^ var3) - 2122066788;
            }

            if ((844 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        int var8 = var0 - (Long)var2.getValue() > (5019990843970283741L ^ 5019990843970281753L) ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var8 ^= 61087;
        }

        return var8 != 0;
    }

    private static boolean id_9096() {
        int var0 = -1675489918;
        var0 = Integer.rotateLeft(var0 * -287821109, 17) ^ 1869429274;
        int var1 = var0 ^ -712815181;
        if ((var1 ^ var0) != -712815181) {
            int var10000 = (1235304497 ^ var0) - 598039054;
        }

        return Cls_834.id_0025();
    }

    private static class_1297 id_9097(class_638 var0, int var1) {
        int var2 = 869735289;
        var2 = Integer.rotateLeft(var2 * 1426756521, 27) ^ 188803974;
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 17);
        int var3 = var2 ^ 544169277;
        if ((var3 ^ var2) != 544169277) {
            int var10000 = (330843716 ^ var2) - 860394656;
        }

        return var0.method_8469(var1);
    }

    private static boolean id_5537() {
        int var0 = 535043050;
        var0 = Integer.rotateLeft(var0 * -59520155, 13) ^ 359625991;
        int var1 = var0 ^ 1581518546;
        if ((var1 ^ var0) != 1581518546) {
            int var10000 = (1101010232 ^ var0) - 2104747439;
        }

        return Cls_834.id_0021();
    }

    private static boolean id_9093(DamageMarkersModule var0, class_1309 var1) {
        int var2 = id_6591.id_9113(-684100140);
        int var3 = var2 ^ -963646278;
        if ((var3 ^ var2) != -963646278) {
            int var10000 = Integer.rotateRight(297179502 ^ var2, 5) - 695874445;
        }

        return var0.id_7162(var1);
    }

    private static GameProfile id_9095(class_1657 var0) {
        int var1 = id_6591.id_9113(972863595);
        int var2 = var1 ^ 393762049;
        if ((var2 ^ var1) != 393762049) {
            int var10000 = Integer.rotateRight(780463466 ^ var1, 8) + -1502191855;
        }

        return var0.method_7334();
    }

    private static float id_9110(Cls_366 var0) {
        int var1 = 763839206;
        var1 = Integer.rotateLeft(var1 * 1317996567, 15) ^ -1176088702;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 9);
        int var2 = var1 ^ -1078123585;
        if ((var2 ^ var1) != -1078123585) {
            int var10000 = (-1841667751 ^ var1) - 919899312;
        }

        return var0.id_0175();
    }

    private static boolean id_3543(DamageMarkersModule var0, class_1297 var1) {
        int var2 = -1828440560;
        var2 = Integer.rotateLeft(var2 * 1126346197, 21) ^ 1130853870;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 4);
        int var3 = var2 ^ -598555175;
        if ((var3 ^ var2) != -598555175) {
            int var10000 = (1331098569 ^ var2) + -412222931;
        }

        return var0.id_7206(var1);
    }

    private static Cls_349 id_9112(Cls_208 var0) {
        int var1 = -802327638;
        var1 = Integer.rotateLeft(var1 * 790795729, 15) ^ 1612148101;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 27);
        int var2 = var1 ^ -1940816440;
        if ((var2 ^ var1) != -1940816440) {
            int var10000 = (1551634018 ^ var1) + -428319416;
        }

        return var0.id_0337();
    }

    private void id_7014() {
        try {
            int var1 = -2071558080;
            var1 = Integer.rotateLeft(var1 * -941489187, 24) ^ -1416060732;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ -665632032;
            if ((var2 ^ var1) != -665632032) {
                int var10000 = (1557514912 ^ var1) + 138025137;
            }

            if ((103 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        this.id_7598.clear();
        this.TimerModule.clear();
        this.id_1334.clear();
        this.id_0334.clear();
        this.id_9081.clear();
    }

    private static boolean id_9099(long var0, Entry var2) {
        int var3 = id_6591.id_9113(1271440980);
        var3 = Integer.rotateRight((var2 != null ? System.identityHashCode(var2) : 0) ^ var3, 17);
        int var4 = var3 ^ 2027067300;
        if ((var4 ^ var3) != 2027067300) {
            int var10000 = (Integer.rotateLeft(857354736 ^ var3, 9) + 881437515) * 857354737;
        }

        return var0 - (Long)var2.getValue() > (-5684818904982569420L ^ -5684818904982571024L);
    }

    private static boolean id_8015(long var0, Cls_824 var2) {
        int var3 = -88215492;
        var3 = Integer.rotateLeft(var3 * -473537429, 7) ^ -1008070259;
        var3 = Integer.rotateLeft((int)var0 ^ var3, 9);
        int var4 = var3 ^ 88847224;
        if ((var4 ^ var3) != 88847224) {
            int var10000 = (-638140 ^ var3) + 1704528322;
        }

        return var0 - var2.id_9102 >= var2.id_0075 || var2.JumpEffectModule.method_31481();
    }

    private static boolean id_9101(long var0, Entry var2) {
        int var3 = -1095053940;
        var3 = Integer.rotateLeft(var3 * 552257069, 22) ^ 178615044;
        var3 = Integer.rotateRight((int)var0 ^ var3, 10);
        int var4 = var3 ^ -1199986182;
        if ((var4 ^ var3) != -1199986182) {
            int var10000 = (113468534 ^ var3) + -532628829;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return var0 - (Long)var2.getValue() > (-8054078665769380498L ^ -8054078665769378646L);
    }

    private static String id_9114(String var0, int var1, int var2, int var3) {
        int var6 = -578256031;
        var6 = Integer.rotateLeft(var6 * -1784235659, 9) ^ 1609509993;
        var6 = var1 ^ var6;
        var6 = Integer.rotateLeft(var2 ^ var6, 26);
        int var7 = var6 ^ 24461252;
        if ((var7 ^ var6) != 24461252) {
            int var10000 = (-587350875 ^ var6) + 1364055064;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1281647318) + var5 ^ id_9087, 25) ^ var2 + id_9088);
        }

        return new String(var4);
    }

    private static double id_9098(long var0) {
        int var2 = -1768472315;
        var2 = Integer.rotateLeft(var2 * 1331068735, 21) ^ 943796758;
        var2 = Integer.rotateLeft((int)var0 ^ var2, 4);
        int var3 = var2 ^ -310969518;
        if ((var3 ^ var2) != -310969518) {
            int var10000 = (2078390871 ^ var2) + -1788952078;
        }

        return Double.longBitsToDouble(var0);
    }

    private static boolean id_9094(Cls_769 var0, String var1) {
        int var2 = -320304579;
        var2 = Integer.rotateLeft(var2 * -1312554009, 14) ^ 1365004463;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 12);
        int var3 = var2 ^ 519405571;
        if ((var3 ^ var2) != 519405571) {
            int var10000 = (-232977858 ^ var2) + -226166154;
        }

        return var0.id_0177(var1);
    }

    private static boolean id_9107() {
        int var0 = -1298386895;
        var0 = Integer.rotateLeft(var0 * 1876445703, 12) ^ -961242489;
        int var1 = var0 ^ 1717434660;
        if ((var1 ^ var0) != 1717434660) {
            int var10000 = (-725497579 ^ var0) - -2075921472;
        }

        return Cls_834.id_0025();
    }

    private static String[] id_9090(String var0) {
        int var5 = 1243179406;
        var5 = Integer.rotateLeft(var5 * -735143425, 12) ^ -1075491827;
        int var6 = var5 ^ 532518910;
        if ((var6 ^ var5) != 532518910) {
            int var10000 = (1436876400 ^ var5) - -782152148;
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
}
