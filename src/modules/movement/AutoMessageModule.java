package us.m0vy.moondlc.m0vyguard;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.class_1657;
import net.minecraft.class_310;

@ModuleInfo(name = "Auto Message", category = ModuleCategory.id_2773, desc = "Sends configurable messages for kills, deaths and timer spam")
public class AutoMessageModule extends ModuleBase {
    private final Cls_214 id_6623 = new Cls_214(this, "On Kill").id_0305(true);
    private final Cls_682 id_6624 = new Cls_682(this, "Kill Message").id_1085("%player% deleted");
    private final Cls_214 id_6625 = new Cls_214(this, "On Death").id_0305(false);
    private final Cls_682 id_6626 = new Cls_682(this, "Death Message").id_1085("nice try %player%");
    private final Cls_214 id_6627 = new Cls_214(this, "Spammer").id_0305(false);
    private final Cls_366 id_5699 = new Cls_366(this, "Spam Delay", this::id_6628)
        .id_0154(1.0F)
        .id_0155(60.0F)
        .id_0156(0.5F)
        .id_0157(8.0F);
    private final Cls_214 id_6629 = new Cls_214(this, "Anti Spam").id_0305(true);
    private final Map id_6630 = new ConcurrentHashMap();
    private final Random id_6631 = new Random();
    private long id_6632;
    private long id_6633;
    private final Cls_255<Cls_048> id_6634 = this::id_6635;
    private final Cls_255<Cls_235> id_2172 = this::id_3213;
    private final Cls_255<Cls_024> id_6636 = this::id_5737;
    private static final int id_6637 = -2005903156;
    private static final int id_3583 = -1429375589;

    @Override
    public void nc() {
        this.id_6630.clear();
        this.id_6632 = 0L;
        this.id_6633 = 0L;
    }

    private static String id_4777(String var0, int var1, int var2, int var3) {
        return id_4404(var0, var1, var2, var3);
    }

    private static String id_4404(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 10548373 ^ var2 ^ var5 * -1804544409 ^ id_6637, 17) ^ id_3583);
        }

        return new String(var4);
    }

    private static String id_5523(String var0, int var1, int var2, int var3) {
        return id_4404(var0, var1, var2, var3);
    }

    private static String[] id_6640(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private boolean id_6628() {
        return !this.id_6627.id_0179();
    }

    private String id_6642() {
        Path var1 = this.id_6643();
        id_6644(this, var1);

        try {
            String var2 = id_6645(var1, StandardCharsets.UTF_8).replace("\r", " ").replace("\n", " ").trim();
            return id_6646(var2)
                ? "type your spam".concat(id_4404("㨱ዘ毭䃙馷\uf651콥␄細嗔ꋩid_6647킠⥌id_6648开", 81175865, id_6649(1285696287) ^ 1736120900, 877314831))
                : var2;
        } catch (IOException var5) {
            return "type your spammer message here";
        }
    }

    private void id_6650() {
        long var1 = System.currentTimeMillis();
        Iterator var3 = this.id_6630.entrySet().iterator();

        while (var3.hasNext()) {
            if (var1 - (Long)((Entry)var3.next()).getValue() > (12000L)) {
                var3.remove();
            }
        }
    }

    private void id_5737(Cls_024 var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        this.id_6650();
        if (this.id_6627.id_0179() && mc.field_1724 != null && mc.field_1687 != null) {
            long var2 = System.currentTimeMillis();
            long var4 = (long)(this.id_5699.id_0175() * 1000.0F);
            if (var2 - this.id_6633 >= var4) {
                this.id_6651(this.id_6642(), mc.field_1724.method_5477().getString());
                this.id_6633 = var2;
            }
        }
    }

    private void id_3213(Cls_235 var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        if (mc.field_1724 != null) {
            if (var1.id_4797() instanceof class_1657 var2) {
                if (var2 == mc.field_1724) {
                    if (this.id_6625.id_0179()) {
                        String var10 = "";
                        if (var1.id_4148().method_5529() instanceof class_1657 var4) {
                            var10 = var4.method_5477().getString();
                        } else {
                            var10 = mc.field_1724.method_5477().getString();
                        }

                        this.id_6651(this.id_6626.id_1111(), var10);
                    }
                } else if (this.id_6623.id_0179()) {
                    Long var9 = (Long)this.id_6630.get(var2.method_5667());
                    if (var9 != null && System.currentTimeMillis() - var9 <= (12000L)) {
                        this.id_6651(this.id_6624.id_1111(), var2.method_5477().getString());
                        this.id_6630.remove(var2.method_5667());
                    }
                }
            }
        }
    }

    private void id_6635(Cls_048 var1) {
        if (var1.id_0453() instanceof class_1657 var2 && mc.field_1724 != null && var2 != mc.field_1724) {
            this.id_6630.put(var2.method_5667(), System.currentTimeMillis());
        }
    }

    private String id_2753() {
        String var1 = "abcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder var2 = new StringBuilder(4);

        for (int var3 = 0; var3 < 4; var3++) {
            var2.append(
                id_6652("abcdefghijk", "lmnopqrstuvwxy")
                    .concat("z0123456789")
                    .charAt(
                        this.id_6631
                            .nextInt(
                                id_4777(
                                        "霈뿪웉\ueda8㒊孧扄褪퀍\uf8ec࿒嚷綐",
                                        341798293,
                                        id_6653(65016294) ^ 525334234,
                                        355563047
                                    )
                                    .concat("nopqrstuv")
                                    .concat("wxyz0123456789")
                                    .length()
                            )
                    )
            );
        }

        return id_6654(var2);
    }

    private void id_6651(String var1, String var2) {
        if (mc.field_1724 != null && mc.method_1562() != null) {
            long var3 = id_6655();
            if (var3 - this.id_6632 >= (900L)) {
                String var5 = var2 == null ? "" : var2;
                String var6 = var1.replace("%player%", var5).trim();
                if (!id_6656(var6)) {
                    if (this.id_6629.id_0179()) {
                        var6 = var6 + " [" + id_6657(this) + "]";
                    }

                    mc.field_1724.field_3944.method_45729(var6);
                    this.id_6632 = var3;
                }
            }
        }
    }

    private static int id_6658(int var0) {
        return Integer.reverse(var0);
    }

    private static String id_2594(String var0, int var1, int var2, int var3) {
        return id_4404(var0, var1, var2, var3);
    }

    private static String id_6659(String var0, int var1, int var2, int var3) {
        return id_4404(var0, var1, var2, var3);
    }

    private static String id_2505(String var0) {
        return var0.toLowerCase();
    }

    private void id_5910(Path var1) {
        try {
            if (Cls_834.id_0025()) {
                throw null;
            }

            id_3995(var1.getParent(), new FileAttribute[0]);
            if (!Files.exists(var1)) {
                Files.writeString(
                    var1,
                    id_4404("仺昖Ἵ㑎\ued28芟뮫僐ৱ⅁혭轌ꑻ嶖", id_6516(1971053184, 6), 2053770327, 835227221).concat("mer message here"),
                    StandardCharsets.UTF_8
                );
            }
        } catch (IOException var6) {
        }
    }

    private static void id_6644(AutoMessageModule var0, Path var1) {
        var0.id_5910(var1);
    }

    private static int id_6653(int var0) {
        return Integer.reverse(var0);
    }

    private static String id_6645(Path var0, Charset var1) throws IOException {
        return Files.readString(var0, var1);
    }

    private static int id_6649(int var0) {
        return Integer.reverse(var0);
    }

    private static String id_0129(String var0, int var1, int var2, int var3) {
        return id_4404(var0, var1, var2, var3);
    }

    private static long id_6655() {
        return System.currentTimeMillis();
    }

    private static String id_6657(AutoMessageModule var0) {
        return var0.id_2753();
    }

    private static String id_6660(String var0, int var1, int var2, int var3) {
        return id_4404(var0, var1, var2, var3);
    }

    private static int id_6516(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String id_6661(String var0, int var1, int var2, int var3) {
        return id_4404(var0, var1, var2, var3);
    }

    private static boolean id_6656(String var0) {
        return var0.isEmpty();
    }

    private static boolean id_6646(String var0) {
        return var0.isEmpty();
    }

    private static String id_6652(String var0, String var1) {
        return var0.concat(var1);
    }

    private static String id_6654(StringBuilder var0) {
        return var0.toString();
    }

    private static Path id_3995(Path var0, FileAttribute[] var1) throws IOException {
        return Files.createDirectories(var0, var1);
    }

    private Path id_6643() {
        return class_310.method_1551()
            .field_1697
            .toPath()
            .resolve(id_2505(id_4404("焙姚\u20f8ட튶뵐葽", id_6658(-670984590) ^ -780484400, 1777246874, 2085280825)))
            .resolve("spammer.txt");
    }
}
