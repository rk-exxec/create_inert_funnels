package com.rk_exxec.create_inert_funnels.mixins;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.Set;

@Mixin(BlockEntityType.class)
public interface BlockEntityTypeMixin {
    @Accessor("validBlocks")
    Set<Block> create_inert_funnels$getValidBlocks();

    @Mutable
    @Accessor("validBlocks")
    void create_inert_funnels$setValidBlocks(Set<Block> validBlocks);
}
