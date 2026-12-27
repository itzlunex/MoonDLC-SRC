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
                            "commands.friends.exists",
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
                            "commands.friends.added",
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
                        "commands.friends.removed", var1
                    )
                ));
        } else {
            id_0847.id_0848(
                Text.of(
                    Cls_681.id_3153(
                        "commands.friends.not_exists",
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
}
