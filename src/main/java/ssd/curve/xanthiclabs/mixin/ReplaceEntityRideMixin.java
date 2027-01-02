package ssd.curve.xanthiclabs.mixin;

import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityPose;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.stream.Stream;

@Mixin(Entity.class)
public abstract class ReplaceEntityRideMixin {

    @Shadow
    private @Nullable Entity vehicle;

    @Shadow
    protected abstract boolean couldAcceptPassenger();

    @Shadow
    public abstract void setPose(EntityPose pose);

    @Shadow
    protected abstract void addPassenger(Entity passenger);

    @Shadow
    public abstract World getEntityWorld();

    @Shadow
    protected abstract Stream<Entity> streamIntoPassengers();

    @Inject(method = "startRiding(Lnet/minecraft/entity/Entity;ZZ)Z", at = @At(value = "HEAD"), cancellable = true)
    private void startRidingWithoutStupidCheck(Entity entity, boolean force, boolean emitEvent, CallbackInfoReturnable<Boolean> cir) {
        this.setPose(EntityPose.STANDING);
        this.vehicle = entity;
        ((ReplaceEntityRideMixin) (Object) this.vehicle).addPassenger((Entity) (Object) this);

        if (emitEvent) {
            getEntityWorld().emitGameEvent((Entity) (Object) this, GameEvent.ENTITY_MOUNT, this.vehicle.getEntityPos());
            ((ReplaceEntityRideMixin) (Object) entity).streamIntoPassengers()
                    .filter(passenger -> passenger instanceof ServerPlayerEntity)
                    .forEach(player -> Criteria.STARTED_RIDING.trigger((ServerPlayerEntity)player));
        }

        cir.setReturnValue(true);
        cir.cancel();
    }

}
