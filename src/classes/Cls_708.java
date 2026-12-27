package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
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

    private Cls_708() {
    }

    public static String[] Cls_478(String var0, String var1) {
        String var2 = var0 != null ? var0.trim() : "";
        String var3 = var1 != null ? var1.trim() : "";
        var3 = var3.replaceAll("[–—―−ー]", "-");
        var2 = var2.replaceAll("[–—―−ー]", "-");
        var3 = var3.replaceAll("(?i)\\s*\\|\\s*(Stream|Listen).*SoundCloud.*$", "");
        var3 = var3.replaceAll("(?i)\\s*on\\s+SoundCloud.*$", "");
        var3 = var3.replaceAll("(?i)^Stream\\s+", "");
        var3 = var3.replaceAll("(?i)^Listen\\s+to\\s+", "");
        var3 = var3.replaceAll("(?i)^Free\\s+DL\\s*[:\\-]?\\s*", "");
        if (var2.matches("(?i)^(SoundCloud|Google Chrome.*|Microsoft Edge|Brave|Firefox|Opera.*|Vivaldi|Arc|Chrome.*)$")) {
            var2 = "";
        }

        if (var3.matches("(?i).+\\s+by\\s+.+")) {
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
            JsonElement var7 = JsonParser.parseString(var6);
            if (var7.isJsonArray()) {
                for (JsonElement var10 : var7.getAsJsonArray()) {
                    if (var10.isJsonObject()) {
                        JsonObject var11 = var10.getAsJsonObject();
                        if (var11.has("syncedLyrics") && !var11.get("syncedLyrics").isJsonNull()) {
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
        return URLEncoder.encode(var1, StandardCharsets.UTF_8);
    }

    private String id_10478(String var1) {
        try {
            HttpRequest var2 = HttpRequest.newBuilder()
                .uri(URI.create(var1))
                .header(
                    "User-Agent",
                    "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36"
                )
                .header("Accept", "application/json, text/plain, */*")
                .timeout(Duration.ofSeconds(4L))
                .GET()
                .build();
            HttpResponse var3 = id_3937.send(var2, BodyHandlers.ofString());
            if (var3.statusCode() == 200) {
                return (String)var3.body();
            }
        } catch (Exception var6) {
        }

        return null;
    }

    private static String id_10475(String var0) {
        String var2 = null;

        if (var0 == null) {
            var2 = "";
        } else {
            String var1 = var0;
            var1 = var1.replaceAll("(?i)\\s*[\\[\\(](feat|ft)\\.?\\s+[^\\]\\)]+[\\]\\)]", "");
            var1 = var1.replaceAll(
                "(?i)\\s*[\\[\\(](official\\s+)?(music\\s+)?(video|audio|lyrics?|lyric\\s+video|visualizer|hd|4k|extended|clip|stream|free\\s+download|free\\s+dl|hq|out\\s+now|full\\s+song|visuals)[\\]\\)]",
                ""
            );
            var1 = var1.replaceAll("(?i)\\s*\\(prod\\.?\\s+[^\\)]+\\)", "");
            var1 = var1.replaceAll("(?i)\\s*\\[(prod|prod\\.?\\s+by)[^\\]]+\\]", "");
            var1 = var1.replaceAll("(?i)\\s*[\\[\\(][^\\]\\)]*remaster[^\\]\\)]*[\\]\\)]", "");
            var1 = var1.replaceAll("(?i)\\s*-\\s*remaster(ed)?.*$", "");
            var1 = var1.replaceAll("(?i)\\s*-\\s*official.*$", "");
            var1 = var1.replaceAll("(?i)\\s*\\[[^\\]]*\\]", "");
            var1 = var1.replaceAll("(?i)\\s*【[^】]*】", "");
            var1 = var1.replaceAll("(?i)\\s*「[^」]*」", "");
            var1 = var1.replaceAll("^[\"']+|[\"']+$", "");
            var2 = var1.trim();
        }

        return var2;
    }

    private static boolean id_10480() {
        return Cls_834.id_0021();
    }

    private static Cls_472 id_4674(Cls_708 var0, String var1, String var2, String var3, long var4, String var6) {
        return var0.id_10476(var1, var2, var3, var4, var6);
    }

    private static boolean id_3755(Cls_472 var0) {
        return var0.id_8046();
    }

    private static int id_10481(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String id_10482(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ -1639104160) + var2 ^ var5 * -1592143579) ^ id_10227) + id_10474);
        }

        return new String(var4);
    }

    private static boolean id_6696(String var0) {
        return var0.isEmpty();
    }

    private static boolean id_4719(Cls_472 var0) {
        return var0.id_8046();
    }

    private static boolean id_10483(Cls_472 var0) {
        return var0.id_8046();
    }

    private static String id_1617(String var0, int var1, int var2, int var3) {
        return id_10482(var0, var1, var2, var3);
    }

    private static boolean id_5488(String var0) {
        return var0.isBlank();
    }

    private static JsonObject id_3412(JsonElement var0) {
        return var0.getAsJsonObject();
    }

    private static String id_10484(String var0, int var1, int var2, int var3) {
        return id_10482(var0, var1, var2, var3);
    }

    private static Cls_472 id_10485(Cls_708 var0, String var1, String var2, String var3, long var4, String var6) {
        return var0.id_10184(var1, var2, var3, var4, var6);
    }

    private static JsonObject id_0626(JsonObject var0, String var1) {
        return var0.getAsJsonObject(var1);
    }

    private static String id_0930(String var0, int var1, int var2, int var3) {
        return id_10482(var0, var1, var2, var3);
    }

    private static boolean id_3439(JsonElement var0) {
        return var0.isJsonNull();
    }

    private static boolean id_10486(JsonObject var0, String var1) {
        return var0.has(var1);
    }

    private static String id_10487(Cls_708 var0, String var1) {
        return var0.id_10477(var1);
    }

    private static boolean id_2516(JsonObject var0, String var1) {
        return var0.has(var1);
    }

    private static boolean id_8896(JsonElement var0) {
        return var0.isJsonNull();
    }

    private static String id_10488(String var0, int var1, int var2, int var3) {
        return id_10482(var0, var1, var2, var3);
    }

    private static JsonObject id_10489(JsonObject var0, String var1) {
        return var0.getAsJsonObject(var1);
    }

    private static JsonElement id_3759(JsonObject var0, String var1) {
        return var0.get(var1);
    }

    private static int id_10490(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String id_10491(String var0, int var1, int var2, int var3) {
        return id_10482(var0, var1, var2, var3);
    }

    private static String id_10492(String var0, int var1, int var2, int var3) {
        return id_10482(var0, var1, var2, var3);
    }

    private static String id_0293(Cls_708 var0, String var1) {
        return var0.id_10477(var1);
    }

    private static boolean id_10493(String var0, CharSequence var1) {
        return var0.contains(var1);
    }

    private static String id_6925(String var0, int var1, int var2, int var3) {
        return id_10482(var0, var1, var2, var3);
    }

    private static boolean id_10494(String var0) {
        return var0.isEmpty();
    }

    private static String id_10495(Cls_708 var0, String var1) {
        return var0.id_10477(var1);
    }

    private static String id_10496(JsonElement var0) {
        return var0.getAsString();
    }

    private static JsonElement id_10497(JsonObject var0, String var1) {
        return var0.get(var1);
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
        return this.id_10473;
    }

    public boolean id_10501() {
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

    public static Cls_708 id_10502() {
        return INSTANCE;
    }

    private Void id_7885(Throwable var1) {
        this.id_3940 = false;
        return null;
    }

    private Cls_472 id_10503(String var1, String var2, String var3, String var4, long var5) {
        try {
            if (Cls_834.id_0025()) {
                throw null;
            }

            long var7 = var5 > 0L ? var5 / (1000L) : 0L;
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
                            -1097093423,
                            id_10481(-432457073, 22),
                            -793552464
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
                        && id_10493(var18, id_10491("鍔", 697634965, id_10490(-1366731875, 17), -793552464))) {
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
            JsonObject var7 = JsonParser.parseString(var6).getAsJsonObject();
            if (var7.has("syncedLyrics") && !var7.get("syncedLyrics").isJsonNull()) {
                String var8 = var7.get("syncedLyrics").getAsString();
                if (var8 != null && !var8.trim().isEmpty()) {
                    return Cls_472.id_6959(var1, var2, var3, var4, var8);
                }
            }
        } catch (Exception var12) {
        }

        return null;
    }
}
