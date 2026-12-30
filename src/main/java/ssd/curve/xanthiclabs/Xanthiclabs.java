package ssd.curve.xanthiclabs;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import eu.pb4.polymer.resourcepack.api.PolymerResourcePackUtils;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.message.v1.ServerMessageEvents;
import net.minecraft.network.message.SentMessage;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.dedicated.gui.PlayerListGui;
import net.minecraft.text.Text;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ssd.curve.xanthiclabs.chat.ChatNameSystem;
import ssd.curve.xanthiclabs.classes.Blacksmith;
import ssd.curve.xanthiclabs.classes.CXPAtt;
import ssd.curve.xanthiclabs.classes.Miner;
import ssd.curve.xanthiclabs.polymeritems.XanPolymerThings;

public class Xanthiclabs implements ModInitializer {
    public static final String MOD_ID = "xanthiclabs";
    public static MinecraftServer serverInstance;
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    @Override
    public void onInitialize() {
        ServerLifecycleEvents.SERVER_STARTED.register(server -> {
            serverInstance = server;
        });
        ChatNameSystem.initNames();
        XanPolymerThings.register();
        Blacksmith.registerRecipeLocks();
        PolymerResourcePackUtils.addModAssets(MOD_ID);

        CXPAtt.init();
        PlayerBlockBreakEvents.AFTER.register(((world, player, pos, state, blockEntity) -> {


            Miner.BreakDetect(state, pos, player);

        }));
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(CommandManager.literal("class").executes(ctx -> {
                CXPAtt.openClassMenu(ctx.getSource().getPlayer(), 1);
                return 1;
            }));
            dispatcher.register(CommandManager.literal("setcxp")
                    .then(CommandManager.argument("class", StringArgumentType.string())
                            .executes(ctx -> 1)
                            .then(CommandManager.argument("cxp", IntegerArgumentType.integer())
                                    .executes(ctx -> {

                        String requestedclass = StringArgumentType.getString(ctx, "class");
                        int requestedcxp = IntegerArgumentType.getInteger(ctx, "cxp");

                        AttachmentType<Integer> c = CXPAtt.getCxpFromName(requestedclass);
                        if (c != null) {
                            ctx.getSource().getPlayer().setAttached(c, requestedcxp);
                        } else {
                            ctx.getSource().getPlayer().sendMessage(Text.literal("that class isnt recognized"));
                        }


                        return 1;
            }))));
            dispatcher.register(CommandManager.literal("deletename").executes(ctx ->{
                ctx.getSource().getPlayer().removeAttached(ChatNameSystem.playerCustomName);
                ctx.getSource().getPlayer().networkHandler.disconnect(Text.literal("Name Change!"));
                return 1;
            }));
        });
        ServerMessageEvents.ALLOW_COMMAND_MESSAGE.register((a, b, c) -> false);
        ServerMessageEvents.ALLOW_GAME_MESSAGE.register((a, b, c) -> false);
        ServerMessageEvents.ALLOW_CHAT_MESSAGE.register((sm, plr, params) -> {
            ChatNameSystem.playerTalks(sm, plr, params);
            return false;
        });


    }


}
