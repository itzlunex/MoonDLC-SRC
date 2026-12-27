package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.text.Text;
import net.minecraft.client.session.Session;
import us.movy.moondlc.Moondlc;

public class FriendManager implements ClientAccess {
    private final List friends = new ArrayList();
    private static final int id_6799 = 1051325597;
    private static final int id_9162 = 711402959;
    private static final int Cls_834 = 671737543;

    public FriendManager() {
        this.id_11133();
    }

    public void id_11133() {
        if (!us.m0vy.moondlc.m0vyguard.LauncherSession.isVerified()) {
            us.m0vy.moondlc.m0vyguard.LauncherSession.markUnverified();
        }

        FriendStorage.getInstance().id_5901();
        this.friends.clear();
        this.friends.addAll(FriendStorage.getInstance().createList());
    }

    public void addFriend(String usernameBar) {
        if (us.m0vy.moondlc.m0vyguard.LauncherSession.isVerified()) {
            if (Moondlc.getInstance().getTargetManager().getList().contains(usernameBar)) {
                ChatUtil.addMessage(Text.of(Localization.translate("commands.friends.target")));
            } else if (this.friends.contains(usernameBar)) {
                ChatUtil.sendMessage(
                    Text.of(
                        Localization.id_3153(
                            "commands.friends.exists",
                            usernameBar
                        )
                    )
                );
            } else if (usernameBar.equalsIgnoreCase(mc.getSession().getUsername())) {
                ChatUtil.addMessage(Text.of(Localization.translate("commands.friends.self")));
            } else {
                this.friends.add(usernameBar);
                FriendStorage.getInstance().add(usernameBar);
                ChatUtil.sendMessage(
                    Text.of(Localization.id_3153(
                            "commands.friends.added",
                            usernameBar
                        ))
                );
            }

            return;
        }

        us.m0vy.moondlc.m0vyguard.LauncherSession.markUnverified();
        throw null;
    }

    public void toggleFriend(String arguments2) {
        if (us.m0vy.moondlc.m0vyguard.LauncherSession.isTampered()) {
            throw null;
        }

        if (this.friends.contains(arguments2)) {
            this.friends.remove(arguments2);
            FriendStorage.getInstance().remove(arguments2);
            ChatUtil.sendMessage(Text.of(
                    Localization.id_3153(
                        "commands.friends.removed", arguments2
                    )
                ));
        } else {
            ChatUtil.sendMessage(
                Text.of(
                    Localization.id_3153(
                        "commands.friends.not_exists",
                        arguments2
                    )
                )
            );
        }
    }

    public void clearFriends() {
        if (!this.friends.isEmpty()) {
            this.friends.clear();
            FriendStorage.getInstance().clear();
            ChatUtil.sendMessage(Text.of(Localization.translate("commands.friends.cleared")));
        } else {
            ChatUtil.addMessage(Text.of(Localization.translate("commands.friends.empty")));
        }
    }

    public List<String> unmodifiableList() {
        return Collections.unmodifiableList(this.friends);
    }

    public boolean isFriend(String name) {
        return this.friends.contains(name);
    }
}
