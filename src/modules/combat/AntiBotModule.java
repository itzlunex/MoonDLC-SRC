package us.m0vy.moondlc.m0vyguard;

import com.google.common.collect.Lists;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_310;
import net.minecraft.class_7828;
import net.minecraft.class_1297.class_5529;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Anti Bot", category = ModuleCategory.id_2772, desc = "Detects fake combat bots")
public class AntiBotModule extends ModuleBase {
    public static CopyOnWriteArrayList<class_1657> id_5397;
    private static Set<UUID> id_5398 = java.util.concurrent.ConcurrentHashMap.newKeySet();
    private final Map<UUID, Integer> id_5399 = new HashMap<>();
    private final Cls_214 id_5400 = new Cls_214(this, "Remove".concat(" From World")).id_0305(false);
    private final Cls_366 id_5401 = new Cls_366(this, "Confirm Ticks").id_0154(1.0F).id_0155(Float.intBitsToFloat(-604487175 - -1697103367)).id_0156(1.0F).id_0157(2.0F);
    private final Cls_214 id_5402 = new Cls_214(this, "Armor Check").id_0305(true);
    private final Cls_255<Cls_261> id_5403 = this::id_5404;
    private final Cls_255<Cls_024> id_5405 = this::id_4729;
    private static final int id_5406 = -1787021017;
    private static final int id_5407 = -24447795;
    private static final int id_5408 = 1983417394;
    private static final int id_3569 = -511161426;
    private static final int yck722zv9 = -256097242;
    private static final int isgqjr0ea = -232037916;



    @Override
    public void nc() {
        int var1 = Cls_560.id_3272(1018264679);
        int var2 = var1 ^ -1105803510;
        if ((var2 ^ var1) != -1105803510) {
            int var10000 = Integer.rotateLeft(-2102936723 ^ var1, 3) - -693284498;
            var10000 = (int)(4617620426948143951L ^ var1 ^ -2895670411939729925L);
        }

        this.id_2615();
    }

    private static boolean id_5409(class_1657 var0) {
        int var1 = 1610918822;
        var1 = Integer.rotateLeft(var1 * -988795497, 26) ^ -1100992636;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 28);
        int var2 = var1 ^ 1842159718;
        if ((var2 ^ var1) != 1842159718) {
            int var10000 = (231312320 ^ var1) + -1409010501;
        }

        return var0.method_5805();
    }

    private void id_4729(Cls_024 var1) {
        int var4 = 0;
        int var2 = 1167393565;
        var2 = Integer.rotateLeft(var2 * 1997872523, 14) ^ -1741831239;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = (var2 ^ -825993769) + 407664887 - 407664887;

        while (true) {
            var4 = var3 ^ var2;
            switch (var4 & 7) {
                case 0:
                    if (var4 == 2100359592) {
                        int var63 = (Integer.rotateLeft(508784725 ^ var2, 6) - -1334298234) * 508784725;
                        var63 = (int)(-2530496976679277745L ^ var2 ^ 4728923757198447634L);
                        this.id_5410();
                        this.id_5293();
                        return;
                    }

                    if (var4 == 545933392) {
                        int var61 = (Integer.rotateRight(-405093665 ^ var2, 15) - 400242748) * -405093665;
                        var3 = (var2 ^ 1730793076) + -1068132479 - -1068132479;
                        var61 = Integer.rotateRight(-568599194 ^ var2, 14) - -373461355;

                        try {
                            if ((-7786040401891746085L ^ var2 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var3 = var2 ^ -825993769 ^ -1109660419 ^ -1109660419;
                        } catch (UnsupportedOperationException var7) {
                            var3 = (var2 ^ -825993769) + -1875844005 - -1875844005;
                        }

                        var4 -= 4;
                        continue;
                    }
                case 1:
                case 5:
                default:
                    break;
                case 2:
                    if (var4 == -1261588398) {
                        int var56 = Integer.rotateLeft(340940552 ^ var2, 5) + 2052466995;
                        if (mc.field_1687 == null) {
                            var3 = (var2 ^ -440834191) + -1892167662 - -1892167662;
                            var56 = Integer.rotateLeft(705265316 ^ var2, 8) - 461632791;
                            var3 = Integer.reverse(Integer.reverse(var2 ^ 1279813892));
                        } else {
                            var56 = (int)(5207740349457068624L ^ var2 ^ -4182758813846782630L);
                            var3 = var2 ^ 1292428868 ^ -1121579439 ^ -1121579439;
                            var56 = (int)(-7164278468928508043L ^ var2 ^ 4616554248527451383L);
                            var3 = (int)(var2 ^ 2100359592 ^ 4632254776570798767L ^ 4632254776570798767L);
                        }
                        continue;
                    }

                    if (var4 == -42103998) {
                        int var54 = (Integer.rotateRight(-1776541289 ^ var2, 5) - 835039364) * -1776541289;
                        var3 = var2 ^ 1513684385;
                        var54 = (Integer.rotateRight(-769479438 ^ var2, 13) + 1989185673) * -769479437;

                        try {
                            var3 = (var2 ^ -825993769) + 2109350344 - 2109350344;
                        } catch (ArithmeticException var8) {
                            var3 = (var2 ^ -825993769) + 1697361361 - 1697361361;
                        }

                        var4 -= 5;
                        continue;
                    }

                    int var51 = (Integer.rotateLeft(-61958343 ^ var2, 18) + -1847464158) * -61958343;
                    var51 = (int)(4538565214493535055L ^ var2 ^ -8108586980621037527L);
                    if (var4 == 359411194) {
                        var51 = Integer.rotateLeft(2043926532 ^ var2, 18) - -989542473;

                        try {
                            if ((-7575501372654946911L ^ var2 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var3 = var2 ^ -825993769 ^ 1934391100 ^ 1934391100;
                        } catch (NoSuchElementException var9) {
                            var3 = var2 ^ -825993769 ^ -1986390758 ^ -1986390758;
                        }

                        var4 += 5;
                        continue;
                    }
                    break;
                case 3:
                    if (var4 == 1201901699) {
                        int var47 = (Integer.rotateRight(187485106 ^ var2, 4) + 1590315465) * 187485107;
                        var3 = var2 ^ 2133990778 ^ -1335003294 ^ -1335003294;
                        var47 = Integer.rotateLeft(2011783009 ^ var2, 17) + -1985991686;
                        var47 = (int)(-5378439951856374961L ^ var2 ^ 2290224558977369958L);
                        var3 = var2 ^ -940007794 ^ 74833422 ^ 74833422;
                        var47 = Integer.rotateRight(-1078677458 ^ var2, 10) - 993981645;
                        var3 = (int)(var2 ^ -825993769 ^ 4821956554052584498L ^ 4821956554052584498L);
                        var4 -= 3;
                        continue;
                    }

                    if (var4 == 450847075) {
                        int var46 = Integer.rotateRight(-582396441 ^ var2, 14) - -801176012;
                        var3 = (var2 ^ -825993769) + 2109428145 - 2109428145;
                        var4 -= 2;
                        continue;
                    }

                    int var45 = (Integer.rotateRight(-631040746 ^ var2, 14) - 1985817829) * -631040745;
                    break;
                case 4:
                    if (var4 == 517161116) {
                        int var44 = Integer.rotateRight(1603911331 ^ var2, 14) + -1745111816;

                        try {
                            var4 += 4;
                            var3 = (int)(var2 ^ -825993769 ^ 4408694920201043963L ^ 4408694920201043963L);
                        } catch (UnsupportedOperationException var6) {
                            var3 = var2 ^ -825993769;
                        }

                        var4 -= 2;
                        continue;
                    }

                    if (var4 == 1279813892) {
                        int var43 = (Integer.rotateRight(232710139 ^ var2, 4) + -1302675808) * 232710139;
                        this.id_2615();
                        return;
                    }
                    break;
                case 6:
                    if (var4 == 1571242318) {
                        int var41 = (Integer.rotateRight(2005540351 ^ var2, 17) - 2115453212) * 2005540351;
                        var41 = (int)(-829237694556996737L ^ var2 ^ 1448865582124909866L);
                        var3 = (var2 ^ -825993769) + -1094739803 - -1094739803;
                        var4 -= 5;
                        continue;
                    }

                    if (var4 == 613839838) {
                        int var39 = (Integer.rotateRight(-145205162 ^ var2, 17) - -133148251) * -145205161;
                        var39 = (int)(9015743355017854749L ^ var2 ^ 5246824858827708397L);
                        var3 = (int)(var2 ^ -825993769 ^ -6731801800597195203L ^ -6731801800597195203L);
                        var4 -= 4;
                        continue;
                    }

                    int var38 = Integer.rotateRight(-2107141053 ^ var2, 3) + -823618728;
                    break;
                case 7:
                    if (var4 == -825993769) {
                        int var37 = (Integer.rotateRight(-934708393 ^ var2, 12) - 1162055364) * -934708393;
                        if (mc.field_1724 != null) {
                            try {
                                var3 = var2 ^ -1261588398;
                            } catch (UnsupportedOperationException var11) {
                                var3 = Integer.reverse(Integer.reverse(var2 ^ -1261588398));
                            }

                            var4 -= 3;
                        } else {
                            try {
                                var4 -= 4;
                                if ((-4515814305038839779L ^ var2 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var3 = var2 ^ 1279813892;
                            } catch (NoSuchElementException var10) {
                                var3 = (int)(var2 ^ 1279813892 ^ -7963895574696645918L ^ -7963895574696645918L);
                            }

                            var4 += 4;
                        }
                        continue;
                    }

                    if (var4 == 744934863) {
                        int var35 = (Integer.rotateRight(1662153846 ^ var2, 15) - 60406149) * 1662153847;
                        var35 = (int)(3860668346911969726L ^ var2 ^ 5737733411634398966L);
                        var3 = (var2 ^ -825993769) + -788161023 - -788161023;
                        var4 -= 2;
                        continue;
                    }

                    int var10000 = Integer.rotateRight(-1761399218 ^ var2, 5) - 1304443565;
                    if (var4 == 1111982175) {
                        var10000 = (Integer.rotateLeft(1932454461 ^ var2, 17) - -150209378) * 1932454461;
                        var10000 = (int)(-5648565065170490545L ^ var2 ^ 8462407848288636649L);

                        try {
                            var4 += 4;
                            if ((2379262175144107675L ^ var2 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var3 = (var2 ^ -825993769) + 312962590 - 312962590;
                        } catch (UnsupportedOperationException var5) {
                            var3 = (int)(var2 ^ -825993769 ^ -37736969908872497L ^ -37736969908872497L);
                        }
                        continue;
                    }
            }

            int var60 = (Integer.rotateRight(1872984786 ^ var2, 16) + -1993769303) * 1872984787;
            var3 = (int)(var2 ^ -825993769 ^ -2288534043580934663L ^ -2288534043580934663L);
        }
    }

    public void id_2615() {
        int var1 = Cls_560.id_3272(1060129210);
        int var2 = var1 ^ 1382068278;
        if ((var2 ^ var1) != 1382068278) {
            int var10000 = Integer.rotateLeft(1834023308 ^ var1, 16) - 1093392175;
        }

        this.id_5399.clear();
        id_5398.clear();
        id_5397.clear();
    }

    private static UUID id_5411(class_1657 var0) {
        int var1 = 984686399;
        var1 = Integer.rotateLeft(var1 * 901243781, 24) ^ 94886970;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 405090559;
        if ((var2 ^ var1) != 405090559) {
            int var10000 = (580136896 ^ var1) + -1627764761;
        }

        return var0.method_5667();
    }

    public static boolean id_5412(class_1309 var0) {
        try {
            int var2 = -726797986;
            var2 = Integer.rotateLeft(var2 * -40698833, 7) ^ -408588299;
            var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 9);
            int var3 = var2 ^ 850934032;
            if ((var3 ^ var2) != 850934032) {
                int var10000 = (-434780082 ^ var2) + 1676748946;
            }

            if ((555 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        return var0 instanceof class_1657 var1 && id_3137(var1);
    }

    private boolean id_1569(class_1657 var1) {
        int var14 = Cls_560.id_3272(785639304);
        var14 = Integer.rotateRight(System.identityHashCode(this) ^ var14, 11);
        int var15 = var14 ^ -625776764;
        if ((var15 ^ var14) != -625776764) {
            int var10000 = Integer.rotateLeft(-195002356 ^ var14, 17) - -1676861265;
        }

        if (var1 != null && var1 != mc.field_1724 && id_5409(var1) && !var1.method_7325()) {
            String var2 = var1.method_5477().getString();
            if (var2.contains("NPC") || id_5413(var2, "[ZNPC]") || id_5414(id_5415(Moondlc.getInstance()), var2)) {
                return false;
            }

            if (!id_5416(this.id_5402)) {
                return false;
            }

            class_1799 var3 = var1.method_31548().method_7372(0);
            class_1799 var4 = id_5417(var1.method_31548(), 1);
            class_1799 var5 = id_5418(var1.method_31548(), 2);
            class_1799 var6 = id_5419(id_2338(var1), 3);
            boolean var7 = !var3.method_7960() && !id_5420(var4) && !var5.method_7960() && !var6.method_7960();
            boolean var8 = id_5421(var3) && id_5422(var4) && var5.method_7923() && var6.method_7923();
            boolean var9 = id_5423(this, var3) && this.id_5424(var4) && this.id_5424(var5) && this.id_5424(var6);
            boolean var10 = var1.method_6079().method_7960();
            boolean var11 = !var1.method_6047().method_7960();
            boolean var12 = !id_5425(var3) && !var4.method_7986() && !var5.method_7986() && !id_5426(var6);
            boolean var13 = var1.method_7344().method_7586() == (Integer.reverse(-1366468254) ^ 1184543073);
            return var7 && var8 && var9 && var10 && var11 && var12 && var13;
        } else {
            return false;
        }
    }

    private void id_5293() {
        int var4 = 999986943;
        var4 = Integer.rotateLeft(var4 * -344029627, 16) ^ -1943373556;
        int var5 = var4 ^ -1446887101;
        if ((var5 ^ var4) != -1446887101) {
            int var10000 = (-1839671364 ^ var4) + -294917675;
        }

        id_5397.removeIf(AntiBotModule::id_5427);

        for (UUID var2 : id_5398) {
            class_1657 var3 = mc.field_1687.method_18470(var2);
            if (var3 != null && !id_5397.contains(var3)) {
                id_5397.add(var3);
            }
        }
    }

    private static CallSite txej2y3ej1ubi(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ yck722zv9 ^ var1.hashCode() ^ var5 + isgqjr0ea ^ var8 * -1087165071 ^ yck722zv9, 5) ^ isgqjr0ea
                );
            }

            String[] var9 = xrh65r3opz7(new String(var7));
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

    private static String[] xrh65r3opz7(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static boolean id_5428(Set var0, UUID var1) {
        int var2 = 286447379;
        var2 = Integer.rotateLeft(var2 * 576557293, 25) ^ 216166930;
        int var3 = var2 ^ -1432397717;
        if ((var3 ^ var2) != -1432397717) {
            int var10000 = (-1148350600 ^ var2) - 296829059;
        }

        return !var0.contains(var1);
    }

    private void id_5404(Cls_261 var1) {
        int var4 = -1206318057;
        var4 = Integer.rotateLeft(var4 * 2061469745, 3) ^ 1956850428;
        var4 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var4, 27);
        int var5 = var4 ^ -721869958;
        if ((var5 ^ var4) != -721869958) {
            int var10000 = (1826631533 ^ var4) + 994332280;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        if (var1.id_1704() instanceof class_7828 var2) {
            var2.comp_1105().forEach(this::id_4934);
        }
    }

    private void id_5410() {
        int var6 = 1590158519;
        var6 = Integer.rotateLeft(var6 * 1489151917, 27) ^ 764229210;
        var6 = System.identityHashCode(this) ^ var6;
        int var7 = var6 ^ -1542715684;
        if ((var7 ^ var6) != -1542715684) {
            int var10000 = (-87301525 ^ var6) - 2009876826;
        }

        HashSet<UUID> var1 = new HashSet<>();

        for (class_1657 var3 : mc.field_1687.method_18456()) {
            if (var3 != null && var3 != mc.field_1724) {
                UUID var4 = id_5411(var3);
                var1.add(var4);
                if (id_5429(this, var3)) {
                    int var5 = this.id_5399.merge(var4, 1, Integer::sum);
                    if (var5 >= this.id_5401.id_0175()) {
                        id_5398.add(var4);
                        if (this.id_5400.id_0179()) {
                            var3.method_31745(class_5529.field_26999);
                            var3.method_36209();
                        }
                    }
                } else {
                    this.id_5399.remove(var4);
                    id_5398.remove(var4);
                }
            }
        }

        this.id_5399.keySet().removeIf(varU -> id_5430(var1, varU));
        id_5398.removeIf(varU -> id_5428(var1, varU));
    }

    private static CallSite id_2000(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 3340281;
            var15 = Integer.rotateLeft(var15 * -1001930779, 3) ^ 525299639;
            var15 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 14);
            var15 = Integer.rotateRight((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 4);
            int var16 = var15 ^ -1152833031;
            if ((var16 ^ var15) != -1152833031) {
                int var10000 = (-1149510144 ^ var15) + -102536302;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_5408 ^ var1.hashCode() ^ var5 + id_3569 + var8 * -2132968615) + id_5408) ^ id_3569);
            }

            String[] var9 = id_5431(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static boolean id_5427(class_1657 var0) {
        int var1 = Cls_560.id_3272(1276127460);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 494331327;
        if ((var2 ^ var1) != 494331327) {
            int var10000 = (Integer.rotateRight(1365691739 ^ var1, 13) + -539984576) * 1365691739;
        }

        return mc.field_1687.method_18470(var0.method_5667()) == null || !id_5398.contains(var0.method_5667());
    }

    private static boolean id_5430(Set var0, UUID var1) {
        try {
            int var2 = 1798612232;
            var2 = Integer.rotateLeft(var2 * 1951808901, 16) ^ 1948225330;
            var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 9);
            var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
            int var3 = var2 ^ 1353857886;
            if ((var3 ^ var2) != 1353857886) {
                int var10000 = (998678102 ^ var2) + -2075932707;
            }

            if ((326 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        return !var0.contains(var1);
    }

    private boolean id_5424(class_1799 var1) {
        try {
            int var2 = 716156224;
            var2 = Integer.rotateLeft(var2 * -568972555, 5) ^ -403685980;
            int var3 = var2 ^ -1137945897;
            if ((var3 ^ var2) != -1137945897) {
                int var10000 = (-1769734249 ^ var2) - -1407527956;
            }

            if ((238 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            id_5432();
        }

        return var1.method_31574(class_1802.field_8370)
            || var1.method_31574(class_1802.field_8570)
            || var1.method_31574(class_1802.field_8577)
            || var1.method_31574(class_1802.field_8267)
            || var1.method_31574(class_1802.field_8660)
            || id_5433(var1, class_1802.field_8396)
            || var1.method_31574(class_1802.field_8523)
            || var1.method_31574(class_1802.field_8743);
    }

    private static boolean id_5434(UUID var0, class_1657 var1) {
        int var2 = Cls_560.id_3272(1103762888);
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 3);
        int var3 = var2 ^ -1761620874;
        if ((var3 ^ var2) != -1761620874) {
            int var10000 = (Integer.rotateRight(-684336706 ^ var2, 13) - 333643069) * -684336705;
        }

        return var1.method_5667().equals(var0);
    }

    private void id_4934(UUID var1) {
        int var4 = 0;
        int var2 = 2082365180;
        var2 = Integer.rotateLeft(var2 * -1931911487, 10) ^ -246258314;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 8);
        int var3 = var2 - 1633807050;

        while (true) {
            switch (var2 - var3) {
                case -1409765592:
                    int var45 = (Integer.rotateRight(780168726 ^ var2, 8) - -1511328795) * 780168727;
                    var45 = (int)(3320696713281970930L ^ var2 ^ 383526452290908667L);
                    var3 = var2 - 1633807050 + 740896307 - 740896307;
                    var4 -= 2;
                    break;
                case -1113769173:
                    int var44 = (Integer.rotateRight(-1348940453 ^ var2, 8) + 1205763392) * -1348940453;
                    Cls_834.id_0022();
                    throw null;
                case -839625797:
                    int var42 = Integer.rotateLeft(-1973982076 ^ var2, 4) - -990657737;
                    var3 = (int)(var2 - -1857718009 ^ 3300554483711991099L ^ 3300554483711991099L);
                    var42 = Integer.rotateRight(1297646635 ^ var2, 12) + 1645584496;

                    try {
                        if ((5455372510134918809L ^ var2 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var3 = var2 - 1633807050;
                    } catch (UnsupportedOperationException var8) {
                        var3 = (int)(var2 - 1633807050 ^ -4074426199138401735L ^ -4074426199138401735L);
                    }

                    var4 -= 4;
                    break;
                case -619584832:
                    int var41 = Integer.rotateLeft(-1028045984 ^ var2, 11) + -1731409957;

                    try {
                        if ((3821727023491896013L ^ var2 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var3 = Integer.reverse(Integer.reverse(var2 - 1633807050));
                    } catch (UnsupportedOperationException var9) {
                        var3 = var2 - 1633807050;
                    }

                    var4 += 4;
                    break;
                case -527995354:
                    int var40 = (Integer.rotateRight(503186490 ^ var2, 6) + -1507843519) * 503186491;

                    try {
                        if ((-1990068234432845631L ^ var2 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var3 = var2 - 1633807050 + -1535288088 - -1535288088;
                    } catch (ArithmeticException var5) {
                        var3 = Integer.reverse(Integer.reverse(var2 - 1633807050));
                    }

                    var4 -= 4;
                    break;
                case -515425267:
                    int var38 = Integer.rotateRight(404267906 ^ var2, 6) + -279352327;
                    var3 = var2 - 1498923457;
                    var38 = (Integer.rotateRight(-1109201870 ^ var2, 10) + 47724873) * -1109201869;
                    var3 = var2 - 1633807050 ^ 986110076 ^ 986110076;
                    var4 += 4;
                    break;
                case -301546701:
                    int var37 = (Integer.rotateRight(-2111816005 ^ var2, 3) + -968542240) * -2111816005;

                    try {
                        var4 -= 3;
                        if ((-7370707345899036915L ^ var2 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var3 = var2 - 1633807050 ^ -1506521285 ^ -1506521285;
                    } catch (UnsupportedOperationException var10) {
                        var3 = var2 - 1633807050 ^ 1757858611 ^ 1757858611;
                    }
                    break;
                case 71762589:
                    int var36 = (Integer.rotateRight(1522727794 ^ var2, 14) + 33165833) * 1522727795;
                    this.id_5399.remove(var1);
                    id_5398.remove(var1);
                    id_5397.removeIf(varP -> id_5434(var1, varP));
                    return;
                case 84288050:
                    int var34 = (Integer.rotateRight(724548887 ^ var2, 8) - 1059423492) * 724548887;
                    var3 = Integer.reverse(Integer.reverse(var2 - -884199504));
                    var34 = Integer.rotateRight(253184390 ^ var2, 4) - -667974027;

                    try {
                        var4 += 5;
                        if ((460147239630000077L ^ var2 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var3 = var2 - 1633807050 + 201398643 - 201398643;
                    } catch (ArithmeticException var7) {
                        var3 = var2 - 1633807050 ^ 500042147 ^ 500042147;
                    }

                    var4++;
                    break;
                case 759182586:
                    int var30 = (Integer.rotateRight(-2128384586 ^ var2, 3) - -1482168251) * -2128384585;
                    var3 = var2 - 18800756;
                    var30 = (Integer.rotateLeft(-393802567 ^ var2, 16) + 750266786) * -393802567;
                    var30 = (int)(3041515811846286159L ^ var2 ^ -5154225625065981510L);
                    var3 = Integer.reverse(Integer.reverse(var2 - 1372291265));
                    var30 = Integer.rotateRight(-1799352405 ^ var2, 5) + 127894768;
                    var3 = Integer.reverse(Integer.reverse(var2 - 1633807050));
                    var4 -= 2;
                    break;
                case 780664841:
                    int var29 = (Integer.rotateRight(1503090783 ^ var2, 14) - -575581508) * 1503090783;

                    try {
                        var4 -= 4;
                        if ((805058125312862937L ^ var2 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var3 = (int)(var2 - 1633807050 ^ 3763957927843708539L ^ 3763957927843708539L);
                    } catch (IllegalArgumentException var6) {
                        var3 = var2 - 1633807050 ^ 603644378 ^ 603644378;
                    }

                    var4 -= 5;
                    break;
                case 850293373:
                    int var26 = (Integer.rotateRight(1770516734 ^ var2, 16) - -875311619) * 1770516735;
                    var3 = (int)(var2 - -1044809571 ^ -7630824362808183814L ^ -7630824362808183814L);
                    var26 = Integer.rotateRight(43704963 ^ var2, 3) + 1428098328;
                    var3 = (int)(var2 - 1633807050 ^ -4376916356811913523L ^ -4376916356811913523L);
                    var26 = Integer.rotateLeft(-1633943260 ^ var2, 6) - 960610967;
                    var4 -= 2;
                    break;
                case 1310200293:
                    int var24 = Integer.rotateLeft(-624473660 ^ var2, 14) - -2105569801;
                    var3 = (int)(var2 - -1698469133 ^ -1373082097275748140L ^ -1373082097275748140L);
                    var24 = Integer.rotateRight(1572678218 ^ var2, 14) + 1581628977;
                    var3 = (int)(var2 - 1633807050 ^ -1647868098176916052L ^ -1647868098176916052L);
                    var4 -= 5;
                    break;
                case 1633807050:
                    int var21 = Integer.rotateLeft(1991439652 ^ var2, 17) - 1678331543;
                    if (!Cls_834.id_0021()) {
                        var21 = (int)(576992799758059735L ^ var2 ^ 4231461295020948946L);
                        var3 = Integer.reverse(Integer.reverse(var2 - -1113769173));
                    } else {
                        var21 = (int)(-8608412641928278605L ^ var2 ^ 8209982371211033792L);
                        var3 = var2 - 71762589;
                    }
                    break;
                default:
                    int var10000 = (Integer.rotateRight(615379327 ^ var2, 7) - 1970134428) * 615379327;
                    var3 = Integer.reverse(Integer.reverse(var2 - 1633807050));
            }
        }
    }

    public static boolean id_5435(UUID var0) {
        int var1 = -643478313;
        var1 = Integer.rotateLeft(var1 * 782529995, 18) ^ -1173356667;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 15);
        int var2 = var1 ^ -1910631514;
        if ((var2 ^ var1) != -1910631514) {
            int var10000 = (1471897457 ^ var1) - -1713643034;
        }

        return id_5398.contains(var0);
    }

    private static boolean id_5429(AntiBotModule var0, class_1657 var1) {
        int var2 = Cls_560.id_3272(133251999);
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 17);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -1158157239;
        if ((var3 ^ var2) != -1158157239) {
            int var10000 = (Integer.rotateRight(-1123635242 ^ var2, 10) - -399709659) * -1123635241;
        }

        return var0.id_1569(var1);
    }

    private static boolean id_5413(String var0, String var1) {
        int var2 = -1184561648;
        var2 = Integer.rotateLeft(var2 * 1610563017, 27) ^ 948780911;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 20);
        int var3 = var2 ^ 399653924;
        if ((var3 ^ var2) != 399653924) {
            int var10000 = (-1363723724 ^ var2) - 989155280;
        }

        return var0.startsWith(var1);
    }

    private static Cls_769 id_5415(Moondlc var0) {
        int var1 = 1461346536;
        var1 = Integer.rotateLeft(var1 * 1783667859, 15) ^ -1437816082;
        int var2 = var1 ^ -477776243;
        if ((var2 ^ var1) != -477776243) {
            int var10000 = (-1264593307 ^ var1) - 1471781447;
        }

        return var0.getFriendManager();
    }

    private static boolean id_5414(Cls_769 var0, String var1) {
        int var2 = -1952825869;
        var2 = Integer.rotateLeft(var2 * -232952619, 19) ^ 1221466994;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ -2380728;
        if ((var3 ^ var2) != -2380728) {
            int var10000 = (1950454203 ^ var2) + -638465119;
        }

        return var0.id_0177(var1);
    }

    private static boolean id_5416(Cls_214 var0) {
        int var1 = 283264248;
        var1 = Integer.rotateLeft(var1 * -1948065561, 23) ^ -1524564918;
        int var2 = var1 ^ -246849710;
        if ((var2 ^ var1) != -246849710) {
            int var10000 = (-508879958 ^ var1) + 474387967;
        }

        return var0.id_0179();
    }

    public static boolean id_5436(class_1297 var0) {
        int var2 = 378819950;
        var2 = Integer.rotateLeft(var2 * 1035144343, 18) ^ 1392262464;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ 1456030744;
        if ((var3 ^ var2) != 1456030744) {
            int var10000 = (1079841142 ^ var2) - -25104184;
        }

        if (id_5437()) {
            throw null;
        } else {
            return var0 instanceof class_1657 var1 && id_5438(var1);
        }
    }

    public static boolean id_5439(int var0) {
        int var3 = 206129217;
        var3 = Integer.rotateLeft(var3 * -1062528431, 26) ^ -720847111;
        var3 = var0 ^ var3;
        int var4 = var3 ^ -1885863896;
        if ((var4 ^ var3) != -1885863896) {
            int var10000 = (-2083436439 ^ var3) - -382464881;
        }

        if (!Cls_834.id_0021()) {
            id_5440();
            throw null;
        } else {
            return id_5441().field_1687 == null ? false : class_310.method_1551().field_1687.method_8469(var0) instanceof class_1657 var2 && id_5442(var2);
        }
    }

    private static class_1799 id_5417(class_1661 var0, int var1) {
        int var2 = -889178830;
        var2 = Integer.rotateLeft(var2 * -1979832599, 25) ^ -186959723;
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 23);
        int var3 = var2 ^ 1394614830;
        if ((var3 ^ var2) != 1394614830) {
            int var10000 = (-1742727396 ^ var2) + 8400629;
        }

        return var0.method_7372(var1);
    }

    private static class_1799 id_5418(class_1661 var0, int var1) {
        int var2 = 690112493;
        var2 = Integer.rotateLeft(var2 * 1611596855, 28) ^ 463502083;
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 28);
        var2 = var1 ^ var2;
        int var3 = var2 ^ 1316549407;
        if ((var3 ^ var2) != 1316549407) {
            int var10000 = (1733997810 ^ var2) + -1498250083;
        }

        return var0.method_7372(var1);
    }

    private static class_1661 id_2338(class_1657 var0) {
        int var1 = -2036894063;
        var1 = Integer.rotateLeft(var1 * -511341657, 9) ^ -1532848035;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 28);
        int var2 = var1 ^ 1046395888;
        if ((var2 ^ var1) != 1046395888) {
            int var10000 = (-1194734239 ^ var1) + 1339872770;
        }

        return var0.method_31548();
    }

    private static String id_5443(String var0, int var1, int var2, int var3) {
        int var6 = 1302035465;
        var6 = Integer.rotateLeft(var6 * 1359429633, 23) ^ -2026729158;
        var6 = Integer.rotateRight(var1 ^ var6, 4);
        int var7 = var6 ^ 2147219251;
        if ((var7 ^ var6) != 2147219251) {
            int var10000 = (845187898 ^ var6) - -1930914299;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -374031216) + var5 ^ id_5406, 8) ^ var2 + id_5407);
        }

        return new String(var4);
    }

    public static boolean id_3137(class_1657 var0) {
        int var1 = 565972218;
        var1 = Integer.rotateLeft(var1 * -1961858609, 13) ^ 276453248;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 18);
        int var2 = var1 ^ 1181947584;
        if ((var2 ^ var1) != 1181947584) {
            int var10000 = (1741625914 ^ var1) - 1577278462;
        }

        return var0 != null && id_5398.contains(var0.method_5667());
    }

    private static boolean id_5437() {
        int var0 = 1699691502;
        var0 = Integer.rotateLeft(var0 * -1107186065, 10) ^ -1550900226;
        int var1 = var0 ^ 1388857922;
        if ((var1 ^ var0) != 1388857922) {
            int var10000 = (931623340 ^ var0) + 642148120;
        }

        return Cls_834.id_0025();
    }

    private static String[] id_5431(String var0) {
        int var5 = Cls_560.id_3272(-655077577);
        int var6 = var5 ^ -686799172;
        if ((var6 ^ var5) != -686799172) {
            int var10000 = Integer.rotateRight(266602891 ^ var5, 4) + -252000496;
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

    private static boolean id_5422(class_1799 var0) {
        int var1 = Cls_560.id_3272(1395296942);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1501812633;
        if ((var2 ^ var1) != -1501812633) {
            int var10000 = Integer.rotateLeft(-178871607 ^ var1, 17) + -1176808046;
            var10000 = (int)(4027358209555884879L ^ var1 ^ -1974684288142425575L);
        }

        return var0.method_7923();
    }

    private static boolean id_5442(class_1657 var0) {
        int var1 = -2085169560;
        var1 = Integer.rotateLeft(var1 * 1033317723, 26) ^ -1277373452;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 15);
        int var2 = var1 ^ 1064340307;
        if ((var2 ^ var1) != 1064340307) {
            int var10000 = (-1127850693 ^ var1) - -754632871;
        }

        return id_3137(var0);
    }

    private static void id_5440() {
        int var0 = 592296248;
        var0 = Integer.rotateLeft(var0 * 242001479, 19) ^ 567877367;
        int var1 = var0 ^ 1561454370;
        if ((var1 ^ var0) != 1561454370) {
            int var10000 = (2119982618 ^ var0) + -1772482894;
        }

        Cls_834.id_0022();
    }

    private static boolean id_5426(class_1799 var0) {
        int var1 = -1957370878;
        var1 = Integer.rotateLeft(var1 * 315379499, 10) ^ 2096278446;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1884293910;
        if ((var2 ^ var1) != -1884293910) {
            int var10000 = (83562728 ^ var1) + 646033931;
        }

        return var0.method_7986();
    }

    private static void id_5432() {
        int var0 = 319079526;
        var0 = Integer.rotateLeft(var0 * 1413010537, 17) ^ -526818506;
        int var1 = var0 ^ -226672807;
        if ((var1 ^ var0) != -226672807) {
            int var10000 = (-512099521 ^ var0) - 592932203;
        }

        Cls_834.id_0022();
    }

    private static class_1799 id_5419(class_1661 var0, int var1) {
        int var2 = 884807595;
        var2 = Integer.rotateLeft(var2 * 117615389, 20) ^ 723351199;
        int var3 = var2 ^ 1056713627;
        if ((var3 ^ var2) != 1056713627) {
            int var10000 = (172047408 ^ var2) - 1888796687;
        }

        return var0.method_7372(var1);
    }

    private static boolean id_5421(class_1799 var0) {
        int var1 = Cls_560.id_3272(-851596366);
        int var2 = var1 ^ 373746108;
        if ((var2 ^ var1) != 373746108) {
            int var10000 = Integer.rotateRight(-612679154 ^ var1, 14) - -1739940115;
        }

        return var0.method_7923();
    }

    private static class_310 id_5441() {
        int var0 = -922953088;
        var0 = Integer.rotateLeft(var0 * -688138707, 21) ^ 1211091872;
        int var1 = var0 ^ 1485151624;
        if ((var1 ^ var0) != 1485151624) {
            int var10000 = (-1871100152 ^ var0) + -1682655502;
        }

        return class_310.method_1551();
    }

    private static boolean id_5438(class_1657 var0) {
        int var1 = 1032581473;
        var1 = Integer.rotateLeft(var1 * 975394817, 16) ^ -2125976580;
        int var2 = var1 ^ -1866276110;
        if ((var2 ^ var1) != -1866276110) {
            int var10000 = (-1387719789 ^ var1) - -19422249;
        }

        return id_3137(var0);
    }

    private static boolean id_5420(class_1799 var0) {
        int var1 = Cls_560.id_3272(1133853150);
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 7);
        int var2 = var1 ^ 753234779;
        if ((var2 ^ var1) != 753234779) {
            int var10000 = Integer.rotateLeft(1869630085 ^ var1, 16) - -2097765034;
            var10000 = (int)(-5925922680072770737L ^ var1 ^ 3747139038431737428L);
        }

        return var0.method_7960();
    }

    private static boolean id_5423(AntiBotModule var0, class_1799 var1) {
        int var2 = Cls_560.id_3272(-961880106);
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 1900088683;
        if ((var3 ^ var2) != 1900088683) {
            int var10000 = (Integer.rotateLeft(-1209281859 ^ var2, 9) - 1240212510) * -1209281859;
            var10000 = (int)(8455926665230740303L ^ var2 ^ 319899722002810723L);
        }

        return var0.id_5424(var1);
    }

    private static boolean id_5425(class_1799 var0) {
        int var1 = -1337366980;
        var1 = Integer.rotateLeft(var1 * 747206259, 15) ^ 1183008678;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -915410427;
        if ((var2 ^ var1) != -915410427) {
            int var10000 = (2032571449 ^ var1) - -2115684371;
        }

        return var0.method_7986();
    }

    private static boolean id_5433(class_1799 var0, class_1792 var1) {
        int var2 = -1311893758;
        var2 = Integer.rotateLeft(var2 * 5800679, 17) ^ -1610256022;
        int var3 = var2 ^ 1399783863;
        if ((var3 ^ var2) != 1399783863) {
            int var10000 = (-492759371 ^ var2) - 927119875;
        }

        return var0.method_31574(var1);
    }
}
