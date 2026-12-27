package us.m0vy.moondlc.m0vyguard;

public class FriendStorage extends StringListStorage {
    private static final FriendStorage FRIEND_STORAGE = new FriendStorage();

    @Override
    public String Cls_223() {
        return "friends";
    }

    public static FriendStorage getInstance() {
        return FRIEND_STORAGE;
    }
}
