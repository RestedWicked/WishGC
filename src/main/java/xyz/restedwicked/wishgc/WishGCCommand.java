package xyz.restedwicked.wishgc;

import com.hypixel.hytale.logger.HytaleLogger;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.basecommands.CommandBase;

import javax.annotation.Nonnull;

/**
 * This is an example command that will simply print the name of the plugin in chat when used.
 */
public class WishGCCommand extends CommandBase {

    private final HytaleLogger LOGGER;

    public WishGCCommand(HytaleLogger logger) {
        super("wishgc", "Queues Hytale Garbage Collection");
        LOGGER = logger;

        this.requirePermission("wishgc.gc");
    }

    @Override
    protected void executeSync(@Nonnull CommandContext ctx) {
        LOGGER.atInfo().log("Starting Garbage Collection");

        if (ctx.isPlayer()) {
            ctx.sendMessage(Message.raw("Starting Garbage Collection"));
        }

        System.gc();
    }
}