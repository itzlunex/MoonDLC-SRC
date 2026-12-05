package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.List;
import net.minecraft.class_2561;

public class Cls_453 {
    private static final int Cls_799 = 815790446;
    private static final int id_7860 = -618345840;
    private static final int id_4815 = -725752314;
    private static final int id_4898 = -1406494806;
    private static final int cain6kz = -1301580968;
    private static final int t9oom2le = -954871766;



    private static boolean Cls_390(Cls_815 var0, String var1) {
        int var2 = 1924977135;
        var2 = Integer.rotateLeft(var2 * 2111019125, 11) ^ 593054692;
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 6);
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 29);
        int var3 = var2 ^ -648712993;
        if ((var3 ^ var2) != -648712993) {
            int var10000 = (-1410745040 ^ var2) + 644366582;
        }

        return var0.id_0150(var1);
    }

    private static class_2561 id_3424(String var0) {
        int var1 = -997384419;
        var1 = Integer.rotateLeft(var1 * -1742511919, 4) ^ -1059556147;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1819237522;
        if ((var2 ^ var1) != 1819237522) {
            int var10000 = (-1461566577 ^ var1) - -2083792258;
        }

        return class_2561.method_30163(var0);
    }

    private void id_4403(Cls_041 var1) {
        int var8 = Cls_422.id_3994(-1890109498);
        var8 = Integer.rotateRight(System.identityHashCode(this) ^ var8, 20);
        int var9 = var8 ^ 1022078574;
        if ((var9 ^ var8) != 1022078574) {
            int var10000 = Integer.rotateLeft(-1279485528 ^ var8, 9) + -936101229;
        }

        String var2 = (String)var1.arguments().get(0);
        String var3 = (String)id_7861(var1).get(1);
        Cls_815 var4 = Cls_815.id_7862();
        switch (var2.toLowerCase()) {
            case "add":
                if (var3 == null || var3.isBlank()) {
                    id_0847.id_0850(
                        class_2561.method_30163(
                            id_5767("莪ᗣ騹⺀닅㼾질城ᰲ遲id_7863素\uf778懚\ude50䩤", -369130843 - -692299368, id_7168(-1812071750) ^ -2000315490, -205271778 + -646774669)
                                .concat(" player name")
                        )
                    );
                    return;
                }

                if (Cls_390(var4, var3)) {
                    id_0847.id_0848(class_2561.method_30163("Player is already".concat(" in the staff list.")));
                } else {
                    id_7864(var4, var3);
                    id_0847.id_0848(class_2561.method_30163(var3 + " added to the staff list."));
                }
                break;
            case "remove":
            case "del":
            case "delete":
                if (var3 == null || var3.isBlank()) {
                    id_0847.id_0850(id_7865("Please specify a player name"));
                    return;
                }

                if (!id_7866(var4, var3)) {
                    id_0847.id_0850(
                        id_7867(
                            id_7868(
                                "ꐤ㑭릳༖镝ᚧ\ue246繝쮣䇭\udb0a겡\u20ff衘㖐ꏯ⤄튘䛬쩿羜\ueded朳Ⴣ賏㰽끻⟑\udd26༽髂☒뉧㧕䍜",
                                Integer.reverse(1676609618) ^ 167607015,
                                id_7869(131561445) ^ -1532806212,
                                Integer.rotateLeft(563828063 ^ -89320853, 22)
                            )
                        )
                    );
                } else {
                    id_7870(var4, var3);
                    id_7871(id_3424(var3 + " removed from the staff list."));
                }
                break;
            case "clear":
                var4.Cls_534();
                id_0847.id_0848(
                    class_2561.method_30163(
                        id_5767("᮷跥ร몙⋎꽥嶚쏊琯\uf87d", 117789087 ^ -1106245868, Integer.reverse(275339442) ^ 616872801, id_7872(-235754616 ^ -952157627, 24))
                            .concat(" cleared.")
                    )
                );
                break;
            case "list":
                List var7 = var4.id_4068();
                if (var7.isEmpty()) {
                    id_7873(class_2561.method_30163("Staff list is empty."));
                } else {
                    id_0847.id_0848(class_2561.method_30163("Staff list: " + String.join(", ", var7)));
                }
        }
    }

    private static int id_7872(int var0, int var1) {
        int var2 = 245128710;
        var2 = Integer.rotateLeft(var2 * -548135041, 16) ^ -702805312;
        var2 = var0 ^ var2;
        int var3 = var2 ^ -87405310;
        if ((var3 ^ var2) != -87405310) {
            int var10000 = (-195685628 ^ var2) - 1686386283;
        }

        return Integer.rotateLeft(var0, var1);
    }

    public Cls_046 id_6082() {
        int var1 = Cls_422.id_3994(1230495285);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 22);
        int var2 = var1 ^ 139490305;
        if ((var2 ^ var1) != 139490305) {
            int var10000 = (Integer.rotateLeft(1091021364 ^ var1, 11) - -464831609) * 1091021365;
        }

        return id_7874(
            Cls_104.id_0856(
                id_5767("᧶辄B듸Ⴏ鵗", id_5267(1698399303) ^ -497101181, Integer.rotateLeft(-954017702 ^ -129321068, 30), Integer.rotateLeft(-2067107510 ^ -719077941, 18)),
                this::id_7875
            )
        );
    }

    private static int id_5267(int var0) {
        int var1 = -1590873667;
        var1 = Integer.rotateLeft(var1 * -1980015343, 22) ^ -1571715033;
        var1 = var0 ^ var1;
        int var2 = var1 ^ -464671980;
        if ((var2 ^ var1) != -464671980) {
            int var10000 = (1163958953 ^ var1) - -1098371040;
        }

        return Integer.reverse(var0);
    }

    private static String id_7642(String var0, int var1, int var2, int var3) {
        int var4 = -89803378;
        var4 = Integer.rotateLeft(var4 * -460560001, 26) ^ 696298516;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = Integer.rotateRight(var1 ^ var4, 5);
        int var5 = var4 ^ -1249312534;
        if ((var5 ^ var4) != -1249312534) {
            int var10000 = (1328330084 ^ var4) - 74227540;
        }

        return id_5767(var0, var1, var2, var3);
    }

    private static Cls_046 id_7874(Cls_104 var0) {
        int var1 = 315635165;
        var1 = Integer.rotateLeft(var1 * -1155280585, 4) ^ -1591014406;
        int var2 = var1 ^ 1729682880;
        if ((var2 ^ var1) != 1729682880) {
            int var10000 = (1976100893 ^ var1) + 812039855;
        }

        return var0.id_0839();
    }

    private static void id_7876(Cls_142 var0) {
        int var1 = Cls_422.id_3994(-370648509);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1845775082;
        if ((var2 ^ var1) != 1845775082) {
            int var10000 = Integer.rotateLeft(-2014572375 ^ var1, 3) + 2046010290;
            var10000 = (int)(4998642179960531791L ^ var1 ^ -9198458090444740756L);
        }

        var0.id_0827().id_0828(Cls_714::Cls_521);
    }

    private static int id_7869(int var0) {
        int var1 = 402830057;
        var1 = Integer.rotateLeft(var1 * -720107339, 10) ^ 666138911;
        var1 = var0 ^ var1;
        int var2 = var1 ^ 923035534;
        if ((var2 ^ var1) != 923035534) {
            int var10000 = (788976999 ^ var1) - -1599052796;
        }

        return Integer.reverse(var0);
    }

    private static void id_7864(Cls_815 var0, String var1) {
        int var2 = 1312131536;
        var2 = Integer.rotateLeft(var2 * 1290396635, 10) ^ -447694166;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ -540862286;
        if ((var3 ^ var2) != -540862286) {
            int var10000 = (-1846111902 ^ var2) - 909242740;
        }

        var0.id_3367(var1);
    }

    private static void id_7871(class_2561 var0) {
        int var1 = -416371169;
        var1 = Integer.rotateLeft(var1 * -140825663, 16) ^ -1795666915;
        int var2 = var1 ^ -1532807156;
        if ((var2 ^ var1) != -1532807156) {
            int var10000 = (1133352467 ^ var1) + -1298032599;
        }

        id_0847.id_0848(var0);
    }

    private static boolean id_7870(Cls_815 var0, String var1) {
        int var2 = Cls_422.id_3994(-2087542591);
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 8);
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 13);
        int var3 = var2 ^ -1077776402;
        if ((var3 ^ var2) != -1077776402) {
            int var10000 = Integer.rotateRight(1011928879 ^ var2, 10) - 1378268652;
        }

        return var0.id_5898(var1);
    }

    private static void id_7873(class_2561 var0) {
        int var1 = -673308138;
        var1 = Integer.rotateLeft(var1 * -16890527, 19) ^ 1942148989;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1169403094;
        if ((var2 ^ var1) != 1169403094) {
            int var10000 = (-1838313792 ^ var1) - 553868983;
        }

        id_0847.id_0848(var0);
    }

    private static String id_7877(String var0, int var1, int var2, int var3) {
        int var4 = 1376202678;
        var4 = Integer.rotateLeft(var4 * 598091263, 17) ^ 1912371651;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = Integer.rotateLeft(var1 ^ var4, 7);
        int var5 = var4 ^ -1355189997;
        if ((var5 ^ var4) != -1355189997) {
            int var10000 = (-46244187 ^ var4) + -1361817380;
        }

        return id_5767(var0, var1, var2, var3);
    }

    private static class_2561 id_7865(String var0) {
        int var1 = 1812761147;
        var1 = Integer.rotateLeft(var1 * -1072167549, 18) ^ 604339387;
        int var2 = var1 ^ 29503771;
        if ((var2 ^ var1) != 29503771) {
            int var10000 = (1842264864 ^ var1) - -1586773422;
        }

        return class_2561.method_30163(var0);
    }

    private static List id_7861(Cls_041 var0) {
        int var1 = 979183799;
        var1 = Integer.rotateLeft(var1 * -1184799981, 12) ^ -954618019;
        int var2 = var1 ^ -704370861;
        if ((var2 ^ var1) != -704370861) {
            int var10000 = (-329707548 ^ var1) - -1031936335;
        }

        return var0.arguments();
    }

    private static int id_7168(int var0) {
        int var1 = Cls_422.id_3994(437055789);
        var1 = var0 ^ var1;
        int var2 = var1 ^ -900881868;
        if ((var2 ^ var1) != -900881868) {
            int var10000 = (Integer.rotateLeft(-801025255 ^ var1, 13) + 1011265346) * -801025255;
            var10000 = (int)(1365713443752307535L ^ var1 ^ 520309905420814390L);
        }

        return Integer.reverse(var0);
    }

    private static class_2561 id_7867(String var0) {
        int var1 = 1307086864;
        var1 = Integer.rotateLeft(var1 * -872453215, 5) ^ 1823825934;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1125903017;
        if ((var2 ^ var1) != -1125903017) {
            int var10000 = (-250837689 ^ var1) - -136906914;
        }

        return class_2561.method_30163(var0);
    }

    private static String id_7878(String var0, int var1, int var2, int var3) {
        int var4 = -864788012;
        var4 = Integer.rotateLeft(var4 * 1740120333, 13) ^ 567616824;
        var4 = Integer.rotateRight(var1 ^ var4, 14);
        var4 = Integer.rotateLeft(var2 ^ var4, 3);
        int var5 = var4 ^ -861869732;
        if ((var5 ^ var4) != -861869732) {
            int var10000 = (13928584 ^ var4) - 1439248502;
        }

        return id_5767(var0, var1, var2, var3);
    }

    private static String[] id_7879(String var0) {
        int var5 = 2023949370;
        var5 = Integer.rotateLeft(var5 * -1438844673, 25) ^ -610590881;
        var5 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 19);
        int var6 = var5 ^ -1241693211;
        if ((var6 ^ var5) != -1241693211) {
            int var10000 = (-849459233 ^ var5) + -1860206923;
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

    private static String id_7868(String var0, int var1, int var2, int var3) {
        int var4 = Cls_422.id_3994(-1198610040);
        var4 = var3 ^ var4;
        int var5 = var4 ^ 775793753;
        if ((var5 ^ var4) != 775793753) {
            int var10000 = (Integer.rotateLeft(-1766652463 ^ var4, 5) + 1141592970) * -1766652463;
            var10000 = (int)(6053308404931554127L ^ var4 ^ -6149521142714923566L);
        }

        return id_5767(var0, var1, var2, var3);
    }

    private static String id_7880(String var0, int var1, int var2, int var3) {
        int var4 = -184576398;
        var4 = Integer.rotateLeft(var4 * -500997203, 11) ^ -990492122;
        var4 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 18);
        var4 = Integer.rotateLeft(var2 ^ var4, 8);
        int var5 = var4 ^ 1531705870;
        if ((var5 ^ var4) != 1531705870) {
            int var10000 = (-1347130244 ^ var4) + -1016271308;
        }

        return id_5767(var0, var1, var2, var3);
    }

    private static boolean id_7866(Cls_815 var0, String var1) {
        int var2 = -249370370;
        var2 = Integer.rotateLeft(var2 * 111777735, 10) ^ 730442699;
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 14);
        int var3 = var2 ^ 1341128279;
        if ((var3 ^ var2) != 1341128279) {
            int var10000 = (-1093855575 ^ var2) + 730788756;
        }

        return var0.id_0150(var1);
    }

    private static void id_7881(Cls_142 var0) {
        int var1 = 1209289846;
        var1 = Integer.rotateLeft(var1 * -1785247945, 23) ^ -994694504;
        int var2 = var1 ^ -675019238;
        if ((var2 ^ var1) != -675019238) {
            int var10000 = (-1613739412 ^ var1) + 417248900;
        }

        String[] var10001 = new String[-1449474061 ^ -1449474059];
        var10001[0] = "add";
        var10001[1] = "remove";
        var10001[2] = "del";
        var10001[3] = "delete";
        var10001[4] = "clear";
        var10001[5] = "list";
        var0.id_0831(var10001);
    }

    private static String id_5767(String var0, int var1, int var2, int var3) {
        int var6 = -1703178732;
        var6 = Integer.rotateLeft(var6 * 44334921, 25) ^ 1913858619;
        var6 = Integer.rotateLeft(var1 ^ var6, 26);
        var6 = var3 ^ var6;
        int var7 = var6 ^ -1342670236;
        if ((var7 ^ var6) != -1342670236) {
            int var10000 = (897840240 ^ var6) + -452191080;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1303543007 ^ var2 - var5) + id_7860, 24) ^ Cls_799 + var5 * -64785235);
        }

        return new String(var4);
    }

    private static CallSite xh2x618vt(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ cain6kz ^ var1.hashCode()) + var5 + t9oom2le + var8 ^ cain6kz, 9) + t9oom2le);
            }

            String[] var9 = ptac1csh5jp(new String(var7));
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

    private static CallSite id_7882(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -259815894;
            var15 = Integer.rotateLeft(var15 * -1055266475, 11) ^ 2046741494;
            var15 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 4);
            var15 = Integer.rotateLeft(var5 ^ var15, 11);
            int var16 = var15 ^ -523327081;
            if ((var16 ^ var15) != -523327081) {
                int var10000 = (273493949 ^ var15) + -1142681628;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_4815 ^ var1.hashCode() ^ var5 + id_4898 + var8 * -206595731) + id_4815) ^ id_4898);
            }

            String[] var9 = id_7879(new String(var7));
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

    private void id_7875(Cls_104 var1) {
        int var2 = Cls_422.id_3994(375554122);
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ 581765252;
        if ((var3 ^ var2) != 581765252) {
            int var10000 = Integer.rotateRight(886016206 ^ var2, 9) - 1769943085;
        }

        var1.VehicleBoostModule("staff", "lohi").WaypointsModule("Controls the ".concat("staff list")).id_0854("action", Cls_453::id_7881).id_0854("player", Cls_453::id_7876).id_0855(this::id_4403);
    }

    private static String[] ptac1csh5jp(String var0) {
        return var0.split("\u0003\u0012", -1);
    }
}
