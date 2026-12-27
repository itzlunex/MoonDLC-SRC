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

public class TargetManager implements ClientAccess {
    private Entity entity = null;
    private final List list = new ArrayList();
    private static final int Cls_801 = 1513881329;
    private static final int id_8450 = 1231839401;

    public void listTargets() {
        int var1 = 0;

        if (this.list.isEmpty()) {
            ChatUtil.sendMessage(Text.of(Localization.translate("commands.target.empty")));
        } else {
            var1 = 0;
            while (!(var1 >= this.list.size())) {
                String list = (String)this.list.get(var1);
                ChatUtil.sendMessage(
                    Text.of(
                        String.format(
                            Localization.translate(
                                "commands.target.list_entry"
                            ),
                            (Integer)(var1 + 1),
                            list
                        )
                    )
                );
                var1++;
            }
        }
    }

    private Boolean id_8458(Entity entity) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            return !this.list.contains(entity.getName().getString());
        }
    }

    public Entity computeEntity(TargetFilter targetFilter) {
        Entity entity = null;

        if (mc.world != null) {
            Comparator comparator = Comparator.comparing(this::id_8458).thenComparing(targetFilter.getComparator());
            entity = StreamSupport.<Entity>stream(mc.world.getEntities().spliterator(), false).filter(targetFilter::id_4588).min((Comparator<Entity>)comparator).orElse(null);
        } else {
            entity = null;
        }

        return entity;
    }

    public Entity getEntity() {
        return this.entity;
    }

    public LivingEntity Cls_115() {
        return Moondlc.getInstance().getTargetManager().getEntity() instanceof LivingEntity entity ? entity : null;
    }

    public void updateEntity() {
        this.entity = null;
    }

    public boolean id_8470(String text) {
        return this.list.contains(text);
    }

    public List getList() {
        return this.list;
    }

    public void clearTarget() {
        this.entity = null;
    }

    public void sendMessage() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (!this.list.isEmpty()) {
            this.list.clear();
            ChatUtil.sendMessage(
                Text.of(
                    Localization.translate("commands.target.cleared")
                )
            );
        } else {
            ChatUtil.sendMessage(Text.of(Localization.translate(
                        "commands.target.empty"
                    )));
        }
    }

    public void setEntity(LivingEntity target) {
        this.entity = target;
    }

    public void updateEntity(TargetFilter targetFilter) {
        this.entity = this.computeEntity(targetFilter);
    }

    public void addTarget(String text) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        if (Moondlc.getInstance().getFriendManager().unmodifiableList().contains(text)) {
            ChatUtil.addMessage(Text.of(Localization.translate("commands.target.friend_error")));
        } else if (this.list.contains(text)) {
            ChatUtil.addMessage(Text.of(Localization.id_3153("commands.target.already_exists", text)));
        } else if (text.equalsIgnoreCase(mc.getSession().getUsername())) {
            ChatUtil.addMessage(Text.of(Localization.translate("commands.target.self_error")));
        } else {
            this.list.add(text);
            ChatUtil.sendMessage(Text.of(Localization.id_3153("commands.target.added", new Object[]{text})));
        }
    }

    public void sendMessage(String text) {
        if (this.list.contains(text)) {
            this.list.remove(text);
            ChatUtil.sendMessage(Text.of(Localization.id_3153("commands.target.removed", text)));
        } else {
            ChatUtil.addMessage(Text.of(Localization.id_3153("commands.target.not_found", new Object[]{text})));
        }
    }
}
