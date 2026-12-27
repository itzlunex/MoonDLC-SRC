package us.m0vy.moondlc.m0vyguard;

public final class GuiRangeSettingComponent extends GuiRangeComponent {
    public GuiRangeSettingComponent(RangeSetting rangeSetting, VisibilityCondition visible) {
        super(rangeSetting, visible::visible);
    }
}
