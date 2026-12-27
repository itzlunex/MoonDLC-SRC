package us.m0vy.moondlc.m0vyguard;

import java.util.List;

public interface CommandNode {
    boolean executable();

    CommandHandler handler();

    List<CommandParameter> parameters();

    List<String> names();

    String description();

    List<CommandNode> subcommands();
}
