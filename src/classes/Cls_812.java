package us.m0vy.moondlc.m0vyguard;

import com.mojang.brigadier.context.StringRange;
import com.mojang.brigadier.suggestion.Suggestion;
import com.mojang.brigadier.suggestion.Suggestions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import net.minecraft.class_2561;

public class Cls_812 {
    private final List<Cls_046> id_3905 = new ArrayList<>();
    private String id_11326 = ".";
    private static final int id_8629 = -583800718;
    private static final int id_1350 = 1796278392;

    public void id_11483() {
        this.id_6444(new Cls_437().id_4169());
        this.id_6444(new Cls_502().id_8421());
        this.id_6444(new Cls_610().id_9434());
        id_7986(this, new Cls_816().id_11484());
        this.id_6444(new Cls_562().id_8104());
        id_8392(this, id_7471(new Cls_199()));
        this.id_6444(Cls_027(new Cls_667()));
        this.id_6444(id_11485(new Cls_453()));
        id_11486(this, new Cls_035().id_0947());
        this.id_6444(new Cls_022().id_0048());
        id_7358(this, new Cls_676().id_10144());
        this.id_6444(id_4431(new Cls_379()));
    }

    public String id_4970() {
        return this.id_11326;
    }

    public void id_6444(Cls_046 var1) {
        this.id_3905.add(var1);
    }

    public List id_11487() {
        return Collections.unmodifiableList(this.id_3905);
    }

    private Cls_745 id_6225(List var1, Cls_046 var2, int var3) {
        List<Cls_046> var4 = var2 == null ? this.id_3905 : var2.subcommands();
        if (var3 >= var1.size()) {
            return id_7559(this, var2, var3 - 1);
        }

        String var5 = (String)var1.get(var3);

        for (Cls_046 var7 : var4) {
            for (String var9 : var7.names()) {
                if (var9.equalsIgnoreCase(var5)) {
                    Cls_745 var10 = id_5734(this, var1, var7, var3 + 1);
                    if (var10 != null) {
                        return var10;
                    }

                    return new Cls_745(var7, var3);
                }
            }
        }

        return this.id_7217(var2, var3 - 1);
    }

    private Cls_745 id_7217(Cls_046 var1, int var2) {
        return var1 != null ? new Cls_745(var1, var2) : null;
    }

    private List id_9741(Cls_046 var1, String[] var2, int var3) {
        if (!Cls_834.id_0021()) {
            id_11488();
        }

        List<Cls_647> var4 = var1.parameters();
        ArrayList var5 = new ArrayList();
        int var6 = var3 + 1;
        int var7 = var2.length;

        for (Cls_647 var9 : var4) {
            if (var9.vararg()) {
                ArrayList var15 = new ArrayList();

                for (int var11 = var6; var11 < var7; var11++) {
                    Cls_714 var12 = var9.validator().validate(var2[var11]);
                    if (var12 instanceof Cls_609) {
                        return null;
                    }

                    var15.add(((Cls_034)var12).value());
                }

                var5.add(var15);
                return var5;
            }

            if (var6 >= var7) {
                if (var9.required()) {
                    return null;
                }

                var5.add(null);
            } else {
                Cls_714 var10 = id_9493(var9).validate(var2[var6]);
                if (var10 instanceof Cls_609) {
                    return null;
                }

                var5.add(((Cls_034)var10).value());
                var6++;
            }
        }

        return var5;
    }

    public CompletableFuture id_11489(String var1, int var2) {
        if (var1.startsWith(this.id_11326) && var2 >= id_10084(this.id_11326)) {
            String var3 = var1.substring(0, Math.min(var2, var1.length()));
            String var4 = var3.substring(this.id_11326.length());
            boolean var5 = var4.endsWith(" ");
            String var6 = var4.trim();
            String[] var7 = var6.isEmpty() ? new String[0] : id_3997(var6, "\\s+");
            List<Cls_046> var8 = this.id_3905;
            Cls_046 var9 = null;
            int var10 = 0;

            for (int var11 = 0; var11 < var7.length; var11++) {
                Cls_046 var12 = this.Cls_351(var8, var7[var11]);
                if (var12 == null) {
                    break;
                }

                var9 = var12;
                var10 = var11 + 1;
                var8 = var12.subcommands();
                if (var8.isEmpty()) {
                    break;
                }
            }

            int var25 = var7.length - var10;
            String var26 = !var5 && var7.length > 0 ? var7[var7.length - 1] : "";
            int var13 = id_11490(this.id_11326.length(), var1.lastIndexOf(32, Math.max(0, var2 - 1)) + 1);
            StringRange var14 = StringRange.between(var13, var2);
            ArrayList var15 = new ArrayList();
            if (var9 == null) {
                String var16 = var26.toLowerCase();

                for (Cls_046 var18 : var8) {
                    String var19 = (String)var18.names().getFirst();
                    if (var19.toLowerCase().startsWith(var16)) {
                        var15.add(new Suggestion(var14, var19));
                    }
                }
            } else if (!var8.isEmpty() && var25 == 0) {
                String var28 = var26.toLowerCase();

                for (Cls_046 var32 : var8) {
                    String var34 = (String)var32.names().getFirst();
                    if (id_11491(var34.toLowerCase(), var28)) {
                        var15.add(new Suggestion(var14, var34));
                    }
                }
            } else {
                List var27 = var9.parameters();
                int var29 = var25 - (var5 ? 0 : 1);
                if (var29 < 0) {
                    var29 = 0;
                }

                Cls_647 var31 = null;
                if (var29 >= var27.size()) {
                    if (!var27.isEmpty() && ((Cls_647)var27.getLast()).vararg()) {
                        var31 = (Cls_647)var27.getLast();
                    }
                } else {
                    var31 = (Cls_647)var27.get(var29);
                }

                if (var31 != null) {
                    String var33 = var26.toLowerCase();

                    for (String var21 : var31.validator().suggestions(var33)) {
                        var15.add(new Suggestion(var14, var21));
                    }
                }
            }

            return !var15.isEmpty() ? CompletableFuture.completedFuture(new Suggestions(var14, var15)) : Suggestions.empty();
        } else {
            return Suggestions.empty();
        }
    }

    private static String id_5153(String var0, int var1) {
        return var0.substring(var1);
    }

    private static Cls_046 id_7471(Cls_199 var0) {
        return var0.id_3945();
    }

    private static StringBuilder id_7570(StringBuilder var0, String var1) {
        return var0.append(var1);
    }

    private static StringBuilder id_11175(StringBuilder var0, String var1) {
        return var0.append(var1);
    }

    private static String id_6328(String var0, int var1, int var2, int var3) {
        return id_4180(var0, var1, var2, var3);
    }

    private static Cls_745 id_5734(Cls_812 var0, List var1, Cls_046 var2, int var3) {
        return var0.id_6225(var1, var2, var3);
    }

    public void id_4958(String var1) {
        this.id_11326 = var1;
    }

    private static String id_7497(String var0, int var1, int var2, int var3) {
        return id_4180(var0, var1, var2, var3);
    }

    private static void id_11488() {
        Cls_834.id_0022();
    }

    private static String id_11492(String var0, int var1, int var2, int var3) {
        return id_4180(var0, var1, var2, var3);
    }

    private static Cls_677 id_9493(Cls_647 var0) {
        return var0.validator();
    }

    private static int id_10084(String var0) {
        return var0.length();
    }

    private static Cls_046 Cls_027(Cls_667 var0) {
        return var0.id_8082();
    }

    private static String[] id_3997(String var0, String var1) {
        return var0.split(var1);
    }

    private static String id_9850(String var0, int var1, int var2, int var3) {
        return id_4180(var0, var1, var2, var3);
    }

    private static int id_11490(int var0, int var1) {
        return Math.max(var0, var1);
    }

    private static void id_7663(class_2561 var0) {
        id_0847.id_0850(var0);
    }

    private static boolean id_11491(String var0, String var1) {
        return var0.startsWith(var1);
    }

    private static String[] ehfguajk(String var0) {
        return var0.split("\u0003\u001e", -1);
    }

    private static boolean id_10067(String var0) {
        return var0.isEmpty();
    }

    private static String id_11493(String var0, int var1, int var2, int var3) {
        return id_4180(var0, var1, var2, var3);
    }

    private static String[] id_7262(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static void id_11486(Cls_812 var0, Cls_046 var1) {
        var0.id_6444(var1);
    }

    private static Cls_046 id_11485(Cls_453 var0) {
        return var0.id_6082();
    }

    private static class_2561 id_8922(String var0) {
        return class_2561.method_30163(var0);
    }

    private Cls_046 Cls_351(List<Cls_046> var1, String var2) {
        for (Cls_046 var4 : var1) {
            for (String var6 : var4.names()) {
                if (var6.equalsIgnoreCase(var2)) {
                    return var4;
                }
            }
        }

        return null;
    }

    private static Cls_046 id_4431(Cls_379 var0) {
        return var0.id_6478();
    }

    private static Cls_745 id_7559(Cls_812 var0, Cls_046 var1, int var2) {
        return var0.id_7217(var1, var2);
    }

    private static int id_11494(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String id_11495(String var0, int var1, int var2, int var3) {
        return id_4180(var0, var1, var2, var3);
    }

    private static void id_11496(Exception var0) {
        var0.printStackTrace();
    }

    private static String id_4180(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ -1214261895 ^ var2 ^ var5 * 1344630807 ^ id_8629, 15) ^ id_1350);
        }

        return new String(var4);
    }

    private static void id_7358(Cls_812 var0, Cls_046 var1) {
        var0.id_6444(var1);
    }

    private static void id_7986(Cls_812 var0, Cls_046 var1) {
        var0.id_6444(var1);
    }

    private static void id_8392(Cls_812 var0, Cls_046 var1) {
        var0.id_6444(var1);
    }

    public boolean id_7886(String var1) {
        if (!var1.startsWith(this.id_11326)) {
            return false;
        }

        try {
            String[] var2 = id_5153(var1, this.id_11326.length()).split("\\s+");
            if (var2.length == 0 || id_10067(var2[0])) {
                return true;
            }

            List var3 = Arrays.asList(var2);
            Cls_745 var4 = this.id_6225(var3, null, 0);
            if (var4 == null) {
                id_0847.id_0850(id_8922("Unknown command."));
                return true;
            }

            Cls_046 var5 = (Cls_046)var4.command();
            int var6 = (Integer)var4.index();
            if (!var5.executable()) {
                id_7663(class_2561.method_30163("Command is not executable."));
                return true;
            }

            List var7 = this.id_9741(var5, var2, var6);
            if (var7 == null) {
                StringBuilder var8 = new StringBuilder(
                    id_11492(
                        "䁽\ue848ၧ롭怒蠀〠\ud897Âꣳ僢\uf894₵좩煖餌䅾\ue978ᄃ뤢愯觘㇁\ud9eeƆ꧉凲輦≋쩋牢騕䉙\uea7d",
                        -1398764735,
                        -581041081,
                        id_11494(951890356, 4)
                    )
                );
                id_7570(var8, this.id_11326).append((String)var5.names().getFirst());

                for (Cls_647 var10 : var5.parameters()) {
                    var8.append(" ");
                    if (var10.required()) {
                        id_11175(var8, "<").append(var10.name()).append(">");
                    } else {
                        var8.append("[").append(var10.name()).append("]");
                    }
                }

                id_0847.id_0850(class_2561.method_30163(var8.toString()));
                return true;
            }

            var5.handler().execute(new Cls_041(var5, var7));
        } catch (Exception var13) {
            id_0847.id_0850(class_2561.method_30163("Error executing command: " + var13.getMessage()));
            id_11496(var13);
        }

        return true;
    }
}
