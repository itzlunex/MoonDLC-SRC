package us.m0vy.moondlc.m0vyguard;

public enum WeatherType implements Named {
    NO_CHANGE("No change"),
    SUNNY("Sunny"),
    RAINY("Rainy"),
    SNOWY("Snowy"),
    THUNDER("Thunder");

    private final String text;
    private static final WeatherType[] VALUES = $values();

    @Override
    public String getName() {
        return this.text;
    }

    WeatherType(String text) {
        this.text = text;
    }

    private static WeatherType[] $values() {
        return new WeatherType[]{NO_CHANGE, SUNNY, RAINY, SNOWY, THUNDER};
    }
}
