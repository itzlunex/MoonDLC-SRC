package us.m0vy.moondlc.m0vyguard;

public enum Language {
    EN_US("en_us"),
    RU_RU("ru_ru"),
    UK_UA("uk_ua"),
    PL_PL("pl_pl");

    private final String text;
    private static final Language[] VALUES = $values();

    Language(String text) {
        this.text = text;
    }

    private static Language[] $values() {
        return new Language[]{EN_US, RU_RU, UK_UA, PL_PL};
    }

    public String getCode() {
        return this.text;
    }
}
