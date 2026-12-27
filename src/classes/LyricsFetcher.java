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

public class LyricsFetcher {
    private static final LyricsFetcher INSTANCE = new LyricsFetcher();
    private static final HttpClient NEW_HTTP_CLIENT = HttpClient.newHttpClient();
    private final Map map = new ConcurrentHashMap();
    private volatile LyricsParser map2 = null;
    private volatile String text3 = "";
    private volatile boolean id_3940 = false;
    private static final int id_10227 = 913641759;
    private static final int id_10474 = -2134892896;

    private LyricsFetcher() {
    }

    public static String[] computeParts(String artist, String title) {
        String text = artist != null ? artist.trim() : "";
        String text2 = title != null ? title.trim() : "";
        text2 = text2.replaceAll("[–—―−ー]", "-");
        text = text.replaceAll("[–—―−ー]", "-");
        text2 = text2.replaceAll("(?i)\\s*\\|\\s*(Stream|Listen).*SoundCloud.*$", "");
        text2 = text2.replaceAll("(?i)\\s*on\\s+SoundCloud.*$", "");
        text2 = text2.replaceAll("(?i)^Stream\\s+", "");
        text2 = text2.replaceAll("(?i)^Listen\\s+to\\s+", "");
        text2 = text2.replaceAll("(?i)^Free\\s+DL\\s*[:\\-]?\\s*", "");
        if (text.matches("(?i)^(SoundCloud|Google Chrome.*|Microsoft Edge|Brave|Firefox|Opera.*|Vivaldi|Arc|Chrome.*)$")) {
            text = "";
        }

        if (text2.matches("(?i).+\\s+by\\s+.+")) {
            int var4 = text2.toLowerCase().lastIndexOf(" by ");
            String text3 = text2.substring(0, var4).trim();
            String text4 = text2.substring(var4 + 4).trim();
            if (!text3.isEmpty() && !text4.isEmpty()) {
                text2 = text3;
                if (text.isEmpty()) {
                    text = text4;
                }
            }
        }

        if (text2.contains(" - ")) {
            String[] parts = text2.split("\\s*-\\s*", 2);
            if (parts.length == 2) {
                if (text.isEmpty()) {
                    text = parts[0].trim();
                }

                text2 = parts[1].trim();
            }
        }

        text2 = cleanTitle(text2);
        text = cleanTitle(text);
        return new String[]{text, text2};
    }

    private LyricsParser computeLyricsParser(String text2, String text, String string2, long var4, String text3) {
        try {
            JsonElement jsonElement = JsonParser.parseString(text3);
            if (jsonElement.isJsonArray()) {
                for (JsonElement jsonElement2 : jsonElement.getAsJsonArray()) {
                    if (jsonElement2.isJsonObject()) {
                        JsonObject json = jsonElement2.getAsJsonObject();
                        if (json.has("syncedLyrics") && !json.get("syncedLyrics").isJsonNull()) {
                            String text4 = json.get("syncedLyrics").getAsString();
                            if (text4 != null && !text4.trim().isEmpty()) {
                                return LyricsParser.create(text2, text, string2, var4, text4);
                            }
                        }
                    }
                }
            }
        } catch (Exception exception) {
        }

        return null;
    }

    private String urlEncode(String string) {
        return URLEncoder.encode(string, StandardCharsets.UTF_8);
    }

    private String computeBody(String text) {
        try {
            HttpRequest httpRequest = HttpRequest.newBuilder()
                .uri(URI.create(text))
                .header(
                    "User-Agent",
                    "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36"
                )
                .header("Accept", "application/json, text/plain, */*")
                .timeout(Duration.ofSeconds(4L))
                .GET()
                .build();
            HttpResponse httpResponse = NEW_HTTP_CLIENT.send(httpRequest, BodyHandlers.ofString());
            if (httpResponse.statusCode() == 200) {
                return (String)httpResponse.body();
            }
        } catch (Exception exception) {
        }

        return null;
    }

    private static String cleanTitle(String text) {
        String text2 = null;

        if (text == null) {
            text2 = "";
        } else {
            String text3 = text;
            text3 = text3.replaceAll("(?i)\\s*[\\[\\(](feat|ft)\\.?\\s+[^\\]\\)]+[\\]\\)]", "");
            text3 = text3.replaceAll(
                "(?i)\\s*[\\[\\(](official\\s+)?(music\\s+)?(video|audio|lyrics?|lyric\\s+video|visualizer|hd|4k|extended|clip|stream|free\\s+download|free\\s+dl|hq|out\\s+now|full\\s+song|visuals)[\\]\\)]",
                ""
            );
            text3 = text3.replaceAll("(?i)\\s*\\(prod\\.?\\s+[^\\)]+\\)", "");
            text3 = text3.replaceAll("(?i)\\s*\\[(prod|prod\\.?\\s+by)[^\\]]+\\]", "");
            text3 = text3.replaceAll("(?i)\\s*[\\[\\(][^\\]\\)]*remaster[^\\]\\)]*[\\]\\)]", "");
            text3 = text3.replaceAll("(?i)\\s*-\\s*remaster(ed)?.*$", "");
            text3 = text3.replaceAll("(?i)\\s*-\\s*official.*$", "");
            text3 = text3.replaceAll("(?i)\\s*\\[[^\\]]*\\]", "");
            text3 = text3.replaceAll("(?i)\\s*【[^】]*】", "");
            text3 = text3.replaceAll("(?i)\\s*「[^」]*」", "");
            text3 = text3.replaceAll("^[\"']+|[\"']+$", "");
            text2 = text3.trim();
        }

        return text2;
    }

    public void id_10498(String title, String artist, long var3) {
        if (title != null && !title.trim().isEmpty()) {
            String[] parts = computeParts(artist, title);
            String text2 = parts[0];
            String text = parts[1];
            String text3 = (text2.isEmpty() ? text : text2 + " - " + text).toLowerCase();
            if (!text3.equals(this.text3) || this.map2 == null) {
                this.text3 = text3;
                LyricsParser map = (LyricsParser)this.map.get(text3);
                if (map != null) {
                    this.map2 = map;
                } else {
                    this.map2 = LyricsParser.create(text3, text, text2, var3);
                    this.id_3940 = true;
                    CompletableFuture.supplyAsync(() -> this.id_10499(text3, text, text2, artist, var3)).thenAccept(r -> this.id_10500(text3, r)).exceptionally(this::computeVoid);
                }
            }
        } else {
            this.map2 = null;
            this.text3 = "";
        }
    }

    public LyricsParser getMap2() {
        return this.map2;
    }

    public boolean id_10501() {
        return this.id_3940;
    }

    private void id_10500(String text, LyricsParser map) {
        if (map != null && map.hasLyrics()) {
            this.map.put(text, map);
            if (text.equals(this.text3)) {
                this.map2 = map;
            }
        }

        this.id_3940 = false;
    }

    public static LyricsFetcher getInstance() {
        return INSTANCE;
    }

    private Void computeVoid(Throwable throwable) {
        this.id_3940 = false;
        return null;
    }

    private LyricsParser computeLyricsParser(String text2, String text, String string2, String text3, long var5) {
        try {
            if (LauncherSession.isTampered()) {
                throw null;
            }

            long var7 = var5 > 0L ? var5 / 1000L : 0L;
            ArrayList<String> strings = new ArrayList<>();
            if (!string2.isEmpty() && !text.isEmpty()) {
                strings.add(string2 + " " + text);
            }

            if (!text.isEmpty()) {
                strings.add(text);
                String text4 = text.replaceAll("\\([^)]*\\)", "").trim();
                if (!text4.isEmpty() && !text4.equalsIgnoreCase(text)) {
                    strings.add(!string2.isEmpty() ? string2 + " " + text4 : text4);
                }
            }

            if (text3 != null && !text3.isBlank() && !text3.equalsIgnoreCase(text)) {
                strings.add(cleanTitle(text3));
            }

            for (String string : strings) {
                if (!string.isBlank()) {
                    String text4 = "https://lrclib.net/api/search?q=" + this.urlEncode(string);
                    String text5 = this.computeBody(text4);
                    if (text5 != null) {
                        LyricsParser lyricsParser = this.computeLyricsParser(text2, text, string2, var5, text5);
                        if (lyricsParser != null && lyricsParser.hasLyrics()) {
                            return lyricsParser;
                        }
                    }
                }
            }

            if (!text.isEmpty()) {
                String text4 = "https://lrclib.net/api/search?track_name=" + this.urlEncode(text) + (string2.isEmpty() ? "" : "&artist_name=" + this.urlEncode(string2));
                String text5 = this.computeBody(text4);
                if (text5 != null) {
                    LyricsParser lyricsParser = this.computeLyricsParser(text2, text, string2, var5, text5);
                    if (lyricsParser != null && lyricsParser.hasLyrics()) {
                        return lyricsParser;
                    }
                }
            }

            if (!string2.isEmpty() && !text.isEmpty() && var7 > 0L) {
                String text4 = "https://lrclib.net/api/get?artist_name=" + this.urlEncode(string2) + "&track_name=" + this.urlEncode(text) + "&duration=" + var7;
                String text5 = this.computeBody(text4);
                if (text5 != null) {
                    LyricsParser lyricsParser = this.id_10184(text2, text, string2, var5, text5);
                    if (lyricsParser != null && lyricsParser.hasLyrics()) {
                        return lyricsParser;
                    }
                }
            }
        } catch (Exception exception) {
        }

        return null;
    }

    private LyricsParser id_10504(String text2, String text, String string, String artist, long var5) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        LyricsParser lyricsParser = this.computeLyricsParser(text2, text, string, artist, var5);
        if (lyricsParser != null && lyricsParser.hasLyrics()) {
            return lyricsParser;
        }

        LyricsParser lyricsParser2 = this.computeLyricsParser(text2, text, string, var5);
        return lyricsParser2 != null && lyricsParser2.hasLyrics() ? lyricsParser2 : null;
    }

    private LyricsParser id_10499(String text2, String text, String text3, String artist, long var5) {
        return this.id_10504(text2, text, text3, artist, var5);
    }

    private LyricsParser computeLyricsParser(String text2, String text, String text3, long var4) {
        try {
            String string = (!text3.isEmpty() ? text3 + " " : "") + text;
            String text4 = "https://music.163.com/api/search/get/web?csrf_token=null&type=1&offset=0&total=true&limit=3&s=" + this.urlEncode(string);
            String text5 = this.computeBody(text4);
            if (text5 == null || text5.isEmpty()) {
                return null;
            }

            JsonObject json = JsonParser.parseString(text5).getAsJsonObject();
            if (!json.has("result") || json.get("result").isJsonNull()) {
                return null;
            }

            JsonObject result = json.getAsJsonObject("result");
            if (!result.has("songs")
                || !result.get(
                        "songs"
                    )
                    .isJsonArray()) {
                return null;
            }

            JsonArray songs = result.getAsJsonArray("songs");
            if (songs.isEmpty()) {
                return null;
            }

            long asLong = songs.get(0).getAsJsonObject().get("id").getAsLong();
            if (asLong <= 0L) {
                return null;
            }

            String text6 = "https://music.163.com/api/song/lyric?os=pc&id=" + asLong + "&lv=-1&kv=-1&tv=-1";
            String text7 = this.computeBody(text6);
            if (text7 == null || text7.isEmpty()) {
                return null;
            }

            JsonObject json2 = JsonParser.parseString(text7).getAsJsonObject();
            if (json2.has("lrc") && !json2.get("lrc").isJsonNull()) {
                JsonObject lrc = json2.getAsJsonObject("lrc");
                if (lrc.has("lyric") && !lrc.get("lyric").isJsonNull()) {
                    String text8 = lrc.get("lyric").getAsString();
                    if (text8 != null
                        && !text8.trim().isEmpty()
                        && text8.contains("[")) {
                        return LyricsParser.create(text2, text, text3, var4, text8);
                    }
                }
            }
        } catch (Exception exception) {
        }

        return null;
    }

    private LyricsParser id_10184(String text2, String text, String string2, long var4, String text3) {
        try {
            JsonObject json = JsonParser.parseString(text3).getAsJsonObject();
            if (json.has("syncedLyrics") && !json.get("syncedLyrics").isJsonNull()) {
                String text4 = json.get("syncedLyrics").getAsString();
                if (text4 != null && !text4.trim().isEmpty()) {
                    return LyricsParser.create(text2, text, string2, var4, text4);
                }
            }
        } catch (Exception exception) {
        }

        return null;
    }
}
