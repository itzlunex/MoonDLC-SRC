package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;
import net.minecraft.class_1044;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import us.movy.moondlc.Moondlc;

public class Cls_153 {
    private String id_2946 = "?";
    private class_2960 Cls_247;
    private class_2960 id_2947;
    private static final int id_2948 = 1613722933;
    private static final int id_2949 = -1843696260;
    private static final int ow3m35s6fk1u = 683866778;
    private static final int fslyu8rh7x = 1220188119;

    public Cls_153() {
    }



    private static Integer id_2950(Cls_491 var0) {
        return var0.unicode();
    }

    private static CallSite x9k9d78rlk(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ ow3m35s6fk1u ^ var1.hashCode() ^ var5 + fslyu8rh7x + var8 * -1298577561) + ow3m35s6fk1u) ^ fslyu8rh7x
                );
            }

            String[] var9 = ye50st9oxl(new String(var7));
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
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] ye50st9oxl(String var0) {
        return var0.split("\u0004\u000f", -1);
    }

    private static void id_2951(class_1044 var0) {
        var0.method_4527(true, false);
    }

    private static Cls_030 Cls_801(float var0, float var1, Cls_491 var2) {
        return new Cls_030(var2, var0, var1);
    }

    public Cls_153 id_1252(String var1) {
        int var2 = -439164127;
        var2 = Integer.rotateLeft(var2 * -1308674021, 21) ^ 268643732;
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 7);
        int var3 = var2 ^ 1809262480;
        if ((var3 ^ var2) != 1809262480) {
            int var10000 = (-1912224591 ^ var2) + -1126624745;
        }

        this.id_2946 = var1;
        return this;
    }

    private static void id_0660(Map var0, Cls_234 var1) {
        Map var2 = (Map)var0.get(var1.leftChar());
        if (var2 == null) {
            var2 = new HashMap();
            var0.put(var1.leftChar(), var2);
        }

        var2.put(var1.rightChar(), var1.advance());
    }

    private static String id_2952(String var0, int var1, int var2, int var3) {
        try {
            int var6 = 652173020;
            var6 = Integer.rotateLeft(var6 * 1242125623, 22) ^ -2092932370;
            var6 = var1 ^ var6;
            var6 = var2 ^ var6;
            int var7 = var6 ^ 89726122;
            if ((var7 ^ var6) != 89726122) {
                int var10000 = (596001398 ^ var6) + -334894655;
            }

            if ((417 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -31913417 ^ var2 - var5) + id_2949, 3) ^ id_2948 + var5 * 201578125);
        }

        return new String(var4);
    }

    public Cls_153 id_2953(String var1) {
        int var4 = 0;
        int var2 = 1067850076;
        var2 = Integer.rotateLeft(var2 * 212135567, 25) ^ -452537947;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 2);
        int var3 = 1848226339 + var2 ^ 129684742 ^ 129684742;

        while (true) {
            var4 = var3 - var2;
            switch (var4 & 7) {
                case 0:
                    if (var4 == -1096742432) {
                        int var59 = Integer.rotateLeft(167868300 ^ var2, 4) - 982194479;
                        Cls_834.id_0022();
                        throw null;
                    }
                    break;
                case 1:
                    if (var4 == -1806958303) {
                        int var56 = Integer.rotateLeft(-1840222619 ^ var2, 5) - -1139081866;
                        var56 = (int)(5828432352628763471L ^ var2 ^ 9061386598728928276L);
                        var3 = Integer.reverse(Integer.reverse(1848226339 + var2));
                        var4 -= 5;
                        continue;
                    }

                    if (var4 == -818502495) {
                        int var54 = (Integer.rotateLeft(308402969 ^ var2, 5) + 1043801922) * 308402969;
                        var54 = (int)(-3399244495587054769L ^ var2 ^ 1673231410027564151L);

                        try {
                            var3 = (int)(1848226339 + var2 ^ -2228368843331207321L ^ -2228368843331207321L);
                        } catch (UnsupportedOperationException var7) {
                            var3 = (int)(1848226339 + var2 ^ -4664844269286447456L ^ -4664844269286447456L);
                        }

                        var4 -= 5;
                        continue;
                    }

                    if (var4 == -725913295) {
                        int var51 = (Integer.rotateLeft(372647321 ^ var2, 5) + -1259590462) * 372647321;
                        var51 = (int)(-3133225903583859889L ^ var2 ^ -1569360321679194920L);
                        var3 = 1827522559 + var2 + -1730106129 - -1730106129;
                        var51 = Integer.rotateLeft(-36713404 ^ var2, 18) - -1064871049;
                        var3 = (int)(1848226339 + var2 ^ 2522899452887692627L ^ 2522899452887692627L);
                        continue;
                    }
                    break;
                case 2:
                    if (var4 == -602555774) {
                        int var50 = (Integer.rotateRight(-391782157 ^ var2, 16) + 812899496) * -391782157;

                        try {
                            var4 -= 2;
                            if ((6022325498923265311L ^ var2 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var3 = 1848226339 + var2;
                        } catch (IllegalArgumentException var6) {
                            var3 = 1848226339 + var2 ^ -751764276 ^ -751764276;
                        }

                        var4 -= 4;
                        continue;
                    }

                    if (var4 == 760844874) {
                        int var47 = (Integer.rotateLeft(883952409 ^ var2, 9) + 1705965378) * 883952409;
                        var47 = (int)(-719831415720187057L ^ var2 ^ -5244297617613504044L);
                        var3 = Integer.reverse(Integer.reverse(-1430949021 + var2));
                        var47 = Integer.rotateRight(401651083 ^ var2, 5) + -360473840;
                        var3 = 1848226339 + var2 ^ 1218605455 ^ 1218605455;
                        continue;
                    }

                    int var46 = (Integer.rotateLeft(-2047990468 ^ var2, 3) - 1010049407) * -2047990467;
                    break;
                case 3:
                    if (var4 == 881127547) {
                        int var42 = (Integer.rotateRight(808917778 ^ var2, 9) + -620108183) * 808917779;
                        var3 = (int)(-1981793941 + var2 ^ 3235901038631725018L ^ 3235901038631725018L);
                        var42 = (Integer.rotateLeft(871180893 ^ var2, 9) - 1310048382) * 871180893;
                        var42 = (int)(-1053978239261414577L ^ var2 ^ -742949790056689810L);
                        var3 = (int)(-1875782722 + var2 ^ 6789148730955187930L ^ 6789148730955187930L);
                        var42 = (Integer.rotateRight(-1283095310 ^ var2, 9) + -1048004471) * -1283095309;
                        var3 = 1848226339 + var2;
                        var4 += 5;
                        continue;
                    }

                    if (var4 == -821609045) {
                        int var41 = Integer.rotateRight(143164815 ^ var2, 4) - 216386444;
                        this.Cls_247 = class_2960.method_60655(Moondlc.id_2669, "fonts/msdf/" + var1 + ".json");
                        return this;
                    }

                    if (var4 == 188826483) {
                        int var39 = Integer.rotateRight(682099146 ^ var2, 8) + -256518479;
                        var3 = Integer.reverse(Integer.reverse(1848226339 + var2));
                        var39 = Integer.rotateRight(-1091308350 ^ var2, 10) + 602423993;
                        var4 -= 4;
                        continue;
                    }

                    if (var4 == 1848226339) {
                        int var37 = Integer.rotateLeft(-2033297824 ^ var2, 3) + 1465521371;
                        if (!Cls_834.id_0021()) {
                            var3 = -526881583 + var2 + 918393128 - 918393128;
                            var37 = Integer.rotateLeft(-13489972 ^ var2, 18) - -344944657;
                            var3 = -1096742432 + var2 ^ 184863817 ^ 184863817;
                            var4 -= 4;
                        } else {
                            try {
                                var4 -= 4;
                                var3 = -821609045 + var2;
                            } catch (ArithmeticException var8) {
                                var3 = -821609045 + var2;
                            }

                            var4 += 5;
                        }
                        continue;
                    }

                    if (var4 == -2121909669) {
                        int var34 = Integer.rotateLeft(-787155040 ^ var2, 13) + 1441242011;
                        var3 = 61876945 + var2;
                        var34 = Integer.rotateRight(207019051 ^ var2, 4) + -2099099536;
                        var3 = -527294049 + var2 ^ -1654016024 ^ -1654016024;
                        var34 = (Integer.rotateLeft(1294223164 ^ var2, 12) - 1539456895) * 1294223165;
                        var3 = Integer.reverse(Integer.reverse(1848226339 + var2));
                        var4++;
                        continue;
                    }
                case 4:
                case 5:
                default:
                    break;
                case 6:
                    if (var4 == -1761231474) {
                        int var32 = (Integer.rotateRight(1283645586 ^ var2, 12) + 1211551977) * 1283645587;
                        var3 = 1889071153 + var2;
                        var32 = Integer.rotateRight(-171717361 ^ var2, 17) - -955026420;
                        var3 = Integer.reverse(Integer.reverse(1848226339 + var2));
                        var4 -= 4;
                        continue;
                    }
                    break;
                case 7:
                    if (var4 == 190724463) {
                        int var10000 = Integer.rotateLeft(-40000319 ^ var2, 18) + -1166765414;
                        var10000 = (int)(4552869826411162447L ^ var2 ^ -1690957511618079857L);

                        try {
                            var3 = Integer.reverse(Integer.reverse(1848226339 + var2));
                        } catch (NoSuchElementException var5) {
                            var3 = 1848226339 + var2 ^ -1205442035 ^ -1205442035;
                        }

                        var4 -= 5;
                        continue;
                    }
            }

            int var58 = (Integer.rotateRight(293295639 ^ var2, 5) - 575474692) * 293295639;
            var3 = Integer.reverse(Integer.reverse(1848226339 + var2));
        }
    }

    public Cls_153 id_0956(String var1) {
        int var2 = Cls_165.id_2954(306663388);
        var2 = System.identityHashCode(this) ^ var2;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 5);
        int var3 = var2 ^ 1490231370;
        if ((var3 ^ var2) != 1490231370) {
            int var10000 = (Integer.rotateRight(1251241878 ^ var2, 12) - 207037029) * 1251241879;
        }

        this.id_2947 = class_2960.method_60655(Moondlc.id_2669, "fonts/msdf/" + var1 + ".png");
        return this;
    }

    public Cls_258 id_2955() {
        Cls_819 var1 = (Cls_819)Cls_534.id_1736(this.Cls_247, Cls_819.class);
        class_1044 var2 = class_310.method_1551().method_1531().method_4619(this.id_2947);
        if (var1 == null) {
            throw new RuntimeException(
                "Failed to read font data file: " + this.Cls_247.toString() + "; Are you sure this is json file? Try to check the correctness of its syntax."
            );
        }

        RenderSystem.recordRenderCall(() -> id_2951(var2));
        float var3 = var1.atlas().width();
        float var4 = var1.atlas().height();
        Map var5 = (Map)var1.glyphs().stream().collect(Collectors.toMap(g -> id_2950((Cls_491)g), g -> Cls_801(var3, var4, (Cls_491)g)));
        HashMap var6 = new HashMap();
        var1.kernings().forEach(k -> id_0660(var6, (Cls_234)k));
        return new Cls_258(this.id_2946, var2, var1.atlas(), var1.metrics(), var5, var6);
    }
}
