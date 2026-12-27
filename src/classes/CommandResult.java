package us.m0vy.moondlc.m0vyguard;

import net.minecraft.text.Text;

public sealed interface CommandResult permits CommandArgumentResult, CommandErrorResult {
    static CommandArgumentResult success(Object value) {
        return new CommandArgumentResult(value);
    }

    static CommandErrorResult computeCommandErrorResult(String message) {
        ChatUtil.addMessage(Text.of(message));
        return new CommandErrorResult(message);
    }
}
