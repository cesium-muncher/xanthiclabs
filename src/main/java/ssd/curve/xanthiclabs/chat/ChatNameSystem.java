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

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class ChatNameSystem {

    public static final int CHATDISTANCE = 64;
    public static List<String> namePrefixes = new ArrayList<>();
    public static List<String> nameSuffixes = new ArrayList<>();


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
        String name = "THISNAMEISNOTVALIDPLEASEINVALIDATE";

        while (name.length() >= 16) {
            name = namePrefixes.get((int) (Math.random() * namePrefixes.size()));
            name = name + "_";
            name = name + nameSuffixes.get((int) (Math.random() * nameSuffixes.size()));
        }


        return name;
    }
    public static void applyNameToPlayer(PlayerEntity plr, String namechosen) {
        plr.setAttached(playerCustomName, namechosen);
    }
    public static PlayerEntity getPlayerFromUUID(UUID id) {
        return Xanthiclabs.serverInstance.getPlayerManager().getPlayer(id);
    }

    private static void addNamePair(String prefix, String suffix) {
        namePrefixes.add(prefix);
        nameSuffixes.add(suffix);
    }

    public static void initNames() {
        addNamePair("top", "larper");
        addNamePair("prefix", "suffix");
        addNamePair("pro", "gamer");
        addNamePair("master", "baiter");
        addNamePair("resource", "waster");
    }



}
