package us.m0vy.moondlc.m0vyguard;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Type;
import java.nio.file.FileSystem;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;

public class Cls_133 {
    private static final Cls_133 id_2685 = new Cls_133();
    private final LinkedHashMap id_2686 = new LinkedHashMap();
    private final File id_2687 = new File(Cls_096.id_0913 + "/drags.json");
    private final Gson id_2688 = new GsonBuilder().setPrettyPrinting().excludeFieldsWithoutExposeAnnotation().create();
    private static final int id_2689 = 1429608372;
    private static final int id_2457 = -1695464118;
    private static final int id_2690 = 1764983255;
    private static final int id_2691 = 283975661;
    private static final int lcuauzgwgq = -125938733;
    private static final int vumdgvdl2 = 1664438998;



    public LinkedHashMap id_2692() {
        int var1 = Cls_654.id_2693(1482082961);
        int var2 = var1 ^ 1881961779;
        if ((var2 ^ var1) != 1881961779) {
            int var10000 = Integer.rotateRight(679133090 ^ var1, 8) + -348466215;
        }

        return this.id_2686;
    }

    private static CallSite id_2694(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 410222195;
            var15 = Integer.rotateLeft(var15 * -434913321, 12) ^ -1208459414;
            var15 = Integer.rotateRight((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 27);
            var15 = Integer.rotateRight((var3 != null ? System.identityHashCode(var3) : 0) ^ var15, 27);
            int var16 = var15 ^ 1179955464;
            if ((var16 ^ var15) != 1179955464) {
                int var10000 = (1579667323 ^ var15) - -1619711208;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_2690 ^ var1.hashCode() ^ var5 + id_2691 ^ var8 * -1009460639 ^ id_2690, 21) ^ id_2691);
            }

            String[] var9 = id_2695(new String(var7));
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

    private static float id_2696(Cls_369 var0) {
        int var1 = 1185071397;
        var1 = Integer.rotateLeft(var1 * 1848066501, 20) ^ -1114617650;
        int var2 = var1 ^ 1623757555;
        if ((var2 ^ var1) != 1623757555) {
            int var10000 = (644502486 ^ var1) - 1338578784;
        }

        return var0.getScale();
    }

    private static String id_2697(String var0, int var1, int var2, int var3) {
        try {
            int var6 = -2074341679;
            var6 = Integer.rotateLeft(var6 * 682786111, 28) ^ 47573354;
            var6 = Integer.rotateLeft(var1 ^ var6, 3);
            var6 = var2 ^ var6;
            int var7 = var6 ^ 2056773288;
            if ((var7 ^ var6) != 2056773288) {
                int var10000 = (-20197255 ^ var6) + 1308663137;
            }

            if ((407 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ 1881240159) + var2 ^ var5 * -880680563) ^ id_2689) + id_2457);
        }

        return new String(var4);
    }

    private static String[] id_2695(String var0) {
        int var1 = -1961558557;
        var1 = Integer.rotateLeft(var1 * -106494865, 7) ^ -979177099;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 18);
        int var2 = var1 ^ -741888053;
        if ((var2 ^ var1) != -741888053) {
            int var10000 = (1490244136 ^ var1) + -1927474505;
        }

        return var0.split("\u0001\u0010", -1);
    }

    public Cls_369 id_1124(IModule var1, String var2, float var3, float var4) {
        try {
            int var5 = -1402826211;
            var5 = Integer.rotateLeft(var5 * -894015119, 18) ^ 1376376988;
            var5 = System.identityHashCode(this) ^ var5;
            var5 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var5, 4);
            int var6 = var5 ^ -1867487454;
            if ((var6 ^ var5) != -1867487454) {
                int var10000 = (1020458303 ^ var5) + 1574097179;
            }

            if ((111 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var7) {
            throw null;
        }

        if (!id_2698()) {
            id_2699();
            throw null;
        } else {
            this.id_2686.put(var2, new Cls_369(var1, var2, var3, var4));
            return (Cls_369)this.id_2686.get(var2);
        }
    }

    public void id_1798() {
        int var2 = -1669383032;
        var2 = Integer.rotateLeft(var2 * -337774109, 15) ^ 734276399;
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 14);
        int var3 = var2 ^ 453619277;
        if ((var3 ^ var2) != 453619277) {
            int var10000 = (-2022272315 ^ var2) + -924674503;
        }

        if (!this.id_2687.exists()) {
            this.id_2687.getParentFile().mkdirs();
        }

        if (id_2700(id_2701(this.id_2687).getFileSystem())) {
            try {
                Files.writeString(id_2702(this.id_2687), this.id_2688.toJson(this.id_2686));
            } catch (IOException var4) {
                var4.printStackTrace();
            }
        } else {
            System.err.println("File system closed. Could not save drag data.");
        }
    }

    private static CallSite ocrcev5wi(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ lcuauzgwgq ^ var1.hashCode()) + var5 + vumdgvdl2 + var8 ^ lcuauzgwgq, 28) + vumdgvdl2
                );
            }

            String[] var9 = l5p9l4a044gde(new String(var7));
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

    private static boolean id_2698() {
        int var0 = Cls_654.id_2693(1501489518);
        int var1 = var0 ^ 1006833393;
        if ((var1 ^ var0) != 1006833393) {
            int var10000 = (Integer.rotateRight(1702750111 ^ var0, 15) - 1318890364) * 1702750111;
        }

        return Cls_834.id_0021();
    }

    public void id_2703() {
        int var8 = -1992532133;
        var8 = Integer.rotateLeft(var8 * 1601994429, 5) ^ -1122351146;
        var8 = System.identityHashCode(this) ^ var8;
        int var9 = var8 ^ -1614986846;
        if ((var9 ^ var8) != -1614986846) {
            int var10000 = (377560825 ^ var8) - -1875985420;
        }

        if (!this.id_2687.exists()) {
            id_2704(this.id_2687.getParentFile());
        } else {
            try {
                String var1 = Files.readString(this.id_2687.toPath());
                Map<String, Cls_369> var2 = (Map<String, Cls_369>)id_2705(this.id_2688, var1, new Cls_143(this).getType());
                if (var2 != null) {
                    for (Entry<String, Cls_369> var4 : var2.entrySet()) {
                        String var5 = (String)var4.getKey();
                        Cls_369 var6 = (Cls_369)var4.getValue();
                        if (var6 != null) {
                            Cls_369 var7 = (Cls_369)id_2706(this.id_2686, var5);
                            if (var7 == null) {
                                var7 = this.id_2707(var5);
                            }

                            if (var7 != null) {
                                var7.setX(var6.getX());
                                id_2708(var7, var6.getY());
                                var7.setScale(id_2696(var6));
                                this.id_2686.put(id_2709(var7), var7);
                            }
                        }
                    }
                }
            } catch (IOException var10) {
                id_2710(var10);
            }
        }
    }

    private Cls_369 id_2707(String var1) {
        int var3 = -1158390827;
        var3 = Integer.rotateLeft(var3 * 976744061, 28) ^ 2123149970;
        var3 = System.identityHashCode(this) ^ var3;
        var3 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var3, 23);
        int var4 = var3 ^ 558306060;
        if ((var4 ^ var3) != 558306060) {
            int var10000 = (-1682749223 ^ var3) + -1826193255;
        }

        String var2 = this.id_2711(var1);
        return (Cls_369)id_2712(((java.util.Collection<Cls_369>)this.id_2686.values()).stream().filter(w -> this.id_2713(var2, w)).findFirst(), null);
    }

    private boolean id_2713(String var1, Cls_369 var2) {
        try {
            int var3 = -1307906895;
            var3 = Integer.rotateLeft(var3 * -1492147147, 9) ^ -513708391;
            var3 = System.identityHashCode(this) ^ var3;
            var3 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var3;
            int var4 = var3 ^ 1900680345;
            if ((var4 ^ var3) != 1900680345) {
                int var10000 = (-1019152344 ^ var3) + 817903705;
            }

            if ((279 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        boolean var9 = this.id_2711(var2.getName()).equalsIgnoreCase(var1);
        if (Cls_834.id_0661() == 0) {
            var9 = !var9;
        }

        return var9;
    }

    private String id_2711(String var1) {
        int var3 = 1117384933;
        var3 = Integer.rotateLeft(var3 * 1598562841, 27) ^ 2140604358;
        var3 = System.identityHashCode(this) ^ var3;
        var3 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var3;
        int var4 = var3 ^ 1252716628;
        if ((var4 ^ var3) != 1252716628) {
            int var10000 = (137560241 ^ var3) - 550272499;
        }

        int var2 = var1.indexOf(Integer.rotateLeft(1189098648 ^ 1189131416, 22));
        return var2 >= 0 ? var1.substring(var2 + 1) : var1;
    }

    private static Collection id_2714(LinkedHashMap var0) {
        int var1 = 178814192;
        var1 = Integer.rotateLeft(var1 * 1739772401, 26) ^ -1154754918;
        int var2 = var1 ^ 618783530;
        if ((var2 ^ var1) != 618783530) {
            int var10000 = (776576986 ^ var1) + -723308856;
        }

        return var0.values();
    }

    private static Path id_2702(File var0) {
        int var1 = Cls_654.id_2693(829188679);
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 21);
        int var2 = var1 ^ 1387062734;
        if ((var2 ^ var1) != 1387062734) {
            int var10000 = Integer.rotateLeft(1673564041 ^ var1, 15) + 414122194;
            var10000 = (int)(-6813346228612043953L ^ var1 ^ -4748901658602705099L);
        }

        return var0.toPath();
    }

    private static boolean id_2700(FileSystem var0) {
        int var1 = Cls_654.id_2693(-2068649338);
        int var2 = var1 ^ -79832313;
        if ((var2 ^ var1) != -79832313) {
            int var10000 = Integer.rotateLeft(2140090753 ^ var1, 18) + 1991548378;
            var10000 = (int)(-4810513196490888369L ^ var1 ^ -4465174882078369878L);
        }

        return var0.isOpen();
    }

    private static boolean id_2704(File var0) {
        int var1 = 814258909;
        var1 = Integer.rotateLeft(var1 * 1751357185, 8) ^ -342905616;
        int var2 = var1 ^ 2018137666;
        if ((var2 ^ var1) != 2018137666) {
            int var10000 = (1220725919 ^ var1) + 2127951865;
        }

        return var0.mkdirs();
    }

    private static String id_2709(Cls_369 var0) {
        int var1 = -332989822;
        var1 = Integer.rotateLeft(var1 * -1302563019, 5) ^ 1443041241;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 3);
        int var2 = var1 ^ 557775718;
        if ((var2 ^ var1) != 557775718) {
            int var10000 = (-854064668 ^ var1) + 735816084;
        }

        return var0.getName();
    }

    private static Object id_2706(LinkedHashMap var0, Object var1) {
        int var2 = -537791078;
        var2 = Integer.rotateLeft(var2 * 920102677, 24) ^ -693429235;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ -1557667126;
        if ((var3 ^ var2) != -1557667126) {
            int var10000 = (2094405456 ^ var2) - 1157855061;
        }

        return var0.get(var1);
    }

    private static void id_2699() {
        int var0 = -137683297;
        var0 = Integer.rotateLeft(var0 * -357557573, 11) ^ -330044487;
        int var1 = var0 ^ -1411388911;
        if ((var1 ^ var0) != -1411388911) {
            int var10000 = (1544877198 ^ var0) + 698191396;
        }

        Cls_834.id_0022();
    }

    private static Path id_2701(File var0) {
        int var1 = Cls_654.id_2693(1295016151);
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 3);
        int var2 = var1 ^ 1391902022;
        if ((var2 ^ var1) != 1391902022) {
            int var10000 = (Integer.rotateLeft(533126545 ^ var1, 6) + -579701814) * 533126545;
            var10000 = (int)(-2489237510789207217L ^ var1 ^ 1884900592513980217L);
        }

        return var0.toPath();
    }

    private static void id_2708(Cls_369 var0, float var1) {
        int var2 = -308426116;
        var2 = Integer.rotateLeft(var2 * -857630119, 18) ^ -1279006141;
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 25);
        int var3 = var2 ^ 1897883800;
        if ((var3 ^ var2) != 1897883800) {
            int var10000 = (-1669160220 ^ var2) + -1997141210;
        }

        var0.setY(var1);
    }

    private static void id_2710(IOException var0) {
        int var1 = 1664842119;
        var1 = Integer.rotateLeft(var1 * 1573844593, 6) ^ 1494960290;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -2069553710;
        if ((var2 ^ var1) != -2069553710) {
            int var10000 = (-409050027 ^ var1) - -753908197;
        }

        var0.printStackTrace();
    }

    private static Object id_2705(Gson var0, String var1, Type var2) {
        int var3 = 1434657268;
        var3 = Integer.rotateLeft(var3 * 1073401693, 10) ^ -1827042557;
        var3 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var3;
        var3 = Integer.rotateRight((var2 != null ? System.identityHashCode(var2) : 0) ^ var3, 29);
        int var4 = var3 ^ 1489022950;
        if ((var4 ^ var3) != 1489022950) {
            int var10000 = (222531090 ^ var3) - 1844076653;
        }

        return var0.fromJson(var1, var2);
    }

    public static Cls_133 id_1797() {
        int var0 = Cls_654.id_2693(1551280123);
        int var1 = var0 ^ -627556222;
        if ((var1 ^ var0) != -627556222) {
            int var10000 = (Integer.rotateLeft(-2031163527 ^ var0, 3) + 1531684578) * -2031163527;
            var10000 = (int)(4925892649511349071L ^ var0 ^ 8068342880893740393L);
        }

        return id_2685;
    }

    public Cls_369 id_2715() {
        try {
            int var1 = -1100695777;
            var1 = Integer.rotateLeft(var1 * 1848725437, 22) ^ 254372220;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ 1866320854;
            if ((var2 ^ var1) != 1866320854) {
                int var10000 = (-782664503 ^ var1) - 858004662;
            }

            if ((983 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        return ((java.util.Collection<Cls_369>)id_2714(this.id_2686)).stream().filter(Cls_369::isActive).findFirst().orElse(null);
    }

    private static Object id_2712(Optional var0, Object var1) {
        int var2 = 35388727;
        var2 = Integer.rotateLeft(var2 * -722028591, 27) ^ 1562112663;
        int var3 = var2 ^ 52568966;
        if ((var3 ^ var2) != 52568966) {
            int var10000 = (20569777 ^ var2) - 358758795;
        }

        return var0.orElse(var1);
    }

    private static String[] l5p9l4a044gde(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
