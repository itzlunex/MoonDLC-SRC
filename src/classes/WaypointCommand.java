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

public class WaypointCommand implements ClientAccess, ScreenSizeAccess {
    private final EventListener<Render2DEvent> render2DListener = this::onRender2D;
    private static final int Cls_103 = -1215187454;
    private static final int id_9052 = 1338078499;

    public WaypointCommand() {
        Moondlc.getInstance().getEventManager().register(this);
    }

    private static void computeParameterBuilder(ParameterBuilder parameterBuilder) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        parameterBuilder.computeParameterBuilder("add", "del", "clear");
    }

    public CommandNode getCommandNode() {
        return CommandBuilder.createCommandBuilder("waypoint").computeCommandBuilder(new String[]{"way"}).description("Manage waypoints").argument("action", WaypointCommand::computeParameterBuilder).argument("name", WaypointCommand::id_9058).argument("x", x -> this.id_9059((ParameterBuilder)x))
                        .argument("y", this::id_3642).argument("z", x -> this.id_9061((ParameterBuilder)x)).handler(this::execute)
            .build();
    }

    private void render(Render2DEvent event, MatrixStack matrices) {
        for (Entry entry : Moondlc.getInstance().getWayPointsManager().getEntries()) {
            String key = (String)entry.getKey();
            Vec3d vec = (Vec3d)entry.getValue();
            Vec3d position = vec.add(0.0, 0.5, 0.0);
            Vec2f vec2f = ProjectionUtil.computeVec2f(position);
            if (vec2f != null) {
                float var9 = (float)mc.player.getPos().distanceTo(vec.add(0.5, 0.5, 0.5));
                float x = MathHelper.clamp(1.0F - var9 / 20.0F, 0.5F, 1.0F);
                matrices.push();
                matrices.translate(vec2f.x, vec2f.y, 0.0F);
                matrices.scale(x, x, 1.0F);
                int width = (int)MsdfFonts.SEMIBOLD.withSize(11.0F).getWidth(key + " " + String.format("%.1f", mc.player.getPos().distanceTo(vec)) + "m");
                int x2 = -width / 2;
                byte y = 5;
                event.getContext()
                    .drawText(
                        MsdfFonts.SEMIBOLD.withSize(11.0F), key + " " + String.format("%.1f", mc.player.getPos().distanceTo(vec)) + "m", x2, y, ClientColor.BLACK
                    );
                matrices.pop();
            }
        }
    }

    private void drawRect(Render2DEvent event, MatrixStack matrices) {
        for (Entry entry : Moondlc.getInstance().getWayPointsManager().getEntries()) {
            String key = (String)entry.getKey();
            Vec3d vec = (Vec3d)entry.getValue();
            Vec3d position = vec.add(0.0, 0.5, 0.0);
            Vec2f vec2f = ProjectionUtil.computeVec2f(position);
            if (vec2f != null) {
                float var9 = (float)mc.player.getPos().distanceTo(vec.add(0.5, 0.5, 0.5));
                float x = MathHelper.clamp(1.0F - var9 / 20.0F, 0.5F, 1.0F);
                matrices.push();
                matrices.translate(vec2f.x, vec2f.y, 0.0F);
                matrices.scale(x, x, 1.0F);
                int width = (int)MsdfFonts.SEMIBOLD.withSize(11.0F).getWidth(key + " " + String.format("%.1f", mc.player.getPos().distanceTo(vec)) + "m");
                int var12 = -width / 2;
                byte var13 = 5;
                event.getContext().drawRect(var12 - 3, var13 - 3, width + 8, MsdfFonts.SEMIBOLD.withSize(11.0F).getHeight() + 6.0F, new ClientColor(0.0F, 0.0F, 0.0F, 100.0F));
                matrices.pop();
            }
        }
    }

    private void id_3642(ParameterBuilder parameterBuilder) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        parameterBuilder.optional().validator(this::computeCommandResult);
    }

    private void id_9059(ParameterBuilder x) {
        x.optional().validator(this::computeCommandResult);
    }

    private void execute(CommandContext commandContext) {
        String arguments = (String)commandContext.arguments().get(0);
        String arguments2 = (String)commandContext.arguments().get(1);
        String arguments3 = (String)commandContext.arguments().get(2);
        String arguments4 = (String)commandContext.arguments().get(3);
        String arguments5 = (String)commandContext.arguments().get(4);
        WaypointManager wayPointsManager = Moondlc.getInstance().getWayPointsManager();
        String arguments6 = arguments.toLowerCase();
        if ("add".equals(arguments6)) {
            if (arguments2 == null || arguments3 == null || arguments4 == null || arguments5 == null) {
                ChatUtil.addMessage(Text.of("Specify name and coordinates (.way add \"name\" x y z)"));
                return;
            }

            try {
                wayPointsManager.addWaypoint(arguments2, Integer.parseInt(arguments3), Integer.parseInt(arguments4), Integer.parseInt(arguments5));
            } catch (NumberFormatException exception) {
                ChatUtil.addMessage(Text.of("Coordinates must be numbers"));
            }
        } else if ("del".equals(arguments6)) {
            if (arguments2 == null) {
                ChatUtil.addMessage(Text.of("Specify name (.way del \"name\")"));
                return;
            }

            wayPointsManager.removeWaypoint(arguments2);
        } else if ("clear".equals(arguments6)) {
            wayPointsManager.clearWaypoints();
        }
    }

    private void id_9061(ParameterBuilder x) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        x.optional().validator(this::computeCommandResult);
    }

    private void onRender2D(Render2DEvent event) {
        MatrixStack matrices = event.getContext().getMatrices();
        ShapeBuffer shapeBuffer = new ShapeBuffer(VertexFormats.POSITION_COLOR, event.getContext().getMatrices());
        this.drawRect(event, matrices);
        shapeBuffer.flush();
        MsdfTextBuffer msdfTextBuffer = new MsdfTextBuffer(VertexFormats.POSITION_TEXTURE_COLOR, MsdfFonts.SEMIBOLD);
        this.render(event, matrices);
        msdfTextBuffer.flush();
    }

    private static void id_9058(ParameterBuilder parameterBuilder) {
        parameterBuilder.optional().validator(CommandResult::success);
    }

    private CommandResult computeCommandResult(String value) {
        try {
            Integer.parseInt(value);
            return CommandResult.success(value);
        } catch (NumberFormatException exception) {
            return CommandResult.computeCommandErrorResult("Invalid number");
        }
    }
}
