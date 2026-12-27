package us.m0vy.moondlc.m0vyguard;

import java.util.List;
import java.util.Map.Entry;
import java.util.function.Consumer;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import net.minecraft.text.Text;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.util.math.MatrixStack;
import us.movy.moondlc.Moondlc;

public class Cls_562 implements Cls_412, Cls_341 {
    private final Cls_255<Cls_021> id_9050 = this::id_9051;
    private static final int Cls_103 = -1215187454;
    private static final int id_9052 = 1338078499;

    public Cls_562() {
        Moondlc.getInstance().getEventManager().id_3618(this);
    }

    private static void id_7646(Cls_142 var0) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        var0.id_0831("add", "del", "clear");
    }

    public Cls_046 id_8104() {
        return Cls_104.id_2195("waypoint").VehicleBoostModule(new String[]{"way"}).WaypointsModule("Manage waypoints").id_0854("action", Cls_562::id_7646).id_0854("name", Cls_562::id_9058).id_0854("x", x -> this.id_9059((Cls_142)x))
                        .id_0854("y", this::id_3642).id_0854(SwingAnimationModule("燂", 764488357, -1602243353, Integer.reverse(-1170257918) ^ -579452537), x -> this.id_9061((Cls_142)x)).id_0855(this::id_4024)
            .id_0839();
    }

    private void Cls_484(Cls_021 var1, MatrixStack var2) {
        for (Entry var4 : Moondlc.getInstance().getWayPointsManager().id_2493()) {
            String var5 = (String)var4.getKey();
            Vec3d var6 = (Vec3d)var4.getValue();
            Vec3d var7 = var6.add(0.0, 0.5, 0.0);
            Vec2f var8 = Cls_027.id_0878(var7);
            if (var8 != null) {
                float var9 = (float)mc.player.getPos().distanceTo(var6.add(0.5, 0.5, 0.5));
                float var10 = MathHelper.clamp(1.0F - var9 / 20.0F, 0.5F, 1.0F);
                var2.push();
                var2.translate(var8.x, var8.y, 0.0F);
                var2.scale(var10, var10, 1.0F);
                int var11 = (int)Cls_295.id_2372.id_1295(11.0F).id_0234(var5 + " " + String.format("%.1f", mc.player.getPos().distanceTo(var6)) + "m");
                int var12 = -var11 / 2;
                byte var13 = 5;
                var1.id_0821()
                    .drawText(
                        Cls_295.id_2372.id_1295(11.0F), var5 + " " + String.format("%.1f", mc.player.getPos().distanceTo(var6)) + "m", var12, var13, Cls_349.Cls_121
                    );
                var2.pop();
            }
        }
    }

    private void id_9062(Cls_021 var1, MatrixStack var2) {
        for (Entry var4 : Moondlc.getInstance().getWayPointsManager().id_2493()) {
            String var5 = (String)var4.getKey();
            Vec3d var6 = (Vec3d)var4.getValue();
            Vec3d var7 = var6.add(0.0, 0.5, 0.0);
            Vec2f var8 = Cls_027.id_0878(var7);
            if (var8 != null) {
                float var9 = (float)mc.player.getPos().distanceTo(var6.add(0.5, 0.5, 0.5));
                float var10 = MathHelper.clamp(1.0F - var9 / 20.0F, 0.5F, 1.0F);
                var2.push();
                var2.translate(var8.x, var8.y, 0.0F);
                var2.scale(var10, var10, 1.0F);
                int var11 = (int)Cls_295.id_2372.id_1295(11.0F).id_0234(var5 + " " + String.format("%.1f", mc.player.getPos().distanceTo(var6)) + "m");
                int var12 = -var11 / 2;
                byte var13 = 5;
                var1.id_0821().drawRect(var12 - 3, var13 - 3, var11 + 8, Cls_295.id_2372.id_1295(11.0F).id_0239() + 6.0F, new Cls_349(0.0F, 0.0F, 0.0F, 100.0F));
                var2.pop();
            }
        }
    }

    private void id_3642(Cls_142 var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        var1.id_0827().id_0828(this::id_9063);
    }

    private void id_9059(Cls_142 var1) {
        var1.id_0827().id_0828(this::id_9063);
    }

    private void id_4024(Cls_041 var1) {
        String var2 = (String)var1.arguments().get(0);
        String var3 = (String)var1.arguments().get(1);
        String var4 = (String)var1.arguments().get(2);
        String var5 = (String)var1.arguments().get(3);
        String var6 = (String)var1.arguments().get(4);
        Cls_696 var7 = Moondlc.getInstance().getWayPointsManager();
        String var8 = var2.toLowerCase();
        if ("add".equals(var8)) {
            if (var3 == null || var4 == null || var5 == null || var6 == null) {
                id_0847.id_0850(Text.of("Specify name and coordinates (.way add \"name\" x y z)"));
                return;
            }

            try {
                var7.id_9073(var3, Integer.parseInt(var4), Integer.parseInt(var5), Integer.parseInt(var6));
            } catch (NumberFormatException var14) {
                id_0847.id_0850(Text.of("Coordinates must be numbers"));
            }
        } else if (SwingAnimationModule("\ue31e\ue51f\ue716", Integer.reverse(1960838270) ^ -315174221, 36667355, 949371844).equals(var8)) {
            if (var3 == null) {
                id_0847.id_0850(Text.of("Specify name (.way del \"name\")"));
                return;
            }

            var7.id_8446(var3);
        } else if ("clear".equals(var8)) {
            var7.id_6664();
        }
    }

    private void id_9061(Cls_142 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        var1.id_0827().id_0828(this::id_9063);
    }

    private void id_9051(Cls_021 var1) {
        MatrixStack var2 = var1.id_0821().getMatrices();
        Cls_252 var3 = new Cls_252(VertexFormats.POSITION_COLOR, var1.id_0821().getMatrices());
        this.id_9062(var1, var2);
        var3.id_0253();
        Cls_057 var4 = new Cls_057(VertexFormats.POSITION_TEXTURE_COLOR, Cls_295.id_2372);
        this.Cls_484(var1, var2);
        var4.id_0253();
    }

    private static void id_9058(Cls_142 var0) {
        var0.id_0827().id_0828(Cls_714::Cls_521);
    }

    private Cls_714 id_9063(String var1) {
        try {
            Integer.parseInt(var1);
            return Cls_714.Cls_521(var1);
        } catch (NumberFormatException var5) {
            return Cls_714.id_0857("Invalid number");
        }
    }

    private static String SwingAnimationModule(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -563150640) + var5 ^ Cls_103, 23) ^ var2 + id_9052);
        }

        return new String(var4);
    }
}
