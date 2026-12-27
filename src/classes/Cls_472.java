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
                        var14.add((Long)var20);
                    }

                    if (!var14.isEmpty()) {
                        String var31 = var12.substring(var15).trim();
                        if (!var31.isEmpty()) {
                            for (Long var33 : var14) {
                                var6.add(new id_4753(var33, var31));
                            }
                        }
                    }
                }
            }

            if (var6.isEmpty()) {
                return id_8056(var0, var1, var2, var3);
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

                List var19 = id_8060(var27.id_7374, var28, var32);
                var25.add(new id_4759(var28, var32, var27.id_7374, var19));
            }

            return new Cls_472(var0, var1, var2, var3, var25, true);
        } else {
            return id_8056(var0, var1, var2, var3);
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
            if (var1 >= var4.id_8053() && var1 <= var4.id_5631()) {
                return var4;
            }

            if (var1 < var4.id_8053()) {
                if (var3 > 0) {
                    id_4759 var5 = (id_4759)this.id_6478.get(var3 - 1);
                    if (var1 - var5.id_5631() < var4.id_8053() - var1) {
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
            if (var1 >= var4.id_8053() && var1 <= var4.id_5631()) {
                return var3;
            }

            if (var1 < var4.id_8053()) {
                return var3 > 0 ? var3 - 1 : 0;
            }
        }

        return this.id_6478.size() - 1;
    }

    public static Cls_472 id_8056(String var0, String var1, String var2, long var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        String var5;
        if (var1 == null || var1.isEmpty()) {
            var5 = "Music Pl".concat("aying");
        } else if (var2 != null && !var2.isEmpty()) {
            var5 = var1 + " • " + var2;
        } else {
            var5 = var1;
        }

        long var6 = var3 > 0L ? var3 : 240000L;
        List var8 = id_8060(var5, 0L, var6);
        List var9 = List.of(new id_4759(0L, var6, var5, var8));
        return new Cls_472(var0, var1, var2, var3, var9, false);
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

    private static int id_8050(id_4753 var0, id_4753 var1) {
        return Long.compare(var0.id_1689, var1.id_1689);
    }
}
