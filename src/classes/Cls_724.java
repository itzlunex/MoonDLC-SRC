package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_2596;

public final class Cls_724 {
    private final class_2596 id_4704;
    private final Cls_184 id_10648;

    public Cls_724(class_2596 packet, Cls_184 packetType) {
        this.id_4704 = packet;
        this.id_10648 = packetType;
    }

    @Override
    public final boolean equals(Object var1) {
        if (this == var1) return true;
        if (!(var1 instanceof Cls_724 that)) return false;
        return java.util.Objects.equals(this.id_4704, that.id_4704) && java.util.Objects.equals(this.id_10648, that.id_10648);
    }

    @Override
    public final String toString() {
        return "Cls_724[" + "id_4704=" + this.id_4704 + ", " + "id_10648=" + this.id_10648 + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.id_4704, this.id_10648);
    }

    public class_2596 packet() {
        return this.id_4704;
    }

    public boolean isSend() {
        int var5 = this.id_10648 == Cls_184.id_3562 ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var5 ^= 15230;
        }

        return var5 != 0;
    }

    public boolean isReceive() {
        if (!ssc1ydg5zsxfwqt()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return this.id_10648 == Cls_184.id_2661;
        }
    }

    private static String[] dhdd5ph3(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public Cls_184 packetType() {
        return this.id_10648;
    }

    private static boolean ssc1ydg5zsxfwqt() {
        return Cls_834.id_0021();
    }
}
