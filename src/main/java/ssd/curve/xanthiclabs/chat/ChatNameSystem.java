package ssd.curve.xanthiclabs.chat;

import com.mojang.serialization.Codec;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.message.MessageType;
import net.minecraft.network.message.SignedMessage;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import ssd.curve.xanthiclabs.Xanthiclabs;

public class ChatNameSystem {

    public static final int CHATDISTANCE = 64;

    public static void playerTalks(SignedMessage originalmsg, PlayerEntity plr, MessageType.Parameters params) {

        for (PlayerEntity nearbyplayer : plr.getEntityWorld().getPlayers()) {

            if (nearbyplayer.getBlockPos().toCenterPos().distanceTo(plr.getBlockPos().toCenterPos()) <= CHATDISTANCE) {
                String name = getPlayerName(plr);
                nearbyplayer.sendMessage(Text.literal("<" + name + "> " + originalmsg.getContent().getString()), false);

            }
        }
    }
    public static final AttachmentType<String> playerCustomName = AttachmentRegistry.create(
            Identifier.of(Xanthiclabs.MOD_ID, "player_custom_name"),
            builder -> builder
                    .initializer(() -> "Default_Name_Please_Fix")
                    .persistent(Codec.STRING)
                    .copyOnDeath());

    public static String getPlayerName(PlayerEntity plr) {
        if (!plr.hasAttached(playerCustomName)) {
            applyNameToPlayer(plr, generateName());
        }
        return plr.getAttached(playerCustomName);
    }


    public static String generateName() {
        return "Custom_Name"; // todo all of this shi
    }
    public static void applyNameToPlayer(PlayerEntity plr, String namechosen) {
        plr.setAttached(playerCustomName, namechosen);
    }
}
