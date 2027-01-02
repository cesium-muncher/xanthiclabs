package ssd.curve.xanthiclabs.chat;

import com.mojang.serialization.Codec;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.decoration.DisplayEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.s2c.play.EntityPassengersSetS2CPacket;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.AffineTransformation;
import net.minecraft.world.World;
import org.joml.Vector3f;
import ssd.curve.xanthiclabs.Xanthiclabs;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class ChatBubble {

    private static final String ctag = "XanthiclabsChatbubbleEntity";
    private static final int timeToDespawnChatbubble = 20 * 15; // 15s
    private static final int speechbubbleWidth = 25; // the max is 10 higher


    public static void newChatbubble(String text, PlayerEntity p) {
        DisplayEntity.TextDisplayEntity cb = new DisplayEntity.TextDisplayEntity(EntityType.TEXT_DISPLAY, p.getEntityWorld());
        cb.setBillboardMode(DisplayEntity.BillboardMode.CENTER);
        String newlineified = "\"" + splitStringEveryFiftyOrSoCharacters(text) + "\"";
        Text formatted = Text.literal(newlineified).formatted(Formatting.GOLD);
        p.getEntityWorld().playSound(null,
                p.getEyePos().x,
                p.getEyePos().y,
                p.getEyePos().z,
                SoundEvents.ENTITY_PUFFER_FISH_BLOW_UP,
                SoundCategory.PLAYERS
        );


        cb.setText(formatted);
        //cb.setBackground(0);

        cb.addCommandTag(ctag);
        cb.addCommandTag(ctag + "NotRiding");
        cb.setPos(p.getEyePos().x, p.getEyePos().y, p.getEyePos().z);
        cb.setLineWidth(500);



        int lines = giveNumberOfLines(newlineified);

        cb.setInterpolationDuration(5);
        cb.setAttached(chatbubbleOwnership, p.getUuidAsString());
        cb.setAttached(chatbubbleStack, 1);
        cb.setAttached(chatbubbleHeight, 2);
        p.getEntityWorld().spawnEntity(cb);
        animateChatbubble(cb, .6f, 0);
        for (DisplayEntity.TextDisplayEntity othercb : getAllChatbubbles(p.getEntityWorld())) {
            if (othercb.getAttached(chatbubbleOwnership).equals(p.getUuidAsString()) && othercb != cb) {
                othercb.setAttached(chatbubbleStack, othercb.getAttached(chatbubbleStack) + 1);
                othercb.setAttached(chatbubbleHeight, othercb.getAttached(chatbubbleHeight) + lines);
                animateChatbubble(othercb, (float) (othercb.getAttached(chatbubbleHeight) * 0.3), 5);
            }
        }
    }
    public static final AttachmentType<String> chatbubbleOwnership = AttachmentRegistry.create(
            Identifier.of(Xanthiclabs.MOD_ID, "chatbubble_ownership"),
            builder -> builder
                    .persistent(Codec.STRING)
                    .copyOnDeath());
    public static final AttachmentType<Integer> chatbubbleHeight = AttachmentRegistry.create(
            Identifier.of(Xanthiclabs.MOD_ID, "chatbubble_height"),
            builder -> builder
                    .persistent(Codec.INT)
                    .copyOnDeath());
    public static final AttachmentType<Integer> chatbubbleStack = AttachmentRegistry.create(
            Identifier.of(Xanthiclabs.MOD_ID, "chatbubble_stack"),
            builder -> builder
                    .persistent(Codec.INT)
                    .copyOnDeath());

    public static void chatBubbleTick(World w) {
        // kill old chatbubbles
        // kill chatbubbles that cant find their owner
        // teleport chatbubbles to their owner
        for (DisplayEntity.TextDisplayEntity cb : getAllChatbubbles(w)) {
            PlayerEntity p = w.getPlayerByUuid(UUID.fromString(cb.getAttached(chatbubbleOwnership)));
            if (p != null) {
                if (cb.age <= timeToDespawnChatbubble) {
                    if (cb.getCommandTags().contains(ctag + "NotRiding")) {
                        boolean worked = cb.startRiding(p, true, true);
                        //System.out.println(worked);
                        //System.out.println(cb.age);
                        //System.out.println(!cb.getEntityWorld().isClient());
                        //System.out.println(!p.getType().isSaveable());
                        ((ServerPlayerEntity) p).networkHandler.sendPacket(new EntityPassengersSetS2CPacket(p));
                        cb.removeCommandTag(ctag + "NotRiding");
                    }


                    if (cb.getAttached(chatbubbleStack) > 4) {
                        cb.kill((ServerWorld) w);
                    }
                } else {
                    cb.kill((ServerWorld) w);
                }
            } else {
                cb.kill((ServerWorld) w);
            }
        }

    }
    public static List<DisplayEntity.TextDisplayEntity> getAllChatbubbles(World w) {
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

    public static void animateChatbubble(DisplayEntity.TextDisplayEntity cb, float height, int time) {
        AffineTransformation newPos = new AffineTransformation(
                new Vector3f(0.0f, height, 0.0f),
                null,
                null,
                null
        );
        cb.setTransformation(newPos);
        cb.setInterpolationDuration(time);
        cb.setStartInterpolation(-1);
    }



    public static String splitStringEveryFiftyOrSoCharacters(String original) {
        String ret = "";


        int distance = 0;
        // ok uhhmmmm uhhh
        // if pos over N and space, then u do a thingy. if pos over N+10, then u just go back

        for (int pos = 0; pos < original.length(); pos++) {
            String ch = original.substring(pos, pos + 1);
            ret += ch;
            distance++;
            if (distance >= speechbubbleWidth) {
                if (ch.equals(" ") || distance >= speechbubbleWidth + 10) {
                    ret += "\n";
                    distance = 0;
                }
            }
        }


        return ret;
    }
    private static int giveNumberOfLines(String original) {
        int x = 1;
        for (int pos = 0; pos < original.length(); pos++) {
            if (original.substring(pos, pos + 1).equals("\n")) {
                x++;
            }
        }
        return x;
    }
}
