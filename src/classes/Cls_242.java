package us.m0vy.moondlc.m0vyguard;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.Optional;
import java.util.UUID;
import net.minecraft.class_320;
import net.minecraft.class_320.class_321;
import us.movy.moondlc.Moondlc;

@Cls_399(name = "client")
public class Cls_242 extends Cls_141 implements Cls_412 {
    private static final int id_4936 = -864217575;
    private static final int id_4937 = 447359761;
    private static final int id_4938 = -2146067036;
    private static final int id_4939 = -768889997;
    private static final int vq15o24 = -1178529384;
    private static final int pp74f0qiqojwf = 296799771;



    private static CallSite k097gmawbr6(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ vq15o24 ^ var1.hashCode()) + var5 + pp74f0qiqojwf + var8 ^ vq15o24, 21) + pp74f0qiqojwf
                );
            }

            String[] var9 = cw7uilqkdv(new String(var7));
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

    private static String id_4940(Cls_410 var0) {
        int var1 = -1706112033;
        var1 = Integer.rotateLeft(var1 * -377677775, 14) ^ -1570071949;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 19);
        int var2 = var1 ^ 2142593392;
        if ((var2 ^ var1) != 2142593392) {
            int var10000 = (-436491601 ^ var1) + 1600412088;
        }

        return var0.name();
    }

    @Override
    public void id_2787() {
        int var6 = 1523601680;
        var6 = Integer.rotateLeft(var6 * 1414059765, 12) ^ 1302085808;
        var6 = System.identityHashCode(this) ^ var6;
        int var7 = var6 ^ -638740516;
        if ((var7 ^ var6) != -638740516) {
            int var10000 = (-2093103412 ^ var6) - 504109640;
        }

        JsonObject var1 = new JsonObject();
        var1.addProperty(
            id_4941("\u1978┫懃궎\ue824㓱炃뽑", id_4942(1272249002) ^ 325877587, -1397936542 - -1891855135, -1466713027 + 1633622975), mc.method_1548().method_1676()
        );
        id_4943(
            var1,
            id_4944("淓冚ᕩ\ud93b鲅", -1475660541 - -680541296, 29861314 - -543434103, id_4945(-127849595) ^ -1473883677),
            id_4940(Moondlc.getInstance().getThemeManager().id_2364())
        );
        var1.addProperty(
            id_4941("舥빲瀞㛂獻꾰", id_4946(-1080455368 ^ 1133737516, 3), Integer.reverse(1170893617) ^ -1306435664, 1628833877 ^ 1759829929),
            id_4947(id_4948(Moondlc.getInstance()))
        );
        var1.add("hudElements", id_4949(this));
        var1.add("colorPickerPresets", this.id_4950());
        String var2 = Cls_067.id_0873().id_1378();
        if (var2 != null) {
            id_4951(var1, "lastConfig", var2);
        }

        try {
            FileWriter var3 = new FileWriter(this.id_2781);

            try {
                var3.write(id_4078(Cls_586.id_4952, var1));
            } catch (Throwable var9) {
                try {
                    var3.close();
                } catch (Throwable var8) {
                    var9.addSuppressed(var8);
                }

                throw var9;
            }

            id_4953(var3);
        } catch (Exception var10) {
            var10.printStackTrace();
        }
    }

    @Override
    public void id_1431() {
        try {
            int var5 = 844832945;
            var5 = Integer.rotateLeft(var5 * 590114349, 16) ^ -1012836574;
            int var6 = var5 ^ 1962703311;
            if ((var6 ^ var5) != 1962703311) {
                int var10000 = (1185372542 ^ var5) - 945694626;
            }

            if (!Cls_834.id_0021()) {
                Cls_834.id_0022();
            }

            try (FileReader var1 = new FileReader(this.id_2786())) {
                JsonObject var2 = (JsonObject)Cls_586.id_4952.fromJson(var1, JsonObject.class);
                if (var2.has("username")) {
                    String var3 = id_4954(var2, "username").getAsString();
                    new class_320(var3, UUID.randomUUID(), "", Optional.empty(), Optional.empty(), class_321.field_1988);
                }

                if (id_4955(var2, "theme")) {
                    String var11 = var2.get("theme").getAsString();

                    try {
                        Cls_410 var4 = id_4956(var11);
                        Moondlc.getInstance().getThemeManager().id_2503(var4);
                    } catch (IllegalArgumentException var8) {
                        id_4088(Moondlc.getInstance()).id_2503(Cls_410.id_0523);
                    }
                }

                if (var2.has("prefix")) {
                    id_4957(Moondlc.getInstance()).id_4958(var2.get("prefix").getAsString());
                }

                if (var2.has("colorPickerPresets")) {
                    this.id_4959(var2.getAsJsonArray("colorPickerPresets"));
                }

                if (id_4960(var2, id_4941("첰\uf0e8됄硙㷘\ue12eꕑ檃⸺퉮", id_4961(-1972705789 ^ -723577620, 9), -906618072 + 1209678097, 1983715333 - 928844512))) {
                    String var12 = var2.get(
                            id_4962("歚圂Ꮾ\udfb3騲䛄ʻ쵩觐疄", Integer.reverse(1199020764) ^ 1518651923, -719946296 - 459057597, id_4963(71828888 ^ -1135915817, 26))
                        )
                        .getAsString();
                    if (Cls_067.id_0873().id_1375(var12)) {
                        Cls_067.id_0873().id_0874(var12);
                    }
                }
            }
        } catch (Exception var10) {
            var10.printStackTrace();
        }
    }

    private static CallSite Cls_355(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -14062396;
            var15 = Integer.rotateLeft(var15 * 1492723047, 28) ^ -1623479533;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            var15 = (var3 != null ? System.identityHashCode(var3) : 0) ^ var15;
            int var16 = var15 ^ -1729609052;
            if ((var16 ^ var15) != -1729609052) {
                int var10000 = (1740713568 ^ var15) + 1165925432;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_4938 ^ var1.hashCode() ^ var5 + id_4939 + var8 * 1713696439) + id_4938) ^ id_4939);
            }

            String[] var9 = AntiBotModule(new String(var7));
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

    private static String id_4964(String var0, int var1, int var2, int var3) {
        int var4 = -244698199;
        var4 = Integer.rotateLeft(var4 * -824484947, 23) ^ -1676005371;
        var4 = Integer.rotateLeft(var1 ^ var4, 16);
        var4 = Integer.rotateLeft(var2 ^ var4, 5);
        int var5 = var4 ^ -1368472869;
        if ((var5 ^ var4) != -1368472869) {
            int var10000 = (1594159474 ^ var4) - 348742387;
        }

        return id_4941(var0, var1, var2, var3);
    }

    private static int id_4961(int var0, int var1) {
        int var2 = -582814086;
        var2 = Integer.rotateLeft(var2 * 1508281547, 6) ^ 782894038;
        var2 = Integer.rotateRight(var1 ^ var2, 8);
        int var3 = var2 ^ -2109875146;
        if ((var3 ^ var2) != -2109875146) {
            int var10000 = (1602169420 ^ var2) - -1602165549;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static boolean id_4960(JsonObject var0, String var1) {
        int var2 = -1952634692;
        var2 = Integer.rotateLeft(var2 * 2711341, 11) ^ -331870526;
        int var3 = var2 ^ -144580189;
        if ((var3 ^ var2) != -144580189) {
            int var10000 = (2096941343 ^ var2) - 129530629;
        }

        return var0.has(var1);
    }

    private static String id_4965(String var0, int var1, int var2, int var3) {
        int var4 = 1361271844;
        var4 = Integer.rotateLeft(var4 * 1095771377, 25) ^ -457141413;
        var4 = Integer.rotateRight(var1 ^ var4, 4);
        int var5 = var4 ^ -1232363846;
        if ((var5 ^ var4) != -1232363846) {
            int var10000 = (-408370530 ^ var4) + -1494923228;
        }

        return id_4941(var0, var1, var2, var3);
    }

    private static int id_4963(int var0, int var1) {
        int var2 = -1143372272;
        var2 = Integer.rotateLeft(var2 * -1684558239, 7) ^ 2117170054;
        var2 = var0 ^ var2;
        var2 = Integer.rotateLeft(var1 ^ var2, 8);
        int var3 = var2 ^ -952161314;
        if ((var3 ^ var2) != -952161314) {
            int var10000 = (2095492558 ^ var2) + 1017601321;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static int id_4945(int var0) {
        int var1 = Cls_309.id_4966(-1094229306);
        var1 = var0 ^ var1;
        int var2 = var1 ^ -917325867;
        if ((var2 ^ var1) != -917325867) {
            int var10000 = (Integer.rotateRight(2006308115 ^ var1, 17) + 2139253896) * 2006308115;
        }

        return Integer.reverse(var0);
    }

    private static String id_4944(String var0, int var1, int var2, int var3) {
        int var4 = Cls_309.id_4966(223339983);
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        int var5 = var4 ^ -406518251;
        if ((var5 ^ var4) != -406518251) {
            int var10000 = (Integer.rotateRight(-359996454 ^ var4, 16) + 1798256289) * -359996453;
        }

        return id_4941(var0, var1, var2, var3);
    }

    private static void id_4943(JsonObject var0, String var1, String var2) {
        int var3 = 1122923195;
        var3 = Integer.rotateLeft(var3 * 1955562521, 9) ^ -1501612599;
        var3 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var3, 29);
        var3 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var3;
        int var4 = var3 ^ -2430594;
        if ((var4 ^ var3) != -2430594) {
            int var10000 = (-1120625723 ^ var3) - 1880303207;
        }

        var0.addProperty(var1, var2);
    }

    private static String id_4967(String var0, int var1, int var2, int var3) {
        int var4 = -2043692418;
        var4 = Integer.rotateLeft(var4 * 1753248619, 25) ^ -1124030768;
        var4 = var1 ^ var4;
        int var5 = var4 ^ -629250307;
        if ((var5 ^ var4) != -629250307) {
            int var10000 = (1548868739 ^ var4) - 1426320580;
        }

        return id_4941(var0, var1, var2, var3);
    }

    private static int id_4942(int var0) {
        int var1 = -1358379222;
        var1 = Integer.rotateLeft(var1 * 1436112263, 25) ^ -498531629;
        var1 = var0 ^ var1;
        int var2 = var1 ^ 1585453222;
        if ((var2 ^ var1) != 1585453222) {
            int var10000 = (-242688116 ^ var1) - -729492671;
        }

        return Integer.reverse(var0);
    }

    private static String id_4968(String var0, int var1, int var2, int var3) {
        int var4 = 1579934842;
        var4 = Integer.rotateLeft(var4 * -1991077785, 19) ^ 905023829;
        var4 = Integer.rotateLeft(var2 ^ var4, 23);
        int var5 = var4 ^ -1214824007;
        if ((var5 ^ var4) != -1214824007) {
            int var10000 = (-373512765 ^ var4) - -1974320830;
        }

        return id_4941(var0, var1, var2, var3);
    }

    private JsonArray id_4969() {
        int var1 = -1155109421;
        var1 = Integer.rotateLeft(var1 * -1562939785, 8) ^ -21162937;
        int var2 = var1 ^ 324185607;
        if ((var2 ^ var1) != 324185607) {
            int var10000 = (-1468742700 ^ var1) - 723648361;
        }

        return new JsonArray();
    }

    private static void id_4951(JsonObject var0, String var1, String var2) {
        int var3 = -151109163;
        var3 = Integer.rotateLeft(var3 * -330108311, 23) ^ 1305699964;
        var3 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var3;
        int var4 = var3 ^ 1238954520;
        if ((var4 ^ var3) != 1238954520) {
            int var10000 = (-1087982643 ^ var3) - 1327403564;
        }

        var0.addProperty(var1, var2);
    }

    private static String id_4962(String var0, int var1, int var2, int var3) {
        int var4 = Cls_309.id_4966(516289658);
        var4 = Integer.rotateRight(var1 ^ var4, 14);
        var4 = var2 ^ var4;
        int var5 = var4 ^ 1792151739;
        if ((var5 ^ var4) != 1792151739) {
            int var10000 = Integer.rotateLeft(1947722945 ^ var4, 17) + 323113626;
            var10000 = (int)(-5285736140788929713L ^ var4 ^ 7532414525236625563L);
        }

        return id_4941(var0, var1, var2, var3);
    }

    private static String[] cw7uilqkdv(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static String id_4947(Cls_812 var0) {
        int var1 = Cls_309.id_4966(-1429679049);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 2128610459;
        if ((var2 ^ var1) != 2128610459) {
            int var10000 = Integer.rotateLeft(-735522644 ^ var1, 13) - -1253121009;
        }

        return var0.id_4970();
    }

    private static Cls_476 id_4088(Moondlc var0) {
        int var1 = -344538642;
        var1 = Integer.rotateLeft(var1 * -1104727767, 27) ^ -2038601506;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1449027200;
        if ((var2 ^ var1) != -1449027200) {
            int var10000 = (1121409134 ^ var1) - 1995060838;
        }

        return var0.getThemeManager();
    }

    private static String[] AntiBotModule(String var0) {
        int var5 = -1548627018;
        var5 = Integer.rotateLeft(var5 * 1561006227, 13) ^ -860841345;
        var5 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 16);
        int var6 = var5 ^ 883486766;
        if ((var6 ^ var5) != 883486766) {
            int var10000 = (-1759960168 ^ var5) - 2124081030;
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

    private static void id_4953(FileWriter var0) {
        int var1 = Cls_309.id_4966(573926126);
        int var2 = var1 ^ 1681960664;
        if ((var2 ^ var1) != 1681960664) {
            int var10000 = (Integer.rotateRight(1182123062 ^ var1, 11) - -1935646267) * 1182123063;
        }

        try {
            var0.close();
        } catch (java.io.IOException ignored) {
        }
    }

    private static JsonElement id_4954(JsonObject var0, String var1) {
        int var2 = 416752905;
        var2 = Integer.rotateLeft(var2 * -981658861, 6) ^ -1612015740;
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 19);
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 4);
        int var3 = var2 ^ -823236869;
        if ((var3 ^ var2) != -823236869) {
            int var10000 = (-700890126 ^ var2) + -1237448590;
        }

        return var0.get(var1);
    }

    private JsonArray id_4950() {
        int var1 = -624823164;
        var1 = Integer.rotateLeft(var1 * 732866231, 10) ^ 104890936;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 11);
        int var2 = var1 ^ 503328073;
        if ((var2 ^ var1) != 503328073) {
            int var10000 = (-993928755 ^ var1) + 937489967;
        }

        return new JsonArray();
    }

    private static int id_4946(int var0, int var1) {
        int var2 = -1554030591;
        var2 = Integer.rotateLeft(var2 * -847375151, 25) ^ 607247513;
        int var3 = var2 ^ -1699582787;
        if ((var3 ^ var2) != -1699582787) {
            int var10000 = (971836604 ^ var2) - -1535374019;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private void id_4959(JsonArray var1) {
        int var2 = -402408134;
        var2 = Integer.rotateLeft(var2 * -674773077, 16) ^ -452421355;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 5);
        int var3 = var2 ^ 240345504;
        if ((var3 ^ var2) != 240345504) {
            int var10000 = (-430908262 ^ var2) + -1133112377;
        }
    }

    private static Cls_812 id_4957(Moondlc var0) {
        int var1 = 2011478447;
        var1 = Integer.rotateLeft(var1 * -1649437437, 22) ^ -1418964606;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 23);
        int var2 = var1 ^ -1554946509;
        if ((var2 ^ var1) != -1554946509) {
            int var10000 = (-726278244 ^ var1) + 523241505;
        }

        return var0.getCommandManager();
    }

    private static JsonArray id_4949(Cls_242 var0) {
        int var1 = Cls_309.id_4966(-352931655);
        int var2 = var1 ^ -2095447910;
        if ((var2 ^ var1) != -2095447910) {
            int var10000 = Integer.rotateRight(1777119267 ^ var1, 16) + -670633096;
        }

        return var0.id_4969();
    }

    private static String id_4941(String var0, int var1, int var2, int var3) {
        int var6 = 552023019;
        var6 = Integer.rotateLeft(var6 * -362302349, 28) ^ -472980219;
        var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
        var6 = Integer.rotateRight(var1 ^ var6, 28);
        int var7 = var6 ^ -990882639;
        if ((var7 ^ var6) != -990882639) {
            int var10000 = (-468228262 ^ var6) - 2056862308;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 1598357444 ^ var2 ^ var5 * 1581990853 ^ id_4936, 4) ^ id_4937);
        }

        return new String(var4);
    }

    private static String id_4078(Gson var0, JsonElement var1) {
        int var2 = -1697363733;
        var2 = Integer.rotateLeft(var2 * 1873935253, 3) ^ -1712998723;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 5);
        int var3 = var2 ^ 1268201858;
        if ((var3 ^ var2) != 1268201858) {
            int var10000 = (-784109207 ^ var2) + -109467558;
        }

        return var0.toJson(var1);
    }

    private static Cls_812 id_4948(Moondlc var0) {
        int var1 = 1264106565;
        var1 = Integer.rotateLeft(var1 * -577626553, 11) ^ -214420431;
        int var2 = var1 ^ 1597519023;
        if ((var2 ^ var1) != 1597519023) {
            int var10000 = (341870826 ^ var1) + 163399962;
        }

        return var0.getCommandManager();
    }

    private static boolean id_4955(JsonObject var0, String var1) {
        int var2 = -1690267217;
        var2 = Integer.rotateLeft(var2 * -2058592581, 16) ^ -323688080;
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 15);
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 29);
        int var3 = var2 ^ -406703172;
        if ((var3 ^ var2) != -406703172) {
            int var10000 = (2088935955 ^ var2) - -1926985913;
        }

        return var0.has(var1);
    }

    private static Cls_410 id_4956(String var0) {
        int var1 = Cls_309.id_4966(-274815934);
        int var2 = var1 ^ -1716451176;
        if ((var2 ^ var1) != -1716451176) {
            int var10000 = (Integer.rotateRight(1982835930 ^ var1, 17) + 1411616161) * 1982835931;
        }

        return Cls_410.valueOf(var0);
    }
}
