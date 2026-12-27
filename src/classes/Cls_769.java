package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.text.Text;
import net.minecraft.client.session.Session;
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
            us.m0vy.moondlc.m0vyguard.Cls_834.id_0022();
        }

        Cls_277.id_0149().id_5901();
        this.id_6667.clear();
        this.id_6667.addAll(Cls_277.id_0149().id_4068());
    }

    public void id_7603(String var1) {
        if (us.m0vy.moondlc.m0vyguard.Cls_834.id_0021()) {
            if (Moondlc.getInstance().getTargetManager().id_8472().contains(var1)) {
                id_0847.id_0850(Text.of(Cls_681.id_1398("commands.friends.target")));
            } else if (this.id_6667.contains(var1)) {
                id_0847.id_0848(
                    Text.of(
                        Cls_681.id_3153(
                            id_11139("雡\uf81f䬫\uda59\u2d6b벖ྪ黏\ue1bd", 1682526767, Integer.reverse(-216486437) ^ -114212446, 1085214522).concat(id_11139("Ʇ쥗空\ueb04ᰱ跉㻨꿇킣䉌\uf36b搃锺id_11140", 1754028261, -2120203731, Integer.reverse(-37161419) ^ -322954107)),
                            var1
                        )
                    )
                );
            } else if (var1.equalsIgnoreCase(mc.getSession().getUsername())) {
                id_0847.id_0850(Text.of(Cls_681.id_1398("commands.friends.self")));
            } else {
                this.id_6667.add(var1);
                Cls_277.id_0149().id_3367(var1);
                id_0847.id_0848(
                    Text.of(Cls_681.id_3153(
                            id_11139("싫강ἡ蹓祡\ue89c宠쫅떷✍", Integer.rotateLeft(626163737, 15), 1407806283, 1085214522)
                                .concat("riends.added"),
                            var1
                        ))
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
            Cls_277.id_0149().id_5898(var1);
            id_0847.id_0848(Text.of(
                    Cls_681.id_3153(
                        id_11139("⇧伙id_11146浟驭ஐ뢬⧉嚻쐁産\ue24a፸肁ㆽ廇쾨紂\uea27᭑衡㦎ꚮퟁ", 235750813, -1186131990, Integer.rotateLeft(-1786005631, 24)), var1
                    )
                ));
        } else {
            id_0847.id_0848(
                Text.of(
                    Cls_681.id_3153(
                        id_11139("ᓹ稇줳塁꽳㺎趲᳗接\uf11f䀽흔♦떟ң毙襁䠀\udf33⹖뵏ಃ鎭\ue2d2燺윋嘾", -1937612555, -936830166, Integer.rotateLeft(-1786005631, 24)),
                        var1
                    )
                )
            );
        }
    }

    public void id_9435() {
        if (!this.id_6667.isEmpty()) {
            this.id_6667.clear();
            Cls_277.id_0149().Cls_534();
            id_0847.id_0848(Text.of(Cls_681.id_1398("commands.friends.cleared")));
        } else {
            id_0847.id_0850(Text.of(Cls_681.id_1398("commands.friends.empty")));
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
}
