package com.rk_exxec.create_inert_funnels.mixins;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.rk_exxec.create_inert_funnels.IAbstractInertFunnelBlock;
import com.rk_exxec.create_inert_funnels.InertBlocks;
import com.simibubi.create.content.logistics.funnel.FunnelBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;


import java.util.Optional;

@Mixin(FunnelBlockEntity.class)
public abstract class FunnelBlockEntityMixin extends BlockEntity {
    public FunnelBlockEntityMixin(BlockEntityType<?> type, BlockPos pos, BlockState blockState) {
        super(type, pos, blockState);
    }

//    @Shadow
//    public abstract BlockState getBlockState();

    @WrapOperation(method="determineCurrentMode",
            at=@At(value="INVOKE", target="Lnet/minecraft/world/level/block/state/BlockState;getOptionalValue(Lnet/minecraft/world/level/block/state/properties/Property;)Ljava/util/Optional;"))
    Optional<Boolean> isInertFunnelCheck(BlockState instance, Property<Boolean> property, Operation<Optional<Boolean>> original){
        if(instance.getBlock() instanceof IAbstractInertFunnelBlock){
            return Optional.of(false);
        }
        return original.call(instance, property);
    }

    @WrapMethod(method="supportsFiltering")
    private boolean inertFiltering(Operation<Boolean> original) {
        BlockState blockState = getBlockState();
        if(blockState.getBlock() instanceof IAbstractInertFunnelBlock){

            return InertBlocks.BRASS_BELT_FUNNEL_INERT.has(blockState) || InertBlocks.BRASS_FUNNEL_INERT.has(blockState);
        }
        return original.call();
    }

}
