package com.rk_exxec.create_inert_funnels.mixins;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.rk_exxec.create_inert_funnels.CreateInertFunnels;
import com.rk_exxec.create_inert_funnels.IAbstractInertFunnelBlock;
import com.rk_exxec.create_inert_funnels.InertBlocks;
import com.simibubi.create.content.logistics.funnel.FunnelBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;


import java.util.Optional;

@Mixin(FunnelBlockEntity.class)
public abstract class FunnelBlockEntityMixin extends BlockEntity {
    public FunnelBlockEntityMixin(BlockEntityType<?> type, BlockPos pos, BlockState blockState) {
        super(type, pos, blockState);
    }

    @ModifyExpressionValue(method="determineCurrentMode",
            at=@At(value="INVOKE", target="Lnet/minecraft/world/level/block/state/BlockState;getOptionalValue(Lnet/minecraft/world/level/block/state/properties/Property;)Ljava/util/Optional;"))
    Optional<Boolean> isInertFunnelCheck(Optional<Boolean> original){
        CreateInertFunnels.LOGGER.info("Create: Inert Funnels: Checking if block is inert funnel...");
        FunnelBlockEntity instance = (FunnelBlockEntity) (Object) this;
        CreateInertFunnels.LOGGER.info(instance.getBlockState().getBlock().toString());
        if(instance.getBlockState().getBlock() instanceof IAbstractInertFunnelBlock){
            CreateInertFunnels.LOGGER.info("Create: Inert Funnels: Block is inert funnel, returning false for powered state.");
            return Optional.empty();
        }
        return original;
    }

//    @WrapOperation(method="determineCurrentMode",
//            at=@At(value="INVOKE", target="Lcom/simibubi/create/content/logistics/funnel/FunnelBlockEntity;getBlockState()Lnet/minecraft/world/level/block/state/BlockState;"))
//    BlockState removePoweredState(FunnelBlockEntity instance, Operation<BlockState> original){
//        CreateInertFunnels.LOGGER.info("Create: Inert Funnels: Checking if block is inert funnel...");
//        CreateInertFunnels.LOGGER.info(instance.toString());
//        var state = original.call(instance);
//        // If the block is an inert funnel return a state with the powered property set to false
//        if(state.getBlock() instanceof IAbstractInertFunnelBlock){
//            CreateInertFunnels.LOGGER.info("Create: Inert Funnels: Block is inert funnel, returning false for powered state.");
//            state.(BlockStateProperties.POWERED, false);
//        }
//        return state;
//    }

    @WrapMethod(method="supportsFiltering")
    private boolean inertFiltering(Operation<Boolean> original) {
        BlockState blockState = getBlockState();
        if(blockState.getBlock() instanceof IAbstractInertFunnelBlock){

            return InertBlocks.BRASS_BELT_FUNNEL_INERT.has(blockState) || InertBlocks.BRASS_FUNNEL_INERT.has(blockState);
        }
        return original.call();
    }

}
