package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.StreamSupport;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.text.Text;
import net.minecraft.client.session.Session;
import net.minecraft.client.world.ClientWorld;
import us.movy.moondlc.Moondlc;

public class Cls_504 implements Cls_412 {
    private Entity id_8448 = null;
    private final List id_8449 = new ArrayList();
    private static final int Cls_801 = 1513881329;
    private static final int id_8450 = 1231839401;

    public void id_8452() {
        int var1 = 0;

        if (this.id_8449.isEmpty()) {
            id_0847.id_0848(Text.of(Cls_681.id_1398("commands.target.empty")));
        } else {
            var1 = 0;
            while (!(var1 >= this.id_8449.size())) {
                String var2 = (String)this.id_8449.get(var1);
                id_0847.id_0848(
                    Text.of(
                        String.format(
                            Cls_681.id_1398(
                                "commands.targ"
                                    .concat(
                                        id_8453(
                                            "นㆉ砝嚚鴽\u0fe6ꋗ\ue839얁ఫㅷ秚匐",
                                            Integer.reverse(-2136801700) ^ -1248413374,
                                            -28908669,
                                            Integer.rotateLeft(737569286, 14)
                                        )
                                    )
                            ),
                            (Integer)(var1 + 1),
                            var2
                        )
                    )
                );
                var1++;
            }
        }
    }

    private Boolean id_8458(Entity var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return !this.id_8449.contains(var1.getName().getString());
        }
    }

    public Entity id_8459(Cls_339 var1) {
        Entity var3 = null;

        if (mc.world != null) {
            Comparator var2 = Comparator.comparing(this::id_8458).thenComparing(var1.id_5013());
            var3 = StreamSupport.<Entity>stream(mc.world.getEntities().spliterator(), false).filter(var1::id_4588).min((Comparator<Entity>)var2).orElse(null);
        } else {
            var3 = null;
        }

        return var3;
    }

    public Entity id_5621() {
        return this.id_8448;
    }

    public LivingEntity Cls_115() {
        return Moondlc.getInstance().getTargetManager().id_5621() instanceof LivingEntity var1 ? var1 : null;
    }

    public void id_8469() {
        this.id_8448 = null;
    }

    public boolean id_8470(String var1) {
        return this.id_8449.contains(var1);
    }

    public List id_8472() {
        return this.id_8449;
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
                Text.of(
                    Cls_681.id_1398(id_8453(
                            "编첼\uf6fb롹ቄ麍厢旷⢃ȟ춏\uf53e뭪\u0ffe鰪嚒摞⦗ŕ쬐\uf5bd룷㋄",
                            -381197603,
                            Integer.reverse(1431465129) ^ 339910962,
                            -2038656402
                        ))
                )
            );
        } else {
            id_0847.id_0848(Text.of(Cls_681.id_1398(
                        id_8453(
                            "跐䅙\uea95Ꙕᐶ\udef4俬禺㝩讞쉉\ue8f3ꏘᔇ\udc94匏硪㒿踀뿅\ue907",
                            Integer.rotateLeft(-1806711738, 26),
                            -24683842,
                            -2038656402
                        )
                    )));
        }
    }

    public void id_7747(LivingEntity var1) {
        this.id_8448 = var1;
    }

    public void id_8477(Cls_339 var1) {
        this.id_8448 = this.id_8459(var1);
    }

    public void id_1654(String var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        if (Moondlc.getInstance().getFriendManager().id_1107().contains(var1)) {
            id_0847.id_0850(Text.of(Cls_681.id_1398("commands.target.friend_error")));
        } else if (this.id_8449.contains(var1)) {
            id_0847.id_0850(Text.of(Cls_681.id_3153("commands.target.already_exists", var1)));
        } else if (var1.equalsIgnoreCase(mc.getSession().getUsername())) {
            id_0847.id_0850(Text.of(Cls_681.id_1398("commands.target.self_error")));
        } else {
            this.id_8449.add(var1);
            id_0847.id_0848(Text.of(Cls_681.id_3153("commands.".concat("target.added"), new Object[]{var1})));
        }
    }

    public void id_8479(String var1) {
        if (this.id_8449.contains(var1)) {
            this.id_8449.remove(var1);
            id_0847.id_0848(Text.of(Cls_681.id_3153("commands.target.removed", var1)));
        } else {
            id_0847.id_0850(Text.of(Cls_681.id_3153("commands.target.not_found", new Object[]{var1})));
        }
    }
}
