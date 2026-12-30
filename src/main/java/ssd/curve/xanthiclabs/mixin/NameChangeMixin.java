package ssd.curve.xanthiclabs.mixin;

import com.mojang.authlib.GameProfile;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.PlayerLikeEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.PlayerListS2CPacket;
import net.minecraft.server.network.ServerCommonNetworkHandler;
import net.minecraft.text.Text;
import net.minecraft.world.GameMode;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ssd.curve.xanthiclabs.Xanthiclabs;
import ssd.curve.xanthiclabs.chat.ChatNameSystem;

import java.util.ArrayList;
import java.util.List;

@Mixin(ServerCommonNetworkHandler.class)
public abstract class NameChangeMixin {

    @ModifyVariable(method = "sendPacket", at = @At("HEAD"), argsOnly = true)
    private Packet<?> modifyPlayerNamesBeforeSend(Packet<?> packet) {


        if (packet instanceof PlayerListS2CPacket listPacket) {
            if (listPacket.getActions().contains(PlayerListS2CPacket.Action.ADD_PLAYER)) {
                List<PlayerListS2CPacket.Entry> newPacketList = new ArrayList<>();

                for (PlayerListS2CPacket.Entry e : listPacket.getEntries()) {
                    GameProfile gp = e.profile();


                    if (gp != null) {
                        String name = ChatNameSystem.getPlayerName(Xanthiclabs.serverInstance.getPlayerManager().getPlayer(e.profileId()));
                        GameProfile newpf = new GameProfile(e.profileId(), name);
                        newPacketList.add(new PlayerListS2CPacket.Entry(
                                e.profileId(),
                                newpf,
                                e.listed(),
                                e.latency(),
                                e.gameMode(),
                                e.displayName(),
                                e.showHat(),
                                e.listOrder(),
                                e.chatSession()
                        ));
                    } else {
                        newPacketList.add(e);
                    }
                    ((PListPacketAccessor) listPacket).setEntries(newPacketList);
                }

            }


        }


        return packet;
    }

}
