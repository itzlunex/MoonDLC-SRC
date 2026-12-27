package us.m0vy.moondlc.m0vyguard;

import java.util.List;

public class Cls_619 extends Cls_093 {
    private final List<String> id_9551;

    public Cls_619(String var1, List<String> var2, String var3) {
        super(var1, var2.contains(var3) ? var3 : (String)var2.get(0));
        this.id_9551 = List.copyOf(var2);
    }

    public boolean id_1782(String var1) {
        return this.id_1922 != null && ((String)this.id_1922).equalsIgnoreCase(var1);
    }

    @Override
    public String Cls_385() {
        return (String)this.id_1922;
    }

    public int id_7947() {
        return Math.max(0, this.id_9551.indexOf(this.id_1922));
    }

    @Override
    public void id_1923(String var1) {
        if (var1 != null) {
            this.id_9552(var1.trim());
        }
    }

    public void id_9553(int var1) {
        if (var1 >= 0 && var1 < this.id_9551.size()) {
            this.id_1924((String)this.id_9551.get(var1));
        }
    }

    public void id_9552(String var1) {
        for (String var3 : this.id_9551) {
            if (var3.equalsIgnoreCase(var1)) {
                this.id_1924(var3);
                return;
            }
        }
    }

    private static String[] ubmxb52cen6d5i(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public List id_6903() {
        return this.id_9551;
    }
}
