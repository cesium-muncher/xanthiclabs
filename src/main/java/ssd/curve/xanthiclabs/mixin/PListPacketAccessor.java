package ssd.curve.xanthiclabs.mixin;

import net.minecraft.network.packet.s2c.play.PlayerListS2CPacket;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.List;

@Mixin(PlayerListS2CPacket.class)
public interface PListPacketAccessor {
    // kill yourself microsoft

    @Accessor("entries")
    @Mutable
    void setEntries(List<PlayerListS2CPacket.Entry> list);
}
