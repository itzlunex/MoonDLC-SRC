package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;

public class Cls_327 extends Cls_210 {
    private static final int id_1679 = 360372956;
    private static final int id_0715 = -1519443540;

    public Cls_327() {
        super("Basic");
    }

    @Override
    public Cls_356 id_4398(Cls_356 var1, Cls_356 var2, Vec3d var3, Entity var4) {
        return var2;
    }

    private static String id_5879(String var0, int var1, int var2, int var3) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 10143673 ^ var2 - var5) + id_0715, 11) ^ id_1679 + var5 * 1357597491);
        }

        return new String(var4);
    }

    private static String[] b8aokor3g(String var0) {
        return var0.split("\u0003\u0012", -1);
    }
}
