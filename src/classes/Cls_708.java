package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;

public class Cls_708 {
    private static final Cls_708 INSTANCE = new Cls_708();
    private static final HttpClient id_3937 = HttpClient.newHttpClient();
    private final Map id_10472 = new ConcurrentHashMap();
    private volatile Cls_472 id_10473 = null;
    private volatile String Cls_239 = "";
    private volatile boolean id_3940 = false;
    private static final int id_10227 = 913641759;
    private static final int id_10474 = -2134892896;
    private static final int id_2367 = -812273174;
    private static final int id_7084 = -1997780463;
    private static final int wz51gvhw7e = -401637410;
    private static final int jfqim17g = 1858201653;

    private Cls_708() {
    }



    public static String[] Cls_478(String var0, String var1) {
        int var7 = -1398172031;
        var7 = Integer.rotateLeft(var7 * 1452655833, 27) ^ 1749408155;
        var7 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var7, 4);
        int var8 = var7 ^ -490778105;
        if ((var8 ^ var7) != -490778105) {
            int var10000 = (1310114950 ^ var7) - 1406218638;
        }

        String var2 = var0 != null ? var0.trim() : "";
        String var3 = var1 != null ? var1.trim() : "";
        var3 = var3.replaceAll("[–—―−ー]", "-");
        var2 = var2.replaceAll("[–—―−ー]", "-");
        var3 = var3.replaceAll("(?i)\\s*\\|\\s*(Stream|Listen).*SoundCloud.*$", "");
        var3 = var3.replaceAll("(?i)\\s*on\\s+SoundCloud.*$", "");
        var3 = var3.replaceAll("(?i)^Stre".concat("am\\s+"), "");
        var3 = var3.replaceAll("(?i)^Listen".concat("\\s+to\\s+"), "");
        var3 = var3.replaceAll("(?i)^Free\\s+DL\\s*[:\\-]?\\s*", "");
        if (var2.matches("(?i)^(SoundCloud|Google Chrome.*|Microsoft Edg".concat("e|Brave|Firefox|Opera.*|Vivaldi|Arc|Chrome.*)$"))) {
            var2 = "";
        }

        if (var3.matches("(?i).+\\".concat("s+by\\s+.+"))) {
            int var4 = var3.toLowerCase().lastIndexOf(" by ");
            String var5 = var3.substring(0, var4).trim();
            String var6 = var3.substring(var4 + 4).trim();
            if (!var5.isEmpty() && !var6.isEmpty()) {
                var3 = var5;
                if (var2.isEmpty()) {
                    var2 = var6;
                }
            }
        }

        if (var3.contains(" - ")) {
            String[] var18 = var3.split("\\s*-\\s*", 2);
            if (var18.length == 2) {
                if (var2.isEmpty()) {
                    var2 = var18[0].trim();
                }

                var3 = var18[1].trim();
            }
        }

        var3 = id_10475(var3);
        var2 = id_10475(var2);
        return new String[]{var2, var3};
    }

    private Cls_472 id_10476(String var1, String var2, String var3, long var4, String var6) {
        try {
            int var13 = 1135539072;
            var13 = Integer.rotateLeft(var13 * 1577408533, 28) ^ 1356647270;
            var13 = Integer.rotateRight(System.identityHashCode(this) ^ var13, 3);
            var13 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var13, 13);
            int var14 = var13 ^ 227866524;
            if ((var14 ^ var13) != 227866524) {
                int var10000 = (1312424988 ^ var13) - 1152875748;
            }

            JsonElement var7 = JsonParser.parseString(var6);
            if (var7.isJsonArray()) {
                for (JsonElement var10 : var7.getAsJsonArray()) {
                    if (var10.isJsonObject()) {
                        JsonObject var11 = var10.getAsJsonObject();
                        if (var11.has("syncedL".concat("yrics")) && !var11.get("syncedL".concat("yrics")).isJsonNull()) {
                            String var12 = var11.get("syncedLyrics").getAsString();
                            if (var12 != null && !var12.trim().isEmpty()) {
                                return Cls_472.id_6959(var1, var2, var3, var4, var12);
                            }
                        }
                    }
                }
            }
        } catch (Exception var15) {
        }

        return null;
    }

    private String id_10477(String var1) {
        int var2 = 254648899;
        var2 = Integer.rotateLeft(var2 * -1741420149, 16) ^ 1301617827;
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 10);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -823202045;
        if ((var3 ^ var2) != -823202045) {
            int var10000 = (-1044165312 ^ var2) - -1275487523;
        }

        return URLEncoder.encode(var1, StandardCharsets.UTF_8);
    }

    private String id_10478(String var1) {
        try {
            int var4 = 34556457;
            var4 = Integer.rotateLeft(var4 * -462433873, 17) ^ 867942333;
            var4 = Integer.rotateLeft(System.identityHashCode(this) ^ var4, 15);
            var4 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var4, 14);
            int var5 = var4 ^ -1444250838;
            if ((var5 ^ var4) != -1444250838) {
                int var10000 = (-1411043069 ^ var4) + 1530344300;
            }

            HttpRequest var2 = HttpRequest.newBuilder()
                .uri(URI.create(var1))
                .header(
                    "User-Agent",
                    "Mozilla/5.0 (Windows NT 10.0; Win64; x6".concat("4) AppleWebKit/537.36 (KHTML, like Ge").concat("cko) Chrome/120.0.0.0 Safari/537.36")
                )
                .header("Accept", "application/jso".concat("n, text/plain, */*"))
                .timeout(Duration.ofSeconds(6791183686162532239L ^ 6791183686162532235L))
                .GET()
                .build();
            HttpResponse var3 = id_3937.send(var2, BodyHandlers.ofString());
            if (var3.statusCode() == 1505628885 + -1505628685) {
                return (String)var3.body();
            }
        } catch (Exception var6) {
        }

        return null;
    }

    private static String id_10475(String var0) {
        String var2 = null;
        int var5 = 0;
        int var3 = -398382154;
        var3 = Integer.rotateLeft(var3 * 461066175, 27) ^ 714208243;
        var3 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var3, 25);
        int var4 = (var3 ^ 1032266899 ^ -1923354853) + -1923354853;

        while (true) {
            var5 = var4 - -1923354853 ^ -1923354853 ^ var3;
            if (var5 > 1032266899) {
                if (var5 > 1293972479) {
                    if (var5 > 1610287625) {
                        if (var5 == 2122163578) {
                            int var45 = (Integer.rotateRight(342116570 ^ var3, 5) + 2088923553) * 342116571;

                            try {
                                var5 -= 3;
                                if ((-3241415853735538357L ^ var3 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var4 = (var3 ^ 1032266899 ^ -1923354853) + -1923354853 + -1522526685 - -1522526685;
                            } catch (NoSuchElementException var9) {
                                var4 = (var3 ^ 1032266899 ^ -1923354853) + -1923354853;
                            }

                            var5 += 3;
                            continue;
                        }

                        if (var5 == 2128803746) {
                            int var10000 = (Integer.rotateLeft(-2072611012 ^ var3, 3) - 246812543) * -2072611011;
                            var4 = (int)((var3 ^ -484741953 ^ -1923354853) + -1923354853 ^ 8108222544406360170L ^ 8108222544406360170L);
                            var10000 = (Integer.rotateRight(950635290 ^ var3, 10) + -521832607) * 950635291;

                            try {
                                var5 -= 3;
                                if ((1982313293260508279L ^ var3 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var4 = (var3 ^ 1032266899 ^ -1923354853) + -1923354853 + 1219004767 - 1219004767;
                            } catch (IllegalStateException var6) {
                                var4 = (int)((var3 ^ 1032266899 ^ -1923354853) + -1923354853 ^ -2480663806595897103L ^ -2480663806595897103L);
                            }

                            var5 += 5;
                            continue;
                        }
                    } else {
                        if (var5 == 1326106002) {
                            return var2;
                        }

                        if (var5 == 1610287625) {
                            int var46 = (Integer.rotateLeft(83133721 ^ var3, 3) + -1644577470) * 83133721;
                            var46 = (int)(-4159589771542992049L ^ var3 ^ -6108988746068647587L);
                            var4 = (int)((var3 ^ -1832822348 ^ -1923354853) + -1923354853 ^ 1869331809858487004L ^ 1869331809858487004L);
                            var46 = (Integer.rotateLeft(-1499641963 ^ var3, 7) - 828983878) * -1499641963;
                            var46 = (int)(7219245636130237263L ^ var3 ^ 3323800673458939278L);

                            try {
                                var4 = (var3 ^ 1032266899 ^ -1923354853) + -1923354853 ^ 453942785 ^ 453942785;
                            } catch (ArithmeticException var8) {
                                var4 = Integer.reverse(Integer.reverse((var3 ^ 1032266899 ^ -1923354853) + -1923354853));
                            }
                            continue;
                        }
                    }
                } else if (var5 > 1179437032) {
                    if (var5 == 1205795918) {
                        int var54 = Integer.rotateLeft(-894421215 ^ var3, 12) + -1884009414;
                        var54 = (int)(577192048463244111L ^ var3 ^ -3510411761075765804L);
                        var4 = (int)((var3 ^ -1888340657 ^ -1923354853) + -1923354853 ^ 5105973662173826750L ^ 5105973662173826750L);
                        var54 = Integer.rotateRight(71576103 ^ var3, 3) - -2002863628;
                        var4 = Integer.reverse(Integer.reverse((var3 ^ 1032266899 ^ -1923354853) + -1923354853));
                        var54 = Integer.rotateLeft(-1852350687 ^ var3, 5) + -1515051974;
                        var54 = (int)(5991459982515956559L ^ var3 ^ 2254195761958423450L);
                        var5 += 5;
                        continue;
                    }

                    if (var5 == 1293972479) {
                        int var52 = (Integer.rotateRight(-925022118 ^ var3, 12) + 1462329889) * -925022117;
                        String var1 = var0;
                        var1 = var1.replaceAll("(?i)\\s*[\\[\\(](feat|ft)\\.?\\s+[^\\]\\)]+[\\]\\)]", "");
                        var1 = var1.replaceAll(
                            "(?i)\\s*[\\[\\(](official\\s+)?(music\\s+)?(video|audio|lyrics?|lyric\\s+video|visualizer|hd|4k|extended|clip|stream|free\\s+download|free\\s+dl|hq|out\\s+now|full\\s+song|visuals)[\\]\\)]",
                            ""
                        );
                        var1 = var1.replaceAll("(?i)\\s*\\(prod".concat("\\.?\\s+[^\\)]+\\)"), "");
                        var1 = var1.replaceAll("(?i)\\s*\\[(".concat("prod|prod\\.?\\").concat("s+by)[^\\]]+\\]"), "");
                        var1 = var1.replaceAll("(?i)\\s*[\\[\\(][^\\]\\)]*remaster[^\\]\\)]*[\\]\\)]", "");
                        var1 = var1.replaceAll("(?i)\\s*-\\s*re".concat("master(ed)?.*$"), "");
                        var1 = var1.replaceAll("(?i)\\s*-\\s*o".concat("fficial.*$"), "");
                        var1 = var1.replaceAll("(?i)\\s*\\[[^\\]]*\\]", "");
                        var1 = var1.replaceAll("(?i)\\s*【[^】]*】", "");
                        var1 = var1.replaceAll("(?i)\\s".concat("*「[^」]*」"), "");
                        var1 = var1.replaceAll("^[\"']+|[\"']+$", "");
                        var2 = var1.trim();
                        if (!id_6805.id_10479(var3, 8736682)) {
                            var52 = (Integer.rotateLeft(1334807096 ^ var3, 12) + -1497408509) * 1334807097;
                        }

                        var4 = (var3 ^ 1326106002 ^ -1923354853) + -1923354853 ^ 1683744947 ^ 1683744947;
                        var5 += 2;
                        continue;
                    }

                    int var50 = (Integer.rotateLeft(-1344746659 ^ var3, 8) - 1335771006) * -1344746659;
                    var50 = (int)(7884225561325005647L ^ var3 ^ 4012851416446629637L);
                } else {
                    if (var5 == 1087479986) {
                        int var62 = Integer.rotateLeft(1543597577 ^ var3, 14) + 680129106;
                        var62 = (int)(-7011048864646632625L ^ var3 ^ 9014098802641506486L);
                        if (!id_6805.id_10479(var3, 1023756638)) {
                            var62 = Integer.rotateLeft(8547789 ^ var3, 3) - 338225934;
                            var62 = (int)(-4453844595241587889L ^ var3 ^ 8831703017732975024L);
                        }

                        var4 = (int)((var3 ^ 1032266899 ^ -1923354853) + -1923354853 ^ 6410106853725395750L ^ 6410106853725395750L);
                        var5 += 3;
                        continue;
                    }

                    if (var5 == 1179437032) {
                        int var60 = Integer.rotateLeft(1268085537 ^ var3, 12) + 729190458;
                        var60 = (int)(-8563633053424620721L ^ var3 ^ 5136499523475521438L);

                        try {
                            var5 -= 4;
                            if ((-3485498543304434883L ^ var3 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var4 = (int)((var3 ^ 1032266899 ^ -1923354853) + -1923354853 ^ -36439507503455137L ^ -36439507503455137L);
                        } catch (IllegalStateException var10) {
                            var4 = (var3 ^ 1032266899 ^ -1923354853) + -1923354853 + 215808012 - 215808012;
                        }

                        var5 -= 5;
                        continue;
                    }

                    int var59 = Integer.rotateRight(-2070809470 ^ var3, 3) + 302660345;
                }
            } else if (var5 > -535106209) {
                if (var5 > 182164367) {
                    if (var5 == 736149509) {
                        int var70 = Integer.rotateRight(-794091866 ^ var3, 13) - 1226200405;
                        var2 = "";

                        try {
                            var5 += 3;
                            if ((-8716741826735423955L ^ var3 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var4 = (var3 ^ 1326106002 ^ -1923354853) + -1923354853 ^ -1880154704 ^ -1880154704;
                        } catch (IllegalStateException var11) {
                            var4 = (int)((var3 ^ 1326106002 ^ -1923354853) + -1923354853 ^ -4356354189203789333L ^ -4356354189203789333L);
                        }

                        var5 += 2;
                        continue;
                    }

                    if (var5 == 1032266899) {
                        int var67 = (Integer.rotateRight(1569519222 ^ var3, 14) - 1483700101) * 1569519223;
                        if (var0 == null) {
                            if (id_6805.id_10479(var3, -10896839)) {
                                var67 = (Integer.rotateLeft(-726042052 ^ var3, 13) - -959222657) * -726042051;
                            }

                            var4 = Integer.reverse(Integer.reverse((var3 ^ 736149509 ^ -1923354853) + -1923354853));
                            var5--;
                        } else {
                            if (!id_6805.id_10479(var3, -230697271)) {
                                var67 = (Integer.rotateRight(-1088445130 ^ var3, 10) - 691183813) * -1088445129;
                            }

                            var4 = (int)((var3 ^ 1293972479 ^ -1923354853) + -1923354853 ^ -3057115943565349339L ^ -3057115943565349339L);
                        }
                        continue;
                    }

                    int var66 = Integer.rotateRight(1313994730 ^ var3, 12) + -2142591855;
                } else {
                    if (var5 == -79939940) {
                        int var74 = Integer.rotateRight(1425042563 ^ var3, 13) + 1299890968;
                        var4 = (var3 ^ -611312641 ^ -1923354853) + -1923354853 + 386651186 - 386651186;
                        var74 = (Integer.rotateRight(-1492846118 ^ var3, 7) + 1039655073) * -1492846117;
                        var74 = (int)(-1737626161979936621L ^ var3 ^ -7990439936094346732L);
                        var4 = (var3 ^ 1032266899 ^ -1923354853) + -1923354853 ^ -861686833 ^ -861686833;
                        var5 -= 4;
                        continue;
                    }

                    if (var5 == 182164367) {
                        int var72 = Integer.rotateLeft(952175053 ^ var3, 10) - -474099954;
                        var72 = (int)(-399791292003587249L ^ var3 ^ -5579815789852600010L);

                        try {
                            if ((4142506809262646907L ^ var3 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var4 = (var3 ^ 1032266899 ^ -1923354853) + -1923354853 ^ -1197394231 ^ -1197394231;
                        } catch (IllegalStateException var7) {
                            var4 = Integer.reverse(Integer.reverse((var3 ^ 1032266899 ^ -1923354853) + -1923354853));
                        }

                        var5 -= 5;
                        continue;
                    }

                    int var71 = (Integer.rotateRight(-1143468298 ^ var3, 10) - -1014534395) * -1143468297;
                }
            } else {
                if (var5 == -1557098260) {
                    int var85 = (Integer.rotateLeft(1249498552 ^ var3, 12) + 152993923) * 1249498553;
                    var4 = (int)((var3 ^ 614885107 ^ -1923354853) + -1923354853 ^ -3642364680223927291L ^ -3642364680223927291L);
                    var85 = (Integer.rotateLeft(1286896016 ^ var3, 12) + 1312315307) * 1286896017;
                    var4 = Integer.reverse(Integer.reverse((var3 ^ 1032266899 ^ -1923354853) + -1923354853));
                    var85 = Integer.rotateLeft(361031208 ^ var3, 5) + -1619689965;
                    var5 += 2;
                    continue;
                }

                if (var5 == -1534930434) {
                    int var81 = (Integer.rotateLeft(-1142118695 ^ var3, 10) + -972696702) * -1142118695;
                    var81 = (int)(8745437302413912911L ^ var3 ^ -1389216336584286355L);
                    var4 = (var3 ^ 1399683037 ^ -1923354853) + -1923354853;
                    var81 = (Integer.rotateLeft(1697897680 ^ var3, 15) + 1168465003) * 1697897681;
                    if (!id_6805.id_10479(var3, 1086837468)) {
                        var81 = Integer.rotateRight(2101409359 ^ var3, 18) - 792425164;
                    }

                    var4 = (int)((var3 ^ 1032266899 ^ -1923354853) + -1923354853 ^ -3526887987097759165L ^ -3526887987097759165L);
                    var5 -= 4;
                    continue;
                }

                int var77 = Integer.rotateRight(-1360809277 ^ var3, 8) + 837829848;
                if (var5 == -535106209) {
                    var77 = Integer.rotateLeft(1393765356 ^ var3, 13) - 330297551;
                    if (id_6805.id_10479(var3, 487897725)) {
                        var77 = Integer.rotateRight(546545390 ^ var3, 7) - -163717619;
                    }

                    var4 = Integer.reverse(Integer.reverse((var3 ^ 1032266899 ^ -1923354853) + -1923354853));
                    continue;
                }
            }

            int var78 = Integer.rotateRight(-439423709 ^ var3, 15) + -663988616;
            var4 = (var3 ^ 1032266899 ^ -1923354853) + -1923354853;
        }
    }

    private static boolean id_10480() {
        int var0 = -1812226593;
        var0 = Integer.rotateLeft(var0 * -929150239, 12) ^ -1027939697;
        int var1 = var0 ^ -1038663746;
        if ((var1 ^ var0) != -1038663746) {
            int var10000 = (1374462561 ^ var0) + 79026669;
        }

        return Cls_834.id_0021();
    }

    private static Cls_472 id_4674(Cls_708 var0, String var1, String var2, String var3, long var4, String var6) {
        int var7 = id_6805.id_7841(-368233455);
        var7 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var7, 6);
        var7 = Integer.rotateLeft((var3 != null ? System.identityHashCode(var3) : 0) ^ var7, 19);
        int var8 = var7 ^ 541736639;
        if ((var8 ^ var7) != 541736639) {
            int var10000 = Integer.rotateRight(-901313874 ^ var7, 12) - -2097681843;
        }

        return var0.id_10476(var1, var2, var3, var4, var6);
    }

    private static boolean id_3755(Cls_472 var0) {
        int var1 = 2015102502;
        var1 = Integer.rotateLeft(var1 * -1091668299, 16) ^ -780409813;
        int var2 = var1 ^ 2129727736;
        if ((var2 ^ var1) != 2129727736) {
            int var10000 = (116201182 ^ var1) - -1009574093;
        }

        return var0.id_8046();
    }

    private static int id_10481(int var0, int var1) {
        int var2 = -71345845;
        var2 = Integer.rotateLeft(var2 * -652143987, 3) ^ -2014807310;
        int var3 = var2 ^ -139298691;
        if ((var3 ^ var2) != -139298691) {
            int var10000 = (202187062 ^ var2) - 1516574187;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String id_10482(String var0, int var1, int var2, int var3) {
        int var6 = -1065745572;
        var6 = Integer.rotateLeft(var6 * -297507397, 23) ^ -1788443574;
        int var7 = var6 ^ 620507420;
        if ((var7 ^ var6) != 620507420) {
            int var10000 = (-460967360 ^ var6) + 1169155848;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ -1639104160) + var2 ^ var5 * -1592143579) ^ id_10227) + id_10474);
        }

        return new String(var4);
    }

    private static boolean id_6696(String var0) {
        int var1 = -2147114382;
        var1 = Integer.rotateLeft(var1 * 1971854629, 3) ^ 1524887919;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 165632973;
        if ((var2 ^ var1) != 165632973) {
            int var10000 = (-1982137921 ^ var1) - -1706393551;
        }

        return var0.isEmpty();
    }

    private static boolean id_4719(Cls_472 var0) {
        int var1 = id_6805.id_7841(1736597104);
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 21);
        int var2 = var1 ^ 1188682174;
        if ((var2 ^ var1) != 1188682174) {
            int var10000 = Integer.rotateRight(559646670 ^ var1, 7) - 242422061;
        }

        return var0.id_8046();
    }

    private static boolean id_10483(Cls_472 var0) {
        int var1 = id_6805.id_7841(-1408741962);
        int var2 = var1 ^ 1618025600;
        if ((var2 ^ var1) != 1618025600) {
            int var10000 = (Integer.rotateRight(-864464586 ^ var1, 12) - -955353915) * -864464585;
        }

        return var0.id_8046();
    }

    private static String id_1617(String var0, int var1, int var2, int var3) {
        int var4 = 1749725496;
        var4 = Integer.rotateLeft(var4 * 1684249675, 17) ^ -1615576684;
        var4 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 2);
        var4 = Integer.rotateLeft(var1 ^ var4, 16);
        int var5 = var4 ^ -840373148;
        if ((var5 ^ var4) != -840373148) {
            int var10000 = (-1516085924 ^ var4) - -5982378;
        }

        return id_10482(var0, var1, var2, var3);
    }

    private static boolean id_5488(String var0) {
        int var1 = 1863736443;
        var1 = Integer.rotateLeft(var1 * 1383785955, 21) ^ -1582617567;
        int var2 = var1 ^ 162421848;
        if ((var2 ^ var1) != 162421848) {
            int var10000 = (1723334691 ^ var1) - 720167420;
        }

        return var0.isBlank();
    }

    private static JsonObject id_3412(JsonElement var0) {
        int var1 = id_6805.id_7841(396818849);
        int var2 = var1 ^ 148397429;
        if ((var2 ^ var1) != 148397429) {
            int var10000 = (Integer.rotateLeft(528393428 ^ var1, 6) - -726428441) * 528393429;
        }

        return var0.getAsJsonObject();
    }

    private static String id_10484(String var0, int var1, int var2, int var3) {
        int var4 = -201541935;
        var4 = Integer.rotateLeft(var4 * 1503103719, 6) ^ 1033443071;
        var4 = var3 ^ var4;
        int var5 = var4 ^ 71617961;
        if ((var5 ^ var4) != 71617961) {
            int var10000 = (-138904712 ^ var4) - 1789838276;
        }

        return id_10482(var0, var1, var2, var3);
    }

    private static Cls_472 id_10485(Cls_708 var0, String var1, String var2, String var3, long var4, String var6) {
        int var7 = id_6805.id_7841(-218274144);
        var7 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var7, 8);
        var7 = Integer.rotateLeft((var2 != null ? System.identityHashCode(var2) : 0) ^ var7, 28);
        int var8 = var7 ^ -142260908;
        if ((var8 ^ var7) != -142260908) {
            int var10000 = (Integer.rotateLeft(91759604 ^ var7, 3) - -1377175097) * 91759605;
        }

        return var0.id_10184(var1, var2, var3, var4, var6);
    }

    private static JsonObject id_0626(JsonObject var0, String var1) {
        int var2 = id_6805.id_7841(-918658318);
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 28);
        int var3 = var2 ^ -1557332089;
        if ((var3 ^ var2) != -1557332089) {
            int var10000 = (Integer.rotateLeft(1779604853 ^ var2, 16) - -593579930) * 1779604853;
            var10000 = (int)(-6295975894065026225L ^ var2 ^ -7214622454588048239L);
        }

        return var0.getAsJsonObject(var1);
    }

    private static String id_0930(String var0, int var1, int var2, int var3) {
        int var4 = id_6805.id_7841(-576041581);
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 25);
        var4 = Integer.rotateRight(var2 ^ var4, 4);
        int var5 = var4 ^ -2115615679;
        if ((var5 ^ var4) != -2115615679) {
            int var10000 = (Integer.rotateRight(1548487122 ^ var4, 14) + 831705001) * 1548487123;
        }

        return id_10482(var0, var1, var2, var3);
    }

    private static boolean id_3439(JsonElement var0) {
        int var1 = -30985237;
        var1 = Integer.rotateLeft(var1 * -520617853, 13) ^ 1945587774;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1128937336;
        if ((var2 ^ var1) != 1128937336) {
            int var10000 = (-1116928877 ^ var1) + -200339339;
        }

        return var0.isJsonNull();
    }

    private static boolean id_10486(JsonObject var0, String var1) {
        int var2 = -1709041997;
        var2 = Integer.rotateLeft(var2 * 1909600929, 11) ^ 1315179704;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 17);
        int var3 = var2 ^ -147255328;
        if ((var3 ^ var2) != -147255328) {
            int var10000 = (1830492499 ^ var2) + -789030375;
        }

        return var0.has(var1);
    }

    private static String id_10487(Cls_708 var0, String var1) {
        int var2 = -279919298;
        var2 = Integer.rotateLeft(var2 * -1437278899, 12) ^ -1972616772;
        int var3 = var2 ^ -593440937;
        if ((var3 ^ var2) != -593440937) {
            int var10000 = (871369321 ^ var2) + 2060394492;
        }

        return var0.id_10477(var1);
    }

    private static boolean id_2516(JsonObject var0, String var1) {
        int var2 = id_6805.id_7841(652244272);
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 27);
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 5);
        int var3 = var2 ^ -896101240;
        if ((var3 ^ var2) != -896101240) {
            int var10000 = (Integer.rotateLeft(-327753288 ^ var2, 16) + -1497172861) * -327753287;
        }

        return var0.has(var1);
    }

    private static boolean id_8896(JsonElement var0) {
        int var1 = -1586293264;
        var1 = Integer.rotateLeft(var1 * 1456899577, 5) ^ 1894813761;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 3);
        int var2 = var1 ^ 814484138;
        if ((var2 ^ var1) != 814484138) {
            int var10000 = (-1845551270 ^ var1) + 1664272473;
        }

        return var0.isJsonNull();
    }

    private static String id_10488(String var0, int var1, int var2, int var3) {
        int var4 = 1609952892;
        var4 = Integer.rotateLeft(var4 * -686686597, 11) ^ 245997110;
        var4 = Integer.rotateLeft(var1 ^ var4, 12);
        var4 = var2 ^ var4;
        int var5 = var4 ^ -1247473744;
        if ((var5 ^ var4) != -1247473744) {
            int var10000 = (-363798068 ^ var4) + 167195739;
        }

        return id_10482(var0, var1, var2, var3);
    }

    private static JsonObject id_10489(JsonObject var0, String var1) {
        int var2 = id_6805.id_7841(1711100706);
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 10);
        int var3 = var2 ^ 1471948576;
        if ((var3 ^ var2) != 1471948576) {
            int var10000 = Integer.rotateRight(843150338 ^ var2, 9) + 441101177;
        }

        return var0.getAsJsonObject(var1);
    }

    private static JsonElement id_3759(JsonObject var0, String var1) {
        int var2 = -1423469732;
        var2 = Integer.rotateLeft(var2 * -464192807, 8) ^ 629334506;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ -1563648552;
        if ((var3 ^ var2) != -1563648552) {
            int var10000 = (166399620 ^ var2) - -66567183;
        }

        return var0.get(var1);
    }

    private static int id_10490(int var0, int var1) {
        int var2 = id_6805.id_7841(-1619401008);
        var2 = var0 ^ var2;
        int var3 = var2 ^ -1999216955;
        if ((var3 ^ var2) != -1999216955) {
            int var10000 = (Integer.rotateLeft(397391893 ^ var2, 5) - -492508730) * 397391893;
            var10000 = (int)(-3090289407583524017L ^ var2 ^ -3377555572068448277L);
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String id_10491(String var0, int var1, int var2, int var3) {
        int var4 = id_6805.id_7841(1236836506);
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 4);
        int var5 = var4 ^ -2115844801;
        if ((var5 ^ var4) != -2115844801) {
            int var10000 = Integer.rotateLeft(-933599835 ^ var4, 12) - 1196420662;
            var10000 = (int)(786101989339884367L ^ var4 ^ 7656263514989377536L);
        }

        return id_10482(var0, var1, var2, var3);
    }

    private static String id_10492(String var0, int var1, int var2, int var3) {
        int var4 = id_6805.id_7841(-1765549596);
        var4 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 22);
        var4 = var1 ^ var4;
        int var5 = var4 ^ -1048336844;
        if ((var5 ^ var4) != -1048336844) {
            int var10000 = (Integer.rotateLeft(1463844816 ^ var4, 13) + -1792206485) * 1463844817;
        }

        return id_10482(var0, var1, var2, var3);
    }

    private static String id_0293(Cls_708 var0, String var1) {
        int var2 = id_6805.id_7841(1027202554);
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 7);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -57237006;
        if ((var3 ^ var2) != -57237006) {
            int var10000 = Integer.rotateLeft(-1045464056 ^ var2, 11) + 2023597107;
        }

        return var0.id_10477(var1);
    }

    private static boolean id_10493(String var0, CharSequence var1) {
        int var2 = -2090208073;
        var2 = Integer.rotateLeft(var2 * 1684391791, 19) ^ -16401205;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -385312394;
        if ((var3 ^ var2) != -385312394) {
            int var10000 = (1784769985 ^ var2) + -1314494361;
        }

        return var0.contains(var1);
    }

    private static String id_6925(String var0, int var1, int var2, int var3) {
        int var4 = -131110009;
        var4 = Integer.rotateLeft(var4 * 470174623, 15) ^ 415904875;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = Integer.rotateLeft(var1 ^ var4, 28);
        int var5 = var4 ^ 1849758605;
        if ((var5 ^ var4) != 1849758605) {
            int var10000 = (-1771145206 ^ var4) + -749772921;
        }

        return id_10482(var0, var1, var2, var3);
    }

    private static String[] id_2040(String var0) {
        int var5 = -1184929199;
        var5 = Integer.rotateLeft(var5 * 2087519293, 23) ^ -791820664;
        int var6 = var5 ^ -330421109;
        if ((var6 ^ var5) != -330421109) {
            int var10000 = (1427195610 ^ var5) + 1589027866;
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

    private static boolean id_10494(String var0) {
        int var1 = -1971893184;
        var1 = Integer.rotateLeft(var1 * -1823995907, 16) ^ -375132688;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -580953512;
        if ((var2 ^ var1) != -580953512) {
            int var10000 = (1462244888 ^ var1) + 40939092;
        }

        return var0.isEmpty();
    }

    private static String id_10495(Cls_708 var0, String var1) {
        int var2 = id_6805.id_7841(-1249322449);
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 4);
        int var3 = var2 ^ 1675336194;
        if ((var3 ^ var2) != 1675336194) {
            int var10000 = Integer.rotateLeft(-699187155 ^ var2, 13) - -126720850;
            var10000 = (int)(1504745503673609039L ^ var2 ^ 2400562749847995410L);
        }

        return var0.id_10477(var1);
    }

    private static String id_10496(JsonElement var0) {
        int var1 = -1079374944;
        var1 = Integer.rotateLeft(var1 * 1548578851, 8) ^ -1091972538;
        int var2 = var1 ^ 43737512;
        if ((var2 ^ var1) != 43737512) {
            int var10000 = (-1120835064 ^ var1) - 383329001;
        }

        return var0.getAsString();
    }

    private static JsonElement id_10497(JsonObject var0, String var1) {
        int var2 = -218479865;
        var2 = Integer.rotateLeft(var2 * -600794997, 11) ^ 1087303667;
        int var3 = var2 ^ -185507009;
        if ((var3 ^ var2) != -185507009) {
            int var10000 = (101392440 ^ var2) - 2012873466;
        }

        return var0.get(var1);
    }

    private static CallSite tapm8gds1x6(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ wz51gvhw7e ^ var1.hashCode()) + var5 + jfqim17g + var8 ^ wz51gvhw7e, 8) + jfqim17g);
            }

            String[] var9 = e282325deg4(new String(var7));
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

    private static String[] e282325deg4(String var0) {
        return var0.split("\b\u0011", -1);
    }

    public void id_10498(String var1, String var2, long var3) {
        if (var1 != null && !var1.trim().isEmpty()) {
            String[] var5 = Cls_478(var2, var1);
            String var6 = var5[0];
            String var7 = var5[1];
            String var8 = (var6.isEmpty() ? var7 : var6 + " - " + var7).toLowerCase();
            if (!var8.equals(this.Cls_239) || this.id_10473 == null) {
                this.Cls_239 = var8;
                Cls_472 var9 = (Cls_472)this.id_10472.get(var8);
                if (var9 != null) {
                    this.id_10473 = var9;
                } else {
                    this.id_10473 = Cls_472.id_8056(var8, var7, var6, var3);
                    this.id_3940 = true;
                    CompletableFuture.supplyAsync(() -> this.id_10499(var8, var7, var6, var2, var3)).thenAccept(r -> this.id_10500(var8, r)).exceptionally(this::id_7885);
                }
            }
        } else {
            this.id_10473 = null;
            this.Cls_239 = "";
        }
    }

    public Cls_472 id_6885() {
        int var1 = 114612027;
        var1 = Integer.rotateLeft(var1 * -1663464049, 6) ^ 1204729855;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 2024448206;
        if ((var2 ^ var1) != 2024448206) {
            int var10000 = (2122217461 ^ var1) + 367134010;
        }

        return this.id_10473;
    }

    public boolean id_10501() {
        int var1 = 1147969687;
        var1 = Integer.rotateLeft(var1 * 1794754875, 19) ^ -91885247;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 899227803;
        if ((var2 ^ var1) != 899227803) {
            int var10000 = (1911914508 ^ var1) + -59719106;
        }

        return this.id_3940;
    }

    private void id_10500(String var1, Cls_472 var2) {
        if (var2 != null && var2.id_8046()) {
            this.id_10472.put(var1, var2);
            if (var1.equals(this.Cls_239)) {
                this.id_10473 = var2;
            }
        }

        this.id_3940 = false;
    }

    private static CallSite id_5454(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 520694126;
            var15 = Integer.rotateLeft(var15 * -1621598581, 25) ^ 885556489;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            int var16 = var15 ^ -1849062494;
            if ((var16 ^ var15) != -1849062494) {
                int var10000 = (-1899978036 ^ var15) + -1832252159;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_2367 ^ var1.hashCode()) + var5 + id_7084 + var8 ^ id_2367, 27) + id_7084);
            }

            String[] var9 = id_2040(new String(var7));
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

    public static Cls_708 id_10502() {
        int var0 = -761933603;
        var0 = Integer.rotateLeft(var0 * -1220862019, 25) ^ -749681474;
        int var1 = var0 ^ -1028480302;
        if ((var1 ^ var0) != -1028480302) {
            int var10000 = (271020559 ^ var0) + 718198065;
        }

        return INSTANCE;
    }

    private Void id_7885(Throwable var1) {
        this.id_3940 = false;
        return null;
    }

    private Cls_472 id_10503(String var1, String var2, String var3, String var4, long var5) {
        try {
            int var15 = 1781299314;
            var15 = Integer.rotateLeft(var15 * 1573566381, 18) ^ -1420459538;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            int var16 = var15 ^ 430204855;
            if ((var16 ^ var15) != 430204855) {
                int var10000 = (1938300869 ^ var15) + 1831101729;
            }

            if (Cls_834.id_0025()) {
                throw null;
            }

            long var7 = var5 > 0L ? var5 / (8488469844101993671L ^ 8488469844101994287L) : 0L;
            ArrayList<String> var9 = new ArrayList<>();
            if (!var3.isEmpty() && !id_6696(var2)) {
                var9.add(var3 + " " + var2);
            }

            if (!var2.isEmpty()) {
                var9.add(var2);
                String var10 = var2.replaceAll("\\([^)]*\\)", "").trim();
                if (!var10.isEmpty() && !var10.equalsIgnoreCase(var2)) {
                    var9.add(!id_10494(var3) ? var3 + " " + var10 : var10);
                }
            }

            if (var4 != null && !id_5488(var4) && !var4.equalsIgnoreCase(var2)) {
                var9.add(id_10475(var4));
            }

            for (String var11 : var9) {
                if (!var11.isBlank()) {
                    String var12 = "https://lrclib.net/api/search?q=" + this.id_10477(var11);
                    String var13 = this.id_10478(var12);
                    if (var13 != null) {
                        Cls_472 var14 = id_4674(this, var1, var2, var3, var5, var13);
                        if (var14 != null && id_3755(var14)) {
                            return var14;
                        }
                    }
                }
            }

            if (!var2.isEmpty()) {
                String var19 = "https://lrclib.net/api/search?track_name=" + id_10495(this, var2) + (var3.isEmpty() ? "" : "&artist_name=" + this.id_10477(var3));
                String var21 = this.id_10478(var19);
                if (var21 != null) {
                    Cls_472 var23 = this.id_10476(var1, var2, var3, var5, var21);
                    if (var23 != null && id_4719(var23)) {
                        return var23;
                    }
                }
            }

            if (!var3.isEmpty() && !var2.isEmpty() && var7 > 0L) {
                String var20 = "https://lrclib.net/api/get?artist_name=" + this.id_10477(var3) + "&track_name=" + id_0293(this, var2) + "&duration=" + var7;
                String var22 = this.id_10478(var20);
                if (var22 != null) {
                    Cls_472 var24 = id_10485(this, var1, var2, var3, var5, var22);
                    if (var24 != null && id_10483(var24)) {
                        return var24;
                    }
                }
            }
        } catch (Exception var17) {
        }

        return null;
    }

    private Cls_472 id_10504(String var1, String var2, String var3, String var4, long var5) {
        int var9 = id_6805.id_7841(-1570730295);
        var9 = System.identityHashCode(this) ^ var9;
        var9 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var9, 12);
        int var10 = var9 ^ 1526245864;
        if ((var10 ^ var9) != 1526245864) {
            int var10000 = Integer.rotateLeft(-124246239 ^ var9, 18) + 516578362;
            var10000 = (int)(4191313157242022735L ^ var9 ^ -1204568751862064764L);
        }

        if (!id_10480()) {
            Cls_834.id_0022();
            throw null;
        }

        Cls_472 var7 = this.id_10503(var1, var2, var3, var4, var5);
        if (var7 != null && var7.id_8046()) {
            return var7;
        }

        Cls_472 var8 = this.id_8308(var1, var2, var3, var5);
        return var8 != null && var8.id_8046() ? var8 : null;
    }

    private Cls_472 id_10499(String var1, String var2, String var3, String var4, long var5) {
        return this.id_10504(var1, var2, var3, var4, var5);
    }

    private Cls_472 id_8308(String var1, String var2, String var3, long var4) {
        try {
            int var19 = -1532228462;
            var19 = Integer.rotateLeft(var19 * -1686530415, 5) ^ 1890740499;
            var19 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var19;
            var19 = (int)var4 ^ var19;
            int var20 = var19 ^ -662332548;
            if ((var20 ^ var19) != -662332548) {
                int var10000 = (2083100654 ^ var19) + 550582357;
            }

            String var6 = (!var3.isEmpty() ? var3 + " " : "") + var2;
            String var7 = "https://music.163.com/api/search/get/web?csrf_token=null&type=1&offset=0&total=true&limit=3&s=" + id_10487(this, var6);
            String var8 = this.id_10478(var7);
            if (var8 == null || var8.isEmpty()) {
                return null;
            }

            JsonObject var9 = JsonParser.parseString(var8).getAsJsonObject();
            if (!var9.has("result") || id_3439(var9.get("result"))) {
                return null;
            }

            JsonObject var10 = id_0626(var9, "result");
            if (!id_10486(var10, "songs")
                || !var10.get(
                        id_10488(
                            "থ鈼䙺磶⯄",
                            Integer.rotateLeft(1382959183 ^ -250380526, 7),
                            id_10481(-1843858791 ^ 1948370966, 22),
                            Integer.rotateLeft(1628624898 ^ 1813638553, 4)
                        )
                    )
                    .isJsonArray()) {
                return null;
            }

            JsonArray var11 = var10.getAsJsonArray("songs");
            if (var11.isEmpty()) {
                return null;
            }

            long var12 = id_10497(id_3412(var11.get(0)), "id").getAsLong();
            if (var12 <= 0L) {
                return null;
            }

            String var14 = "https://music.163.com/api/song/lyric?os=pc&id=" + var12 + "&lv=-1&kv=-1&tv=-1";
            String var15 = this.id_10478(var14);
            if (var15 == null || var15.isEmpty()) {
                return null;
            }

            JsonObject var16 = JsonParser.parseString(var15).getAsJsonObject();
            if (id_2516(var16, "lrc") && !id_8896(var16.get("lrc"))) {
                JsonObject var17 = id_10489(var16, "lrc");
                if (var17.has("lyric") && !var17.get("lyric").isJsonNull()) {
                    String var18 = id_10496(id_3759(var17, "lyric"));
                    if (var18 != null
                        && !var18.trim().isEmpty()
                        && id_10493(var18, id_10491("鍔", 440932227 - -256702738, id_10490(-993570294 ^ 1783497111, 17), 1137405843 - 1930958307))) {
                        return Cls_472.id_6959(var1, var2, var3, var4, var18);
                    }
                }
            }
        } catch (Exception var21) {
        }

        return null;
    }

    private Cls_472 id_10184(String var1, String var2, String var3, long var4, String var6) {
        try {
            try {
                int var9 = -1096048753;
                var9 = Integer.rotateLeft(var9 * -18089067, 18) ^ -345465369;
                var9 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var9, 9);
                var9 = (var3 != null ? System.identityHashCode(var3) : 0) ^ var9;
                int var10 = var9 ^ 1384839988;
                if ((var10 ^ var9) != 1384839988) {
                    int var10000 = (-333355845 ^ var9) - -1665059348;
                }

                if ((953 & 0) != 0) {
                    throw new RuntimeException();
                }
            } catch (RuntimeException var11) {
                throw null;
            }

            JsonObject var7 = JsonParser.parseString(var6).getAsJsonObject();
            if (var7.has("synce".concat("dLyrics")) && !var7.get("synced".concat("Lyrics")).isJsonNull()) {
                String var8 = var7.get("syncedL".concat("yrics")).getAsString();
                if (var8 != null && !var8.trim().isEmpty()) {
                    return Cls_472.id_6959(var1, var2, var3, var4, var8);
                }
            }
        } catch (Exception var12) {
        }

        return null;
    }
}
