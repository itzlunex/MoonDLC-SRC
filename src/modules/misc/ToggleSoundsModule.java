package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

@ModuleInfo(name = "Toggle Sounds", category = ModuleCategory.id_2775, desc = "Plays a sound when toggling modules")
public class ToggleSoundsModule extends ModuleBase {
    private static ToggleSoundsModule id_11229;
    public final Cls_575 id_6699 = new Cls_575(this, "Sound");
    public final Cls_743 id_5044 = new Cls_743(this.id_6699, "Smooth");
    public final Cls_743 id_2438 = new Cls_743(this.id_6699, "Celestial");
    public final Cls_743 id_6107 = new Cls_743(this.id_6699, "Nursultan");
    public final Cls_743 BlinkModule = new Cls_743(this.id_6699, "Akrien");
    public final Cls_743 id_11626 = new Cls_743(this.id_6699, "Tech");
    public final Cls_743 id_2950 = new Cls_743(this.id_6699, "Blop");
    public final Cls_743 id_1972 = new Cls_743(this.id_6699, "MoonDLC");
    public final Cls_366 id_8748 = new Cls_366(this, "Volume")
        .id_0154(1.0F)
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(829493154 ^ 1311838122, 27)))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(314921645 + 799714643));
    private static final int id_9232 = -270551089;
    private static final int id_4318 = -197070904;
    private static final int id_9865 = 1693935587;
    private static final int Cls_264 = -800054124;
    private static final int zy4mtw0db9kg = 842759242;
    private static final int xongend7 = 1259273596;

    public ToggleSoundsModule() {
        id_11229 = this;
    }



    private static boolean id_11627(String var0, Object var1) {
        int var2 = 1756525642;
        var2 = Integer.rotateLeft(var2 * -1405225781, 4) ^ -34315875;
        int var3 = var2 ^ -332699800;
        if ((var3 ^ var2) != -332699800) {
            int var10000 = (-2070342878 ^ var2) - -1632327805;
        }

        return var0.equals(var1);
    }

    private static String[] zda0dqpt46(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static String id_10579(String var0, int var1, int var2, int var3) {
        int var4 = 51946628;
        var4 = Integer.rotateLeft(var4 * -1559120501, 21) ^ -706158849;
        var4 = Integer.rotateLeft(var3 ^ var4, 23);
        int var5 = var4 ^ 1035794193;
        if ((var5 ^ var4) != 1035794193) {
            int var10000 = (1050956693 ^ var4) - -1375282081;
        }

        return id_8491(var0, var1, var2, var3);
    }

    private static int Cls_786(int var0, int var1) {
        int var2 = -511273726;
        var2 = Integer.rotateLeft(var2 * -1339431767, 23) ^ -718255498;
        var2 = Integer.rotateLeft(var0 ^ var2, 17);
        int var3 = var2 ^ -937824294;
        if ((var3 ^ var2) != -937824294) {
            int var10000 = (698317528 ^ var2) - -69077924;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String id_11628(String var0, int var1, int var2, int var3) {
        int var4 = -1009968750;
        var4 = Integer.rotateLeft(var4 * 2026796895, 6) ^ 1433768556;
        var4 = Integer.rotateLeft(var1 ^ var4, 2);
        var4 = Integer.rotateLeft(var2 ^ var4, 10);
        int var5 = var4 ^ -664298079;
        if ((var5 ^ var4) != -664298079) {
            int var10000 = (464159795 ^ var4) - -1833677225;
        }

        return id_8491(var0, var1, var2, var3);
    }

    private static String id_3980(String var0, int var1, int var2, int var3) {
        int var4 = -808571289;
        var4 = Integer.rotateLeft(var4 * -1225144321, 11) ^ -952952066;
        var4 = Integer.rotateLeft(var2 ^ var4, 6);
        int var5 = var4 ^ 1316416019;
        if ((var5 ^ var4) != 1316416019) {
            int var10000 = (-2118597516 ^ var4) + 828426360;
        }

        return id_8491(var0, var1, var2, var3);
    }

    private static String id_5485(String var0, int var1, int var2, int var3) {
        int var4 = 1844720001;
        var4 = Integer.rotateLeft(var4 * -1067336483, 23) ^ 1354919590;
        var4 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 7);
        var4 = Integer.rotateRight(var1 ^ var4, 8);
        int var5 = var4 ^ -1349416835;
        if ((var5 ^ var4) != -1349416835) {
            int var10000 = (-1033520644 ^ var4) + -713052748;
        }

        return id_8491(var0, var1, var2, var3);
    }

    private static boolean Cls_132(String var0, Object var1) {
        int var2 = Cls_310.id_5685(-1329042509);
        int var3 = var2 ^ -1147525860;
        if ((var3 ^ var2) != -1147525860) {
            int var10000 = Integer.rotateRight(189943471 ^ var2, 4) - 1666524780;
        }

        return var0.equals(var1);
    }

    private static String id_8491(String var0, int var1, int var2, int var3) {
        int var6 = 748240786;
        var6 = Integer.rotateLeft(var6 * -361742883, 3) ^ -2131203690;
        var6 = Integer.rotateRight(var1 ^ var6, 24);
        var6 = Integer.rotateLeft(var3 ^ var6, 2);
        int var7 = var6 ^ -1882677610;
        if ((var7 ^ var6) != -1882677610) {
            int var10000 = (-1554931452 ^ var6) + -637325485;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ 2079108123) + var2 ^ var5 * -28444775) ^ id_9232) + id_4318);
        }

        return new String(var4);
    }

    private static String[] id_11629(String var0) {
        int var5 = Cls_310.id_5685(-1760922098);
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        int var6 = var5 ^ 1450682207;
        if ((var6 ^ var5) != 1450682207) {
            int var10000 = (Integer.rotateLeft(-1048719023 ^ var5, 11) + 1922693130) * -1048719023;
            var10000 = (int)(274578204794350415L ^ var5 ^ 263604726660704847L);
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

    private static String Cls_714(String var0, int var1, int var2, int var3) {
        int var4 = 441791458;
        var4 = Integer.rotateLeft(var4 * 1958151413, 10) ^ -556839933;
        var4 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 7);
        var4 = var2 ^ var4;
        int var5 = var4 ^ -93432029;
        if ((var5 ^ var4) != -93432029) {
            int var10000 = (-532978495 ^ var4) - -1734337586;
        }

        return id_8491(var0, var1, var2, var3);
    }

    private static CallSite ChamsModule(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -131710351;
            var15 = Integer.rotateLeft(var15 * 1483829127, 27) ^ 2055522674;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            int var16 = var15 ^ 612571;
            if ((var16 ^ var15) != 612571) {
                int var10000 = (-131130710 ^ var15) - 431057007;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_9865 ^ var1.hashCode() ^ var5 + Cls_264 + var8 * -1133090073) + id_9865) ^ Cls_264);
            }

            String[] var9 = id_11629(new String(var7));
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

    public static ToggleSoundsModule id_9283() {
        int var0 = 147216068;
        var0 = Integer.rotateLeft(var0 * -1404620231, 7) ^ 1922310864;
        int var1 = var0 ^ -1608694202;
        if ((var1 ^ var0) != -1608694202) {
            int var10000 = (-1462038398 ^ var0) - 214760647;
        }

        return id_11229;
    }

    private static CallSite tymf23in1ol7b7(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ zy4mtw0db9kg ^ var1.hashCode()) + var5 + xongend7 + var8 ^ zy4mtw0db9kg, 27) + xongend7
                );
            }

            String[] var9 = zda0dqpt46(new String(var7));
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

    public static void id_0116(boolean var0) {
        int var3 = 667797737;
        var3 = Integer.rotateLeft(var3 * 1806068385, 6) ^ 1858739907;
        int var4 = var3 ^ 1364759513;
        if ((var4 ^ var3) != 1364759513) {
            int var10000 = (1989499696 ^ var3) + 1970480024;
        }

        if (id_11229 != null && id_11229.id_0007()) {
            String var1 = id_11229.id_6699.id_0343().getName();
            int var2 = -1;
            switch (var1.hashCode()) {
                case -1814666802:
                    if (var1.equals("Smooth")) {
                        var2 = 5;
                    }
                    break;
                case -1392969222:
                    if (var1.equals("MoonDLC")) {
                        var2 = Integer.reverse(942337601) ^ -2106108902;
                    }
                    break;
                case -842721352:
                    if (var1.equals("Celestial")) {
                        var2 = 1;
                    }
                    break;
                case 2073547:
                    if (var1.equals("Blop")) {
                        var2 = 4;
                    }
                    break;
                case 2602678:
                    if (Cls_132(var1, id_11628("è¶‚á±œãššï¥±", 112529467 - -64756674, 554536655 + 217729146, Cls_786(27280060 ^ -929288615, 2)))) {
                        var2 = 3;
                    }
                    break;
                case 2792514:
                    if (id_11627(var1, "Nursultan")) {
                        var2 = 0;
                    }
                    break;
                case 1963211882:
                    if (var1.equals("Akrien")) {
                        var2 = 2;
                    }
            }
            Cls_580.id_3035(switch (var2) {
                case 0 -> var0 ? Cls_580.id_9238 : Cls_580.id_9240;
                case 1 -> var0 ? Cls_580.id_9235 : Cls_580.id_9237;
                case 2 -> var0 ? Cls_580.id_9241 : Cls_580.id_9243;
                case 3 -> var0 ? Cls_580.id_1908 : Cls_580.id_9244;
                case 4 -> var0 ? Cls_580.id_7291 : Cls_580.id_1111;
                case 5 -> var0 ? Cls_580.id_3823 : Cls_580.Cls_640;
                case 6 -> var0 ? Cls_580.id_9246 : Cls_580.id_9248;
                default -> Cls_580.id_9252;
            });
        }
    }
}
