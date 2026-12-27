package us.m0vy.moondlc.m0vyguard;

public class FireworkBoostCalculator {
    public Pair createPair() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        return new Pair(1.0F, 1.0F);
    }
}
