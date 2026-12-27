package us.m0vy.moondlc.m0vyguard;

public class StaffStorage extends StringListStorage {
    private static final StaffStorage STAFF_STORAGE = new StaffStorage();

    @Override
    public String Cls_223() {
        return "staffs";
    }

    public static StaffStorage getInstance() {
        return STAFF_STORAGE;
    }
}
