package xyz.restedwicked.wishgc;

import com.hypixel.hytale.protocol.GameMode;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.basecommands.CommandBase;

import javax.annotation.Nonnull;

/**
 * This is an example command that will simply print the name of the plugin in chat when used.
 */
public class WishGCCommand extends CommandBase {

    private final String pluginName;
    private final String pluginVersion;

    public WishGCCommand(String pluginName, String pluginVersion) {
        super("wishgc", "Queues Hytale Garbage Collection");
        //this.setPermissionGroup(GameMode.Adventure);
        this.requirePermission("wishgc.gc");
        this.pluginName = pluginName;
        this.pluginVersion = pluginVersion;
    }

    @Override
    protected void executeSync(@Nonnull CommandContext ctx) {
        ctx.sendMessage(Message.raw("Hello from the " + pluginName + " v" + pluginVersion + " plugin!"));
    }
}