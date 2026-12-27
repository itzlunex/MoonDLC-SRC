package us.m0vy.moondlc.m0vyguard;

public enum TimeOfDay implements Named {
    NO_CHANGE("No change"),
    DAWN("Dawn"),
    DAY("Day"),
    NOON("Noon"),
    DUSK("Dusk"),
    NIGHT("Night"),
    MID_NIGHT("Mid Night");

    private final String text;
    private static final TimeOfDay[] VALUES = $values();

    @Override
    public String getName() {
        return this.text;
    }

    TimeOfDay(String text) {
        this.text = text;
    }

    private static TimeOfDay[] $values() {
        TimeOfDay[] timeOfDays = new TimeOfDay[7];
        timeOfDays[0] = NO_CHANGE;
        timeOfDays[1] = DAWN;
        timeOfDays[2] = DAY;
        timeOfDays[3] = NOON;
        timeOfDays[4] = DUSK;
        timeOfDays[5] = NIGHT;
        timeOfDays[6] = MID_NIGHT;
        return timeOfDays;
    }
}
