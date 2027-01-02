package ssd.curve.xanthiclabs.chat;

import com.mojang.serialization.Codec;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.decoration.DisplayEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.message.MessageType;
import net.minecraft.network.message.SignedMessage;
import net.minecraft.network.packet.s2c.play.EntityPassengersSetS2CPacket;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;
import ssd.curve.xanthiclabs.Xanthiclabs;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static ssd.curve.xanthiclabs.chat.ChatBubble.chatbubbleOwnership;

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
        ChatBubble.newChatbubble(originalmsg.getContent().getString(), plr);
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
        addNamePair("prefixed", "suffix");
        addNamePair("pro", "gamer");
        addNamePair("master", "baiter");
        addNamePair("wasteful", "fellow");
    }
    // i have to fucking uhhh
    // reimplement chatbubbles but just for names
    //ffs

    private static final String ctag = "XanthiclabsPlayerNameEntity";
    public static void createPlrNametag(PlayerEntity plr) {
        DisplayEntity.TextDisplayEntity cb = new DisplayEntity.TextDisplayEntity(EntityType.TEXT_DISPLAY, plr.getEntityWorld());
        cb.setBillboardMode(DisplayEntity.BillboardMode.CENTER);
        cb.setText(Text.literal(getPlayerName(plr)));
        plr.getEntityWorld().spawnEntity(cb);
        cb.startRiding(plr);
        cb.addCommandTag(ctag);
        ChatBubble.animateChatbubble(cb, 0.3f, 0);
        cb.setAttached(nameDisplayOwnership, plr.getUuidAsString());

        ((ServerPlayerEntity) plr).networkHandler.sendPacket(new EntityPassengersSetS2CPacket(plr));
    }
    public static final AttachmentType<String> nameDisplayOwnership = AttachmentRegistry.create(
            Identifier.of(Xanthiclabs.MOD_ID, "namedisplay_ownership"),
            builder -> builder
                    .persistent(Codec.STRING)
                    .copyOnDeath());

    public static void tickNametags(World w) {
        for (DisplayEntity.TextDisplayEntity name : getAllNametags(w)) {
            PlayerEntity p = w.getPlayerByUuid(UUID.fromString(name.getAttached(nameDisplayOwnership)));
            if (p == null) {
                name.kill((ServerWorld) w);
            }

        }
    }
    public static List<DisplayEntity.TextDisplayEntity> getAllNametags(World w) {
        List<DisplayEntity.TextDisplayEntity> ret = new ArrayList<>();
        for (Entity potentialtextdisp : ((ServerWorld) w).iterateEntities()) {
            if (potentialtextdisp.getClass().isAssignableFrom(DisplayEntity.TextDisplayEntity.class)) {
                if (potentialtextdisp.getCommandTags().contains(ctag)) {
                    ret.add((DisplayEntity.TextDisplayEntity) potentialtextdisp);
                }
            }
        }
        return ret;
    }


}
