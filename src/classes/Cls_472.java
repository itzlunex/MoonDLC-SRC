package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Cls_472 {
    private static final Pattern id_7042 = Pattern.compile("\\[(\\d{2}):(\\d{2})\\.(\\d{2,3})\\]");
    private final String id_8039;
    private final String id_6305;
    private final String id_6543;
    private final long id_6359;
    private final List id_6478;
    private final boolean id_8040;
    private static final int id_8041 = 2143956818;
    private static final int id_8042 = 1187715933;

    public Cls_472(String var1, String var2, String var3, long var4, List var6, boolean var7) {
        this.id_8039 = var1;
        this.id_6305 = var2;
        this.id_6543 = var3;
        this.id_6359 = var4;
        this.id_6478 = var6 != null ? var6 : Collections.emptyList();
        this.id_8040 = var7;
    }

    private static String[] qk696j8nq8x(String var0) {
        return var0.split("\u0004\u001c", -1);
    }

    public String id_8044() {
        return this.id_6543;
    }

    public long Cls_778() {
        return this.id_6359;
    }

    public List id_4773() {
        return this.id_6478;
    }

    public boolean id_8046() {
        return this.id_8040 && !this.id_6478.isEmpty();
    }

    public String id_4766() {
        return this.id_6305;
    }

    public String id_8047() {
        return this.id_8039;
    }

    public static Cls_472 id_6959(String var0, String var1, String var2, long var3, String var5) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (var5 != null && !var5.trim().isEmpty()) {
            ArrayList<id_4753> var6 = new ArrayList<>();
            String[] var7 = var5.split("\\r?\\n");

            for (String var11 : var7) {
                String var12 = var11.trim();
                if (!var12.isEmpty()) {
                    Matcher var13 = id_7042.matcher(var12);
                    ArrayList<Long> var14 = new ArrayList<>();

                    int var15;
                    for (var15 = 0; var13.find(); var15 = var13.end()) {
                        long var16 = Long.parseLong(var13.group(1));
                        double var18 = Double.parseDouble(var13.group(2));
                        long var20 = (long)(
                            var16 * (60000L)
                                + var18 * 1000.0
                        );
                        var14.add(id_8048(var20));
                    }

                    if (!var14.isEmpty()) {
                        String var31 = id_8049(var12, var15).trim();
                        if (!var31.isEmpty()) {
                            for (Long var33 : var14) {
                                var6.add(new id_4753(var33, var31));
                            }
                        }
                    }
                }
            }

            if (var6.isEmpty()) {
                return id_5793(var0, var1, var2, var3);
            }

            var6.sort(Cls_472::id_8050);
            ArrayList var25 = new ArrayList(var6.size());

            for (int var26 = 0; var26 < var6.size(); var26++) {
                id_4753 var27 = (id_4753)var6.get(var26);
                long var28 = var27.id_1689;
                long var29 = var26 + 1 < var6.size() ? ((id_4753)var6.get(var26 + 1)).id_1689 : var28 + (4500L);
                long var30 = var29 - var28;
                long var32;
                if (var30 > (7000L)) {
                    var32 = var28
                        + Math.min(
                            var30,
                            Math.max(3000L, var27.id_7374.length() * (110L))
                        );
                } else {
                    var32 = Math.max(var28 + (800L), var29 - (80L));
                }

                List var19 = id_8051(var27.id_7374, var28, var32);
                var25.add(new id_4759(var28, var32, var27.id_7374, var19));
            }

            return new Cls_472(var0, var1, var2, var3, var25, true);
        } else {
            return id_8052(var0, var1, var2, var3);
        }
    }

    public id_4759 id_4760(long var1) {
        if (this.id_6478.isEmpty()) {
            return null;
        }

        if (var1 < ((id_4759)this.id_6478.get(0)).id_8053()) {
            return (id_4759)this.id_6478.get(0);
        }

        for (int var3 = 0; var3 < this.id_6478.size(); var3++) {
            id_4759 var4 = (id_4759)this.id_6478.get(var3);
            if (var1 >= var4.id_8053() && var1 <= id_8054(var4)) {
                return var4;
            }

            if (var1 < id_5752(var4)) {
                if (var3 > 0) {
                    id_4759 var5 = (id_4759)this.id_6478.get(var3 - 1);
                    if (var1 - id_8055(var5) < var4.id_8053() - var1) {
                        return var5;
                    }

                    return var4;
                }

                return var4;
            }
        }

        return (id_4759)this.id_6478.get(this.id_6478.size() - 1);
    }

    public int id_7637(long var1) {
        if (this.id_6478.isEmpty()) {
            return -1;
        }

        for (int var3 = 0; var3 < this.id_6478.size(); var3++) {
            id_4759 var4 = (id_4759)this.id_6478.get(var3);
            if (var1 >= var4.id_8053() && var1 <= id_6933(var4)) {
                return var3;
            }

            if (var1 < id_7983(var4)) {
                return var3 > 0 ? var3 - 1 : 0;
            }
        }

        return this.id_6478.size() - 1;
    }

    public static Cls_472 id_8056(String var0, String var1, String var2, long var3) {
        if (!id_0469()) {
            Cls_834.id_0022();
            throw null;
        }

        String var5;
        if (var1 == null || id_8057(var1)) {
            var5 = id_3075("Music Pl", "aying");
        } else if (var2 != null && !var2.isEmpty()) {
            var5 = var1 + " • " + var2;
        } else {
            var5 = var1;
        }

        long var6 = var3 > 0L ? var3 : 240000L;
        List var8 = id_8058(var5, 0L, var6);
        List var9 = List.of(new id_4759(0L, var6, var5, var8));
        return new Cls_472(var0, var1, var2, var3, var9, false);
    }

    private static String id_8059(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -12354163) + var5 ^ id_8041, 18) ^ var2 + id_8042);
        }

        return new String(var4);
    }

    private static long id_5752(id_4759 var0) {
        return var0.id_8053();
    }

    private static List id_8060(String var0, long var1, long var3) {
        ArrayList var5 = new ArrayList();
        String[] var6 = var0.trim().split("\\s+");
        if (var6.length != 0 && !var6[0].isEmpty()) {
            int var7 = 0;
            int[] var8 = new int[var6.length];

            for (int var9 = 0; var9 < var6.length; var9++) {
                int var10 = Math.max(1, var6[var9].length());
                var8[var9] = var10;
                var7 += var10;
            }

            long var20 = Math.max(400L, var3 - var1);
            long var11 = var1;

            for (int var13 = 0; var13 < var6.length; var13++) {
                long var14 = Math.round((double)var8[var13] / var7 * var20);
                var14 = Math.max(120L, var14);
                long var16 = var13 == var6.length - 1 ? var3 : var11 + var14;
                var5.add(new id_4285(var6[var13], var11, var16));
                var11 = var16;
            }

            return var5;
        } else {
            return var5;
        }
    }

    private static long id_8054(id_4759 var0) {
        return var0.id_5631();
    }

    private static int id_8050(id_4753 var0, id_4753 var1) {
        return Long.compare(var0.id_1689, var1.id_1689);
    }

    private static boolean id_0469() {
        return Cls_834.id_0021();
    }

    private static String id_8049(String var0, int var1) {
        return var0.substring(var1);
    }

    private static long id_6933(id_4759 var0) {
        return var0.id_5631();
    }

    private static Long id_8048(long var0) {
        return var0;
    }

    private static List id_8051(String var0, long var1, long var3) {
        return id_8060(var0, var1, var3);
    }

    private static String id_8061(String var0, int var1, int var2, int var3) {
        return id_8059(var0, var1, var2, var3);
    }

    private static long id_7983(id_4759 var0) {
        return var0.id_8053();
    }

    private static List id_8058(String var0, long var1, long var3) {
        return id_8060(var0, var1, var3);
    }

    private static String[] id_0597(String var0) {
        return var0.split("\u0004\u001b", -1);
    }

    private static boolean id_8057(String var0) {
        return var0.isEmpty();
    }

    private static String id_3075(String var0, String var1) {
        return var0.concat(var1);
    }

    private static long id_8055(id_4759 var0) {
        return var0.id_5631();
    }

    private static Cls_472 id_8052(String var0, String var1, String var2, long var3) {
        return id_8056(var0, var1, var2, var3);
    }

    private static Cls_472 id_5793(String var0, String var1, String var2, long var3) {
        return id_8056(var0, var1, var2, var3);
    }
}
