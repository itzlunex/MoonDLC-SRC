package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.StreamSupport;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_2561;
import net.minecraft.class_320;
import net.minecraft.class_638;
import us.movy.moondlc.Moondlc;

public class Cls_504 implements Cls_412 {
    private class_1297 id_8448 = null;
    private final List id_8449 = new ArrayList();
    private static final int Cls_801 = 1513881329;
    private static final int id_8450 = 1231839401;

    public void id_8452() {
        int var1 = 0;

        if (this.id_8449.isEmpty()) {
            id_8456(class_2561.method_30163(id_8457("commands.target.empty")));
        } else {
            var1 = 0;
            while (!(var1 >= this.id_8449.size())) {
                String var2 = (String)this.id_8449.get(var1);
                id_0847.id_0848(
                    class_2561.method_30163(
                        String.format(
                            Cls_681.id_1398(
                                "commands.targ"
                                    .concat(
                                        id_8453(
                                            "นㆉ砝嚚鴽\u0fe6ꋗ\ue839얁ఫㅷ秚匐",
                                            id_8454(-2136801700) ^ -1248413374,
                                            -28908669,
                                            id_8455(737569286, 14)
                                        )
                                    )
                            ),
                            CrystalTapModule(var1 + 1),
                            var2
                        )
                    )
                );
                var1++;
            }
        }
    }

    private Boolean id_8458(class_1297 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return !this.id_8449.contains(var1.method_5477().getString());
        }
    }

    public class_1297 id_8459(Cls_339 var1) {
        class_1297 var3 = null;

        if (mc.field_1687 != null) {
            Comparator var2 = Comparator.comparing(this::id_8458).thenComparing(var1.id_5013());
            var3 = StreamSupport.<class_1297>stream(id_8460(mc.field_1687).spliterator(), false).filter(var1::id_4588).min((Comparator<class_1297>)var2).orElse(null);
        } else {
            var3 = null;
        }

        return var3;
    }

    private static String id_8461(String var0, int var1, int var2, int var3) {
        return id_8453(var0, var1, var2, var3);
    }

    public class_1297 id_5621() {
        return this.id_8448;
    }

    private static String id_8462(String var0, int var1, int var2, int var3) {
        return id_8453(var0, var1, var2, var3);
    }

    public class_1309 Cls_115() {
        return id_5408(id_7626().getTargetManager()) instanceof class_1309 var1 ? var1 : null;
    }

    private static class_2561 id_8463(String var0) {
        return class_2561.method_30163(var0);
    }

    private static class_2561 id_8464(String var0) {
        return class_2561.method_30163(var0);
    }

    private static class_2561 id_8465(String var0) {
        return class_2561.method_30163(var0);
    }

    private static String id_8466(class_320 var0) {
        return var0.method_1676();
    }

    private static class_2561 id_8467(String var0) {
        return class_2561.method_30163(var0);
    }

    private static String id_8468(String var0, Object[] var1) {
        return Cls_681.id_3153(var0, var1);
    }

    private static void id_3990(class_2561 var0) {
        id_0847.id_0848(var0);
    }

    private static int id_8454(int var0) {
        return Integer.reverse(var0);
    }

    public void id_8469() {
        this.id_8448 = null;
    }

    public boolean id_8470(String var1) {
        return this.id_8449.contains(var1);
    }

    private static String id_8471(String var0, Object[] var1) {
        return Cls_681.id_3153(var0, var1);
    }

    public List id_8472() {
        return this.id_8449;
    }

    private static String id_8473(String var0, String var1) {
        return var0.concat(var1);
    }

    private static void id_8456(class_2561 var0) {
        id_0847.id_0848(var0);
    }

    private static int id_5740(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String id_8453(String var0, int var1, int var2, int var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ 1707662070) + Cls_801 ^ Integer.reverse(var2 + var5 * -1963378447), 26) - id_8450);
        }

        return new String(var4);
    }

    private static Cls_769 id_8474(Moondlc var0) {
        return var0.getFriendManager();
    }

    private static String id_2510(String var0) {
        return Cls_681.id_1398(var0);
    }

    private static String id_8457(String var0) {
        return Cls_681.id_1398(var0);
    }

    private static class_1297 id_5408(Cls_504 var0) {
        return var0.id_5621();
    }

    private static Integer CrystalTapModule(int var0) {
        return var0;
    }

    private static String[] id_8475(String var0) {
        return var0.split("\u0006\u0016", -1);
    }

    private static Moondlc id_7626() {
        return Moondlc.getInstance();
    }

    private static String[] i8uaelq6yd(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static int id_8455(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static Iterable<class_1297> id_8460(class_638 var0) {
        return var0.method_18112();
    }

    private static void Cls_583() {
        Cls_834.id_0022();
    }

    private static int id_8476(int var0) {
        return Integer.reverse(var0);
    }

    public void id_7699() {
        this.id_8448 = null;
    }

    public void id_5842() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (!this.id_8449.isEmpty()) {
            this.id_8449.clear();
            id_0847.id_0848(
                class_2561.method_30163(
                    id_2510(
                        id_8453(
                            "编첼\uf6fb롹ቄ麍厢旷⢃ȟ춏\uf53e뭪\u0ffe鰪嚒摞⦗ŕ쬐\uf5bd룷㋄",
                            -381197603,
                            id_8476(1431465129) ^ 339910962,
                            -2038656402
                        )
                    )
                )
            );
        } else {
            id_3990(
                id_8464(
                    Cls_681.id_1398(
                        id_8453(
                            "跐䅙\uea95Ꙕᐶ\udef4俬禺㝩讞쉉\ue8f3ꏘᔇ\udc94匏硪㒿踀뿅\ue907",
                            id_5740(-1806711738, 26),
                            -24683842,
                            -2038656402
                        )
                    )
                )
            );
        }
    }

    public void id_7747(class_1309 var1) {
        this.id_8448 = var1;
    }

    public void id_8477(Cls_339 var1) {
        this.id_8448 = this.id_8459(var1);
    }

    public void id_1654(String var1) {
        if (!Cls_834.id_0021()) {
            Cls_583();
            throw null;
        }

        if (id_8474(Moondlc.getInstance()).id_1107().contains(var1)) {
            id_0847.id_0850(class_2561.method_30163(Cls_681.id_1398("commands.target.friend_error")));
        } else if (this.id_8449.contains(var1)) {
            id_0847.id_0850(class_2561.method_30163(Cls_681.id_3153("commands.target.already_exists", var1)));
        } else if (var1.equalsIgnoreCase(id_8466(mc.method_1548()))) {
            id_0847.id_0850(id_8465(Cls_681.id_1398("commands.target.self_error")));
        } else {
            this.id_8449.add(var1);
            id_0847.id_0848(id_8467(id_8471(id_8473("commands.", "target.added"), new Object[]{var1})));
        }
    }

    public void id_8479(String var1) {
        if (this.id_8449.contains(var1)) {
            this.id_8449.remove(var1);
            id_0847.id_0848(class_2561.method_30163(Cls_681.id_3153("commands.target.removed", var1)));
        } else {
            id_0847.id_0850(id_8463(id_8468("commands.target.not_found", new Object[]{var1})));
        }
    }
}
