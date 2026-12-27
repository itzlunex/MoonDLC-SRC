package us.m0vy.moondlc.m0vyguard;

public class AuditorViolation {
    private final ViolationSeverity violationSeverity;
    private final String text;
    private final String text2;
    private final float id_6943;
    private final String text3;
    private final double y;
    private final double id_0996;
    private final String text4;
    private final long lastTime;
    private static final int Cls_674 = 133731740;
    private static final int id_9033 = -890769429;

    public AuditorViolation(ViolationSeverity violationSeverity3, String text, String text2, float var4, String text3, double y, double var8, String text4) {
        this.violationSeverity = violationSeverity3;
        this.text = text;
        this.text2 = text2;
        this.id_6943 = Math.min(1.0F, Math.max(0.0F, var4));
        this.text3 = text3;
        this.y = y;
        this.id_0996 = var8;
        this.text4 = text4;
        this.lastTime = System.currentTimeMillis();
    }

    public float id_5370() {
        return this.id_6943;
    }

    public String getText() {
        return this.text;
    }

    public String computeBuilder(boolean fixAdviceInChat) {
        int var2 = Math.round(this.id_6943 * 100.0F);
        String text = var2 >= 85
            ? "§4"
            : (var2 >= 60 ? "§c" : "§e");
        StringBuilder builder = new StringBuilder();
        builder.append("§8[§6PhysicsAuditor§8] ").append(this.violationSeverity.getPrefix()).append(" §8| §f[").append(this.text).append("] §7")
            .append(this.text2)
            .append(" ")
            .append(text)
            .append("(")
            .append(var2)
            .append("% conf)§f: ")
            .append(this.text3);
        if (fixAdviceInChat && this.text4 != null && !this.text4.isEmpty()) {
            builder.append(
                    "\n  §8↳ §eFix: "
                )
                .append(this.text4);
        }

        return builder.toString();
    }

    public String getText2() {
        return this.text2;
    }

    public double getY() {
        return this.y;
    }

    public String getText3() {
        return this.text3;
    }

    public ViolationSeverity getViolationSeverity() {
        return this.violationSeverity;
    }

    public String getText4() {
        return this.text4;
    }

    public double id_7554() {
        return this.id_0996;
    }

    public long getLastTime() {
        return this.lastTime;
    }
}
