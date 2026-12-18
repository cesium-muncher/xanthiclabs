package ssd.curve.xanthiclabs;

import eu.pb4.polymer.resourcepack.api.PolymerResourcePackUtils;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.server.command.CommandManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ssd.curve.xanthiclabs.classes.CXPAtt;
import ssd.curve.xanthiclabs.classes.Miner;
import ssd.curve.xanthiclabs.polymeritems.XanPolymerThings;

public class Xanthiclabs implements ModInitializer {
    public static final String MOD_ID = "xanthiclabs";

    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    @Override
    public void onInitialize() {
        XanPolymerThings.register();
        PolymerResourcePackUtils.addModAssets(MOD_ID);

        CXPAtt.init();
        PlayerBlockBreakEvents.AFTER.register(((world, player, pos, state, blockEntity) -> {

            player.setFireTicks(100);
            Miner.BreakDetect(state, pos, player);

        }));
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(CommandManager.literal("class").executes(ctx -> {
                CXPAtt.openClassMenu(ctx.getSource().getPlayer(), 1);
                return 1;
            }));
            dispatcher.register(CommandManager.literal("addlotsofxp").executes(ctx -> {
                //ctx.getSource().getPlayer().asLivingEntity().setAttached(CXPAtt.cxp_miner, (int)(Math.random() * 15000));
                CXPAtt.addCxp(ctx.getSource().getPlayer(), CXPAtt.cxp_miner, 1000);
                return 1;
            }));
        });

    }


}
