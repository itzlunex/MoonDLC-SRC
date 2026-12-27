package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.class_2561;
import net.minecraft.class_320;
import us.movy.moondlc.Moondlc;

public class Cls_769 implements Cls_412 {
    private final List id_6667 = new ArrayList();
    private static final int id_6799 = 1051325597;
    private static final int id_9162 = 711402959;
    private static final int Cls_834 = 671737543;

    public Cls_769() {
        this.id_11133();
    }

    public void id_11133() {
        if (!us.m0vy.moondlc.m0vyguard.Cls_834.id_0021()) {
            id_11134();
        }

        id_11135(Cls_277.id_0149());
        this.id_6667.clear();
        this.id_6667.addAll(id_4812().id_4068());
    }

    public void id_7603(String var1) {
        if (us.m0vy.moondlc.m0vyguard.Cls_834.id_0021()) {
            if (Moondlc.getInstance().getTargetManager().id_8472().contains(var1)) {
                id_0847.id_0850(class_2561.method_30163(Cls_681.id_1398("commands.friends.target")));
            } else if (this.id_6667.contains(var1)) {
                id_0847.id_0848(
                    class_2561.method_30163(
                        Cls_681.id_3153(
                            id_3353(
                                id_11137(
                                    "雡\uf81f䬫\uda59\u2d6b벖ྪ黏\ue1bd",
                                    1682526767,
                                    id_11138(-216486437) ^ -114212446,
                                    1085214522
                                ),
                                id_11139("Ʇ쥗空\ueb04ᰱ跉㻨꿇킣䉌\uf36b搃锺id_11140", 1754028261, -2120203731, id_11141(-37161419) ^ -322954107)
                            ),
                            var1
                        )
                    )
                );
            } else if (var1.equalsIgnoreCase(id_11142(mc.method_1548()))) {
                id_0847.id_0850(class_2561.method_30163(Cls_681.id_1398("commands.friends.self")));
            } else {
                this.id_6667.add(var1);
                id_11143(Cls_277.id_0149(), var1);
                id_0847.id_0848(
                    id_0158(
                        Cls_681.id_3153(
                            id_11139("싫강ἡ蹓祡\ue89c宠쫅떷✍", id_11144(626163737, 15), 1407806283, 1085214522)
                                .concat("riends.added"),
                            var1
                        )
                    )
                );
            }

            return;
        }

        us.m0vy.moondlc.m0vyguard.Cls_834.id_0022();
        throw null;
    }

    public void id_7625(String var1) {
        if (us.m0vy.moondlc.m0vyguard.Cls_834.id_0025()) {
            throw null;
        }

        if (this.id_6667.contains(var1)) {
            this.id_6667.remove(var1);
            id_4159(Cls_277.id_0149(), var1);
            id_11145(
                class_2561.method_30163(
                    Cls_681.id_3153(
                        id_11139("⇧伙id_11146浟驭ஐ뢬⧉嚻쐁産\ue24a፸肁ㆽ廇쾨紂\uea27᭑衡㦎ꚮퟁ", 235750813, -1186131990, id_2332(-1786005631, 24)), var1
                    )
                )
            );
        } else {
            id_0847.id_0848(
                class_2561.method_30163(
                    Cls_681.id_3153(
                        id_11139("ᓹ稇줳塁꽳㺎趲᳗接\uf11f䀽흔♦떟ң毙襁䠀\udf33⹖뵏ಃ鎭\ue2d2燺윋嘾", -1937612555, -936830166, id_11147(-1786005631, 24)),
                        var1
                    )
                )
            );
        }
    }

    public void id_9435() {
        if (!this.id_6667.isEmpty()) {
            this.id_6667.clear();
            id_11148().Cls_534();
            id_11149(id_11150(Cls_681.id_1398("commands.friends.cleared")));
        } else {
            id_7584(class_2561.method_30163(Cls_681.id_1398("commands.friends.empty")));
        }
    }

    public List<String> id_1107() {
        return Collections.unmodifiableList(this.id_6667);
    }

    public boolean id_0177(String var1) {
        return this.id_6667.contains(var1);
    }

    private static String id_11139(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 1422312831 ^ var2 ^ var5 * -1860338825 ^ id_6799, 5) ^ id_9162);
        }

        return new String(var4);
    }

    private static String id_11142(class_320 var0) {
        return var0.method_1676();
    }

    private static void id_11149(class_2561 var0) {
        id_0847.id_0848(var0);
    }

    private static void id_11143(Cls_277 var0, String var1) {
        var0.id_3367(var1);
    }

    private static void id_7584(class_2561 var0) {
        id_0847.id_0850(var0);
    }

    private static int id_11144(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static int id_11138(int var0) {
        return Integer.reverse(var0);
    }

    private static int id_11147(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static int id_11141(int var0) {
        return Integer.reverse(var0);
    }

    private static void id_11135(Cls_277 var0) {
        var0.id_5901();
    }

    private static String id_11137(String var0, int var1, int var2, int var3) {
        return id_11139(var0, var1, var2, var3);
    }

    private static void id_11145(class_2561 var0) {
        id_0847.id_0848(var0);
    }

    private static boolean id_4159(Cls_277 var0, String var1) {
        return var0.id_5898(var1);
    }

    private static class_2561 id_11150(String var0) {
        return class_2561.method_30163(var0);
    }

    private static class_2561 id_0158(String var0) {
        return class_2561.method_30163(var0);
    }

    private static String id_3353(String var0, String var1) {
        return var0.concat(var1);
    }

    private static String[] id_11136(String var0) {
        return var0.split("\u0001\u0013", -1);
    }

    private static String[] xuasee0w4j(String var0) {
        return var0.split("\u0001\u001e", -1);
    }

    private static Cls_277 id_4812() {
        return Cls_277.id_0149();
    }

    private static String id_11151(String var0, int var1, int var2, int var3) {
        return id_11139(var0, var1, var2, var3);
    }

    private static int id_2332(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static Cls_277 id_11148() {
        return Cls_277.id_0149();
    }

    private static void id_11134() {
        us.m0vy.moondlc.m0vyguard.Cls_834.id_0022();
    }
}
