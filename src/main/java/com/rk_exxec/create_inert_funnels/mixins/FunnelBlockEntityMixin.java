package com.rk_exxec.create_inert_funnels.mixins;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.rk_exxec.create_inert_funnels.IAbstractInertFunnelBlock;
import com.simibubi.create.content.logistics.funnel.FunnelBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Optional;

@Mixin(FunnelBlockEntity.class)
public class FunnelBlockEntityMixin {
    @WrapOperation(method="determineCurrentMode",
            at=@At(value="INVOKE", target="Lnet/minecraft/world/level/block/state/BlockState;getOptionalValue(Lnet/minecraft/world/level/block/state/properties/Property;)Ljava/util/Optional;"))
    Optional<Boolean> isInertFunnelCheck(BlockState instance, Property<Boolean> property, Operation<Optional<Boolean>> original){
        if(instance.getBlock() instanceof IAbstractInertFunnelBlock){
            return Optional.of(false);
        }
        return original.call(instance, property);
    }

}
