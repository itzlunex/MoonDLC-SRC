package us.m0vy.moondlc.m0vyguard;

public class Cls_650 extends Cls_093 {
    public Cls_650(String var1, boolean var2) {
        super(var1, var2);
    }

    @Override
    public String Cls_385() {
        return String.valueOf(this.id_1922);
    }

    public void id_9889() {
        this.id_1924(!this.id_4775());
    }

    public boolean id_4775() {
        return Boolean.TRUE.equals(this.id_1922);
    }

    @Override
    public void id_1923(String var1) {
        if (var1 != null) {
            this.id_1924(Boolean.parseBoolean(var1.trim()));
        }
    }

    public void id_6912(boolean var1) {
        this.id_1924(var1);
    }

    private static String[] bank22v1so4(String var0) {
        return var0.split("\u0007\u0019", -1);
    }
}
